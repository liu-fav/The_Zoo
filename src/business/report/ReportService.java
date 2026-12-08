package business.report;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import business.workqueue.RequestStatus;
import business.workqueue.WorkQueue;
import business.workqueue.WorkRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Summaries for the reporting module. The same request can sit in several queues
 * (sender's, receiver's, organization's), so everything is de-duplicated by request ID.
 * A report JPanel can put these maps into a JTable or a chart.
 */
public class ReportService {

    private final Business business;

    public ReportService(Business business) {
        this.business = business;
    }

    /** Every distinct work request anywhere in the system. */
    public ArrayList<WorkRequest> getAllRequests() {
        Map<Integer, WorkRequest> all = new LinkedHashMap<>();
        if (business == null) {
            return new ArrayList<>();
        }
        for (UserAccount ua : business.getUserAccountDirectory().getUserAccountList()) {
            collect(all, ua.getWorkQueue());
        }
        for (Network n : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise e : n.getEnterpriseDirectory().getEnterpriseList()) {
                collect(all, e.getWorkQueue());
                for (UserAccount ua : e.getUserAccountDirectory().getUserAccountList()) {
                    collect(all, ua.getWorkQueue());
                }
                for (Organization o : e.getOrganizationDirectory().getOrganizationList()) {
                    collect(all, o.getWorkQueue());
                    for (UserAccount ua : o.getUserAccountDirectory().getUserAccountList()) {
                        collect(all, ua.getWorkQueue());
                    }
                }
            }
        }
        return new ArrayList<>(all.values());
    }

    private void collect(Map<Integer, WorkRequest> all, WorkQueue q) {
        if (q == null) {
            return;
        }
        for (WorkRequest r : q.getWorkRequestList()) {
            if (r != null) {
                all.putIfAbsent(r.getRequestId(), r);
            }
        }
    }

    public Map<RequestStatus, Integer> countByStatus() {
        Map<RequestStatus, Integer> m = new LinkedHashMap<>();
        for (RequestStatus s : RequestStatus.values()) {
            m.put(s, 0);
        }
        for (WorkRequest r : getAllRequests()) {
            if (r.getStatus() != null) {
                m.merge(r.getStatus(), 1, Integer::sum);
            }
        }
        return m;
    }

    public Map<String, Integer> countByType() {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (WorkRequest r : getAllRequests()) {
            m.merge(r.getClass().getSimpleName(), 1, Integer::sum);
        }
        return m;
    }

    /** Requests received per enterprise (the enterprise whose organization holds the receiver). */
    public Map<String, Integer> countByReceivingEnterprise() {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (WorkRequest r : getAllRequests()) {
            Enterprise e = findEnterpriseOf(r.getReciever());
            m.merge(e == null ? "Unassigned" : e.getName(), 1, Integer::sum);
        }
        return m;
    }

    /** Average hours from request to resolution, over completed requests; 0 if none. */
    public double averageResolutionHours() {
        long totalMs = 0;
        int n = 0;
        for (WorkRequest r : getAllRequests()) {
            if (r.getStatus() == RequestStatus.COMPLETED && r.getRequestDate() != null && r.getResolveDate() != null) {
                totalMs += r.getResolveDate().getTime() - r.getRequestDate().getTime();
                n++;
            }
        }
        return n == 0 ? 0 : totalMs / (double) n / 3_600_000.0;
    }

    public double completionRatePercent() {
        ArrayList<WorkRequest> all = getAllRequests();
        if (all.isEmpty()) {
            return 0;
        }
        long done = all.stream().filter(r -> r.getStatus() == RequestStatus.COMPLETED).count();
        return done * 100.0 / all.size();
    }

    public Enterprise findEnterpriseOf(UserAccount ua) {
        if (ua == null) {
            return null;
        }
        for (Network n : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise e : n.getEnterpriseDirectory().getEnterpriseList()) {
                if (e.getUserAccountDirectory().getUserAccountList().contains(ua)) {
                    return e;
                }
                for (Organization o : e.getOrganizationDirectory().getOrganizationList()) {
                    if (o.getUserAccountDirectory().getUserAccountList().contains(ua)) {
                        return e;
                    }
                }
            }
        }
        return null;
    }

    /** Plain-text summary, handy for the console or a JTextArea. */
    public String summary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total requests: ").append(getAllRequests().size()).append('\n');
        sb.append(String.format("Completion rate: %.1f%%%n", completionRatePercent()));
        sb.append(String.format("Avg resolution: %.1f hours%n", averageResolutionHours()));
        sb.append("By status: ").append(countByStatus()).append('\n');
        sb.append("By type: ").append(countByType()).append('\n');
        sb.append("By receiving enterprise: ").append(countByReceivingEnterprise()).append('\n');
        return sb.toString();
    }
}

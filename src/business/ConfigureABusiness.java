package business;

import business.animal.Animal;
import business.animal.AnimalCategory;
import business.animal.Exhibit;
import business.employee.Employee;
import business.enterprise.AnimalManagement;
import business.enterprise.Enterprise;
import business.enterprise.VeterinaryCare;
import business.enterprise.ZooMaintenance;
import business.network.Network;
import business.organization.AdminOrganization;
import business.organization.BirdOrganization;
import business.organization.EmergencyMedicalOrganization;
import business.organization.JanitorialOrganization;
import business.organization.MaintenanceOrganization;
import business.organization.MammalOrganization;
import business.organization.Organization;
import business.organization.ReptileOrganization;
import business.organization.VeterinaryOrganization;
import business.role.BirdKeeper;
import business.role.BirdSpecialist;
import business.role.EmergencyMedicalStaff;
import business.role.EnterpriseAdmin;
import business.role.HeadZooKeeper;
import business.role.JanitorialStaff;
import business.role.MaintenanceWorker;
import business.role.MammalKeeper;
import business.role.MammalSpecialist;
import business.role.ReptileKeeper;
import business.role.ReptileSpecialist;
import business.role.Role;
import business.role.SystemAdmin;
import business.role.Veterinarian;
import business.useraccount.UserAccount;
import business.workqueue.AnimalCareTaskRequest;
import business.workqueue.DietAssignmentRequest;
import business.workqueue.EmergencyEscalationRequest;
import business.workqueue.EmergencyMedicalRequest;
import business.workqueue.ExhibitCleaningRequest;
import business.workqueue.HealthExamRequest;
import business.workqueue.Priority;
import business.workqueue.QuarantineSanitationRequest;
import business.workqueue.RepairRequest;
import business.workqueue.RequestStatus;
import business.workqueue.SpecialistAssignmentRequest;
import business.workqueue.WorkRequest;
import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * PROPOSED replacement for the existing ConfigureABusiness.
 * Builds the network from the team UML diagram and fills it with Faker data.
 *
 * Demo logins (all use DEMO_PASSWORD):
 *   sysadmin, animal.admin, vet.admin, maint.admin, headkeeper,
 *   mammalspec, reptilespec, birdspec, mammalkeeper1-2, reptilekeeper1-2, birdkeeper1-2,
 *   vet1-2, emergency1-2, janitor1-2, repair1-2
 */
public class ConfigureABusiness {

    /** Test-only password that satisfies Validator.isStrongPassword. */
    public static final String DEMO_PASSWORD = "Zoo@Demo2026";

    private static final int SEED = 42;           // fixed seed: same demo data every run
    private static final int ANIMALS_PER_CATEGORY = 10;
    private static final int EXHIBITS_PER_CATEGORY = 3;
    private static final int REQUESTS = 72;

    private static Faker faker;
    private static Random random;

    /** Everything a species organization needs when generating requests. */
    private static class SpeciesTeam {
        Organization org;
        UserAccount specialist;
        List<UserAccount> keepers = new ArrayList<>();
        List<Animal> animals = new ArrayList<>();
        List<Exhibit> exhibits = new ArrayList<>();
    }

    public static Business configure() {
        Business business = Business.getInstance();
        if (!business.getNetworkDirectory().getNetworkList().isEmpty()) {
            return business;
        }
        random = new Random(SEED);
        faker = new Faker(random);

        // System admin
        Employee sysEmp = business.getEmployeeDirectory().createEmployee("System Administrator", "sysadmin@hedgehogzoo.org", 40);
        business.getUserAccountDirectory().createUserAccount("sysadmin", DEMO_PASSWORD, sysEmp, new SystemAdmin());

        // Network + enterprises (TODO: confirm the cross-border story for the presentation)
        Network network = business.getNetworkDirectory().createNetwork("Hedgehog Zoo");
        AnimalManagement animalMgmt = new AnimalManagement("Hedgehog Animal Management", "United States");
        VeterinaryCare vetCare = new VeterinaryCare("Northern Wildlife Veterinary Care", "Canada");
        ZooMaintenance zooMaint = new ZooMaintenance("ZooWorks Maintenance", "Mexico");
        network.getEnterpriseDirectory().addEnterprise(animalMgmt);
        network.getEnterpriseDirectory().addEnterprise(vetCare);
        network.getEnterpriseDirectory().addEnterprise(zooMaint);

        // Enterprise admins
        enterpriseAdmin(animalMgmt, "animal.admin");
        enterpriseAdmin(vetCare, "vet.admin");
        enterpriseAdmin(zooMaint, "maint.admin");

        // Head Zoo Keeper reports to the enterprise directly (per the UML), not to an organization
        UserAccount headKeeper = enterpriseUser(animalMgmt, "headkeeper", new HeadZooKeeper());

        // Animal Management organizations: one specialist + two keepers each
        Map<AnimalCategory, SpeciesTeam> teams = new EnumMap<>(AnimalCategory.class);
        teams.put(AnimalCategory.MAMMAL, team(animalMgmt, new MammalOrganization(), "mammal", new MammalSpecialist(), new MammalKeeper()));
        teams.put(AnimalCategory.REPTILE, team(animalMgmt, new ReptileOrganization(), "reptile", new ReptileSpecialist(), new ReptileKeeper()));
        teams.put(AnimalCategory.BIRD, team(animalMgmt, new BirdOrganization(), "bird", new BirdSpecialist(), new BirdKeeper()));

        // Veterinary Care and Zoo Maintenance organizations
        Organization vetOrg = add(vetCare, new VeterinaryOrganization());
        Organization emergencyOrg = add(vetCare, new EmergencyMedicalOrganization());
        Organization janitorialOrg = add(zooMaint, new JanitorialOrganization());
        Organization repairOrg = add(zooMaint, new MaintenanceOrganization());
        List<UserAccount> vets = staff(vetOrg, new Veterinarian(), "vet", 2);
        List<UserAccount> emts = staff(emergencyOrg, new EmergencyMedicalStaff(), "emergency", 2);
        List<UserAccount> janitors = staff(janitorialOrg, new JanitorialStaff(), "janitor", 2);
        List<UserAccount> repairers = staff(repairOrg, new MaintenanceWorker(), "repair", 2);

        // Exhibits and animals
        for (Map.Entry<AnimalCategory, SpeciesTeam> entry : teams.entrySet()) {
            AnimalCategory c = entry.getKey();
            SpeciesTeam t = entry.getValue();
            for (int i = 1; i <= EXHIBITS_PER_CATEGORY; i++) {
                t.exhibits.add(animalMgmt.getExhibitDirectory().createExhibit(
                        c.getValue() + " Exhibit " + (char) ('A' + i - 1), c,
                        faker.number().numberBetween(4, 20), "Zone " + faker.number().numberBetween(1, 9)));
            }
            for (int i = 0; i < ANIMALS_PER_CATEGORY; i++) {
                LocalDate dob = LocalDate.now().minusDays(faker.number().numberBetween(200, 365 * 25));
                t.animals.add(animalMgmt.getAnimalDirectory().createAnimal(
                        faker.name().firstName(), randomSpecies(c), c, dob,
                        faker.number().numberBetween(1, 4000) / 10.0,
                        t.exhibits.get(random.nextInt(t.exhibits.size())),
                        faker.country().name()));
            }
        }

        // Work requests: cycle through all 9 types so every type appears
        AnimalCategory[] cats = AnimalCategory.values();
        for (int i = 0; i < REQUESTS; i++) {
            SpeciesTeam t = teams.get(cats[random.nextInt(cats.length)]);
            Animal a = pickAny(t.animals);
            UserAccount keeper = pickAny(t.keepers);
            WorkRequest r;
            UserAccount from;
            UserAccount to;
            Organization toOrg;
            switch (i % 9) {
                case 0 -> { // within organization
                    AnimalCareTaskRequest x = new AnimalCareTaskRequest();
                    x.setAnimal(a); x.setTaskType(pickAny(List.of("Feeding", "Transport", "Exhibit upkeep")));
                    x.setTaskDescription(faker.lorem().sentence()); x.setPriority(priority());
                    x.setDueDate(LocalDate.now().plusDays(random.nextInt(7)));
                    r = x; from = t.specialist; to = keeper; toOrg = t.org;
                }
                case 1 -> { // cross-organization (enterprise -> species org)
                    SpecialistAssignmentRequest x = new SpecialistAssignmentRequest();
                    x.setAnimal(a); x.setTaskDescription(faker.lorem().sentence()); x.setPriority(priority());
                    x.setDueDate(LocalDate.now().plusDays(random.nextInt(10)));
                    r = x; from = headKeeper; to = t.specialist; toOrg = t.org;
                }
                case 2 -> { // cross-organization (vet -> emergency)
                    EmergencyEscalationRequest x = new EmergencyEscalationRequest();
                    x.setAnimal(a); x.setClinicalSummary(faker.lorem().sentence()); x.setPriority(Priority.HIGH);
                    r = x; from = pickAny(vets); to = pickAny(emts); toOrg = emergencyOrg;
                }
                case 3 -> { // cross-enterprise
                    HealthExamRequest x = new HealthExamRequest();
                    x.setAnimal(a); x.setSymptoms(faker.lorem().sentence()); x.setPriority(priority());
                    r = x; from = keeper; to = pickAny(vets); toOrg = vetOrg;
                }
                case 4 -> { // cross-enterprise
                    EmergencyMedicalRequest x = new EmergencyMedicalRequest();
                    x.setAnimal(a); x.setIncidentDescription(faker.lorem().sentence());
                    x.setLocation(a.getExhibit() == null ? "Unknown" : a.getExhibit().getName());
                    r = x; from = keeper; to = pickAny(emts); toOrg = emergencyOrg;
                }
                case 5 -> { // cross-enterprise
                    DietAssignmentRequest x = new DietAssignmentRequest();
                    x.setAnimal(a); x.setDietPlan(faker.lorem().sentence());
                    x.setFeedingsPerDay(1 + random.nextInt(4)); x.setStartDate(LocalDate.now().plusDays(random.nextInt(5)));
                    r = x; from = pickAny(vets); to = keeper; toOrg = t.org;
                }
                case 6 -> { // cross-enterprise
                    ExhibitCleaningRequest x = new ExhibitCleaningRequest();
                    x.setExhibit(a.getExhibit()); x.setCleaningType(random.nextBoolean() ? "Routine" : "Deep clean");
                    x.setPriority(priority()); x.setScheduledDate(LocalDate.now().plusDays(random.nextInt(5)));
                    r = x; from = keeper; to = pickAny(janitors); toOrg = janitorialOrg;
                }
                case 7 -> { // cross-enterprise
                    RepairRequest x = new RepairRequest();
                    x.setExhibit(a.getExhibit()); x.setIssueDescription(faker.lorem().sentence());
                    x.setPriority(priority()); x.setEstimatedCost(faker.number().numberBetween(50, 5000));
                    r = x; from = random.nextBoolean() ? keeper : t.specialist; to = pickAny(repairers); toOrg = repairOrg;
                }
                default -> { // cross-enterprise
                    QuarantineSanitationRequest x = new QuarantineSanitationRequest();
                    x.setAnimal(a); x.setArea("Quarantine Bay " + (1 + random.nextInt(3)));
                    x.setHazardLevel(random.nextBoolean() ? "Biohazard" : "Standard");
                    r = x; from = pickAny(vets); to = pickAny(janitors); toOrg = janitorialOrg;
                }
            }
            r.setMessage(r.getClass().getSimpleName().replace("Request", "") + " - " + a.getName());
            r.setSender(from);
            randomizeStatus(r, to);
            from.getWorkQueue().addWorkRequest(r);
            toOrg.getWorkQueue().addWorkRequest(r);
            if (r.getReciever() != null) {
                r.getReciever().getWorkQueue().addWorkRequest(r);
            }
        }
        return business;
    }

    // ---------- helpers ----------

    private static <T extends Organization> T add(Enterprise e, T org) {
        e.getOrganizationDirectory().addOrganizaion(org);
        return org;
    }

    private static Employee newEmployee(List<Employee> list, String email) {
        Employee emp = new Employee();
        emp.setName(faker.name().fullName());
        emp.setEmail(email);
        emp.setAge(faker.number().numberBetween(22, 65));
        list.add(emp);
        return emp;
    }

    private static void enterpriseAdmin(Enterprise e, String username) {
        add(e, new AdminOrganization());
        enterpriseUser(e, username, new EnterpriseAdmin());
    }

    private static UserAccount enterpriseUser(Enterprise e, String username, Role role) {
        Employee emp = newEmployee(e.getEmployeeDirectory().getEmployeeList(), username + "@hedgehogzoo.org");
        UserAccount account = e.getUserAccountDirectory()
                .createUserAccount(username, DEMO_PASSWORD, emp, role);
        if (account != null) {
            account.setEnterpriseID(e.getEnterpriseID());
        }
        return account;
    }

    private static SpeciesTeam team(Enterprise e, Organization org, String prefix, Role specialist, Role keeper) {
        SpeciesTeam t = new SpeciesTeam();
        t.org = add(e, org);
        t.specialist = staff(org, specialist, prefix + "spec", 1).get(0);
        t.keepers = staff(org, keeper, prefix + "keeper", 2);
        return t;
    }

    private static List<UserAccount> staff(Organization org, Role role, String prefix, int count) {
        List<UserAccount> list = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            String username = count == 1 ? prefix : prefix + i;
            Employee emp = newEmployee(org.getEmployeeDirectory().getEmployeeList(), username + "@hedgehogzoo.org");
            UserAccount ua = org.getUserAccountDirectory().createUserAccount(username, DEMO_PASSWORD, emp, role);
            if (ua != null) {
                list.add(ua);
            }
        }
        return list;
    }

    private static <T> T pickAny(List<T> list) {
        return list.get(random.nextInt(list.size()));
    }

    private static Priority priority() {
        Priority[] p = Priority.values();
        return p[random.nextInt(p.length)];
    }

    /** Spread requests over the last 60 days with a realistic status mix. */
    private static void randomizeStatus(WorkRequest r, UserAccount receiver) {
        LocalDate created = LocalDate.now().minusDays(random.nextInt(60));
        Date createdDate = Date.from(created.atStartOfDay(ZoneId.systemDefault()).toInstant());
        r.setRequestDate(new Date(createdDate.getTime() + random.nextInt(10 * 3_600_000)));

        int roll = random.nextInt(100);
        RequestStatus status = roll < 45 ? RequestStatus.COMPLETED
                : roll < 60 ? RequestStatus.IN_PROGRESS
                : roll < 75 ? RequestStatus.ASSIGNED
                : roll < 90 ? RequestStatus.PENDING
                : roll < 96 ? RequestStatus.REJECTED
                : RequestStatus.CANCELLED;
        r.setStatus(status);

        if (status != RequestStatus.PENDING && status != RequestStatus.CANCELLED) {
            r.setReciever(receiver); // assigned to a specific person
        }
        if (status == RequestStatus.COMPLETED || status == RequestStatus.REJECTED) {
            long hours = 1 + random.nextInt(96);
            r.setResolveDate(new Date(r.getRequestDate().getTime() + hours * 3_600_000));
        }
    }
    // Generate an animal species matching its assigned category
    private static String randomSpecies(AnimalCategory category) {
        
        String[] species = switch (category) {
            case MAMMAL -> new String[] {
                "Lion", "Tiger", "Elephant", "Giraffe",
                "Zebra", "Bear", "Gorilla", "Hedgehog",
                "Raccoon", "Beaver"
            };
                
            case REPTILE -> new String[] {
                 "Crocodile", "Alligator", "Iguana", "Python",
                "Tortoise", "Gecko", "Chameleon", "Cobra",
                "Komodo Dragon", "Monitor Lizard"
            };
                
            case BIRD -> new String[] {
                 "Eagle", "Owl", "Flamingo", "Penguin",
                "Parrot", "Peacock", "Goose", "Ostrich",
                "Toucan", "Falcon"
            };
        };
        
        return species[random.nextInt(species.length)];
    }
}
                
            
                            
            
                
                
                
            
                
            
                
                
                
               
    
            
        
    
        
    
        
    
        
    
        
    
        
    



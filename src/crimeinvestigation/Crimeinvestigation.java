
 package crimeinvestigation;

import java.io.*;
import java.util.*;
import javax.swing.SwingUtilities;

class CrimeInvestigationSystem {
    private static final String userFILE = "users.dat";
    private static final String caseFile = "cases.dat";
    private static final String CriminalFile = "criminals.dat";
    private static final String suspectFile = "suspects.dat";
    private static final String witnessFile = "witnesses.dat";

    private static List<User> users = new ArrayList<>();
    private static List<Case> cases = new ArrayList<>();
    private static List<Criminal>  criminals = new ArrayList<>();
    private static List<Suspect> suspects = new ArrayList<>();
    private static List<Witness> witnesses = new ArrayList<>();

    public static void main(String[] args) {
        loadUsersFromFile();
        loadCasesFromFile();
        loadCriminalsFromFile();
        loadSuspectsFromFile();
        loadWitnessesFromFile();

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }



    private static boolean validateNID(int nid) {
        return String.valueOf(nid).length() == 10;
    }

    public static List<User> getUsers() {
        return users;
    }

    public static List<Case> getCases() {
        return cases;
    }

    public static List<Criminal> getCriminals() {
        return criminals;
    }

    public static List<Suspect> getSuspects() {
        return suspects;
    }

    public static List<Witness> getWitnesses() {
        return witnesses;
    }

    public static void addUser(User user) {
        users.add(user);
        saveUsersToFile();
    }

    public static void addCase(Case newCase) {
        cases.add(newCase);
        saveCasesToFile();
    }

    public static void addCriminal(Criminal criminal) {
        criminals.add(criminal);
        saveCriminalsToFile();
    }

    public static void addSuspect(Suspect suspect) {
        suspects.add(suspect);
        saveSuspectsToFile();
    }

    public static void addWitness(Witness witness) {
        witnesses.add(witness);
        saveWitnessesToFile();
    }

    public static void saveUsersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(userFILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public static void saveCasesToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caseFile))) {
            oos.writeObject(cases);
        } catch (IOException e) {
            System.out.println("Error saving cases: " + e.getMessage());
        }
    }

    public static void saveCriminalsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CriminalFile))) {
            oos.writeObject(criminals);
        } catch (IOException e) {
            System.out.println("Error saving criminals: " + e.getMessage());
        }
    }

    public static void saveSuspectsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(suspectFile))) {
            oos.writeObject(suspects);
        } catch (IOException e) {
            System.out.println("Error saving suspects: " + e.getMessage());
        }
    }

    public static void saveWitnessesToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(witnessFile))) {
            oos.writeObject(witnesses);
        } catch (IOException e) {
            System.out.println("Error saving witnesses: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadUsersFromFile() {
        File file = new File(userFILE);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            users = (List<User>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadCasesFromFile() {
        File file = new File(caseFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            cases = (List<Case>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading cases: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadCriminalsFromFile() {
        File file = new File(CriminalFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            criminals = (List<Criminal>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading criminals: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadSuspectsFromFile() {
        File file = new File(suspectFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            suspects = (List<Suspect>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading suspects: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadWitnessesFromFile() {
        File file = new File(witnessFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            witnesses = (List<Witness>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading witnesses: " + e.getMessage());
        }
    }
}

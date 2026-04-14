import java.util.Scanner;

public class VotingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int votesA = 0;
        int votesB = 0;

        int voterIds[] = new int[100]; // store voter IDs
        int count = 0; // number of voters

        int choice;

        do {
            System.out.println("\n--- Online Voting System ---");
            System.out.println("1. Vote");
            System.out.println("2. Result");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Voter ID: ");
                int id = sc.nextInt();

                // check duplicate vote
                boolean alreadyVoted = false;

                for (int i = 0; i < count; i++) {
                    if (voterIds[i] == id) {
                        alreadyVoted = true;
                        break;
                    }
                }

                if (alreadyVoted) {
                    System.out.println("You already voted!");
                }
                else {

                    System.out.println("Choose Candidate:");
                    System.out.println("1. Alice");
                    System.out.println("2. Bob");

                    int c = sc.nextInt();

                    if (c == 1) {
                        votesA++;
                        voterIds[count] = id;
                        count++;
                        System.out.println("Vote given to Alice");
                    }
                    else if (c == 2) {
                        votesB++;
                        voterIds[count] = id;
                        count++;
                        System.out.println("Vote given to Bob");
                    }
                    else {
                        System.out.println("Wrong choice");
                    }
                }

            }
            else if (choice == 2) {

                System.out.println("\nResult:");
                System.out.println("Alice votes = " + votesA);
                System.out.println("Bob votes = " + votesB);

                if (votesA > votesB)
                    System.out.println("Winner = Alice");
                else if (votesB > votesA)
                    System.out.println("Winner = Bob");
                else
                    System.out.println("Tie");

            }

        } while (choice != 3);

        System.out.println("Program End");
        sc.close();
    }
}
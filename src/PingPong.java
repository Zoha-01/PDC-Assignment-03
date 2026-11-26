import mpi.*;

public class PingPong {
    public static void main(String[] args) throws MPIException {
        // 1. Initialize MPI execution environment
        MPI.Init(args);

        // 2. Determine process rank and total communicator size
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 2) {
            if (rank == 0) {
                System.out.println("Error: PingPong requires exactly 2 processes (-np 2).");
            }
            MPI.Finalize();
            return;
        }

        int[] counter = new int[1];
        counter[0] = 0;
        final int THRESHOLD = 10;
        final int TAG = 99;

        // Iterative Ping-Pong exchange until counter reaches 10
        while (counter[0] < THRESHOLD) {
            if (rank == 0) {
                System.out.println("[Process 0] Sending counter = " + counter[0] + " to Process 1");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, TAG);

                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("[Process 0] Received counter = " + counter[0] + " from Process 1");
            } else if (rank == 1) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, TAG);
                System.out.println("[Process 1] Received counter = " + counter[0] + " from Process 0 -> Incrementing");

                counter[0] = counter[0] + 1;
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, TAG);
            }
        }

        if (rank == 0) {
            System.out.println("Counter reached threshold (" + THRESHOLD + "). Exiting cleanly.");
        }

        // 3. Cleanly terminate MPI environment
        MPI.Finalize();
    }
}
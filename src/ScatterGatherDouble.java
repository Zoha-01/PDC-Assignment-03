import mpi.*;
import java.util.Arrays;

public class ScatterGatherDouble {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int UNIT_SIZE = 4;
        final int ROOT = 0;

        if (size != 4) {
            if (rank == ROOT) {
                System.out.println("Error: Run with exactly 4 processes (-np 4).");
            }
            MPI.Finalize();
            return;
        }

        int totalElements = size * UNIT_SIZE;
        int[] sendBuffer = new int[totalElements];
        int[] gatheredBuffer = new int[totalElements];
        int[] localRecvBuffer = new int[UNIT_SIZE];

        if (rank == ROOT) {
            for (int i = 0; i < totalElements; i++) {
                sendBuffer[i] = i + 1;
            }
            System.out.println("[Process 0 - Root] Initial 16-element array: " + Arrays.toString(sendBuffer));
        }

        MPI.COMM_WORLD.Scatter(
            sendBuffer, 0, UNIT_SIZE, MPI.INT,
            localRecvBuffer, 0, UNIT_SIZE, MPI.INT,
            ROOT
        );

        System.out.println("[Process " + rank + "] Received chunk: " + Arrays.toString(localRecvBuffer));

        for (int i = 0; i < UNIT_SIZE; i++) {
            localRecvBuffer[i] = localRecvBuffer[i] * 2;
        }

        System.out.println("[Process " + rank + "] Doubled chunk:  " + Arrays.toString(localRecvBuffer));

        MPI.COMM_WORLD.Gather(
            localRecvBuffer, 0, UNIT_SIZE, MPI.INT,
            gatheredBuffer, 0, UNIT_SIZE, MPI.INT,
            ROOT
        );

        if (rank == ROOT) {
            System.out.println("[Process 0 - Root] Final Gathered Doubled Array: " + Arrays.toString(gatheredBuffer));
        }

        MPI.Finalize();
    }
}

import mpi.*;
import java.util.Arrays;
public class ScatterGatherDouble {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int UNIT_SIZE = 4;
        final int ROOT = 0;
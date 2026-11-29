# Question 3: MPI Lifecycle, Communicators, and Point-to-Point Ping-Pong
## 3.1 Three-Stage MPI Application Lifecycle
- Stage 1 Initialization: Setting up runtime environment and querying process topology.
- Stage 2 Communication: Exchanging typed buffers between processes via message passing.
- Stage 3 Termination: Releasing communication resources cleanly before exit.
## 3.2 Six Core MPI Routines
- MPI_INIT (MPI.Init): Initializes the MPJ execution environment.
- MPI_COMM_SIZE (MPI.COMM_WORLD.Size): Returns total number of processes in communicator.
- MPI_COMM_RANK (MPI.COMM_WORLD.Rank): Returns unique zero-based rank ID of caller.
- MPI_SEND (MPI.COMM_WORLD.Send): Blocking point-to-point send to destination rank.
- MPI_RECV (MPI.COMM_WORLD.Recv): Blocking point-to-point receive from source rank.
- MPI_FINALIZE (MPI.Finalize): Cleanly shuts down the MPI runtime environment.
## 3.3 Point-to-Point vs Collective & Predefined Communicators
- Contrasted two-party tagged point-to-point messaging with group collective routines.
- Defined MPI_COMM_WORLD as global communicator spanning all spawned processes.
- Defined MPI_COMM_SELF as private communicator containing only the calling process.
- Defined MPI_COMM_NULL as invalid/null handle for uninitialized communicators.
## 3.4 Ping-Pong Program Architecture
- Validated communicator size equals exactly 2 processes before starting loop.
- Initialized single-element integer counter array to 0 on Process 0.
- Implemented iterative while loop running until counter reaches threshold of 10.
- Process 0 transmits counter to Process 1 and blocks on Recv for updated value.
- Process 1 receives counter, increments integer by 1, and sends back to Process 0.
- Verified clean exit of both ranks once counter hits threshold 10.

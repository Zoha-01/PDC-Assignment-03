# Question 4: Collective Communications with Scatter and Gather
## 4.1 Theoretical Mechanics of Scatter and Gather
- Explained collective communication where all communicator ranks participate together.
- Contrasted one-to-all Scatter partitioning with all-to-one Gather aggregation.
- Analyzed how Scatter slices root buffer into equal contiguous chunks by rank.
- Analyzed how Gather reassembles worker chunks sequentially by rank order at root.
## 4.2 Nine Mandatory Parameters of Scatter and Gather
- Parameter 1 sendbuf: Source buffer holding outgoing data elements.
- Parameter 2 sendoffset: Starting index offset within sendbuf.
- Parameter 3 sendcount: Number of elements transmitted per process segment.
- Parameter 4 sendtype: MPI datatype specification for outgoing elements (MPI.INT).
- Parameter 5 recvbuf: Destination buffer storing incoming data elements.
- Parameter 6 recvoffset: Starting index offset within recvbuf.
- Parameter 7 recvcount: Number of elements received per process segment.
- Parameter 8 recvtype: MPI datatype specification for incoming elements (MPI.INT).
- Parameter 9 root: Rank identifier of the coordinator process (Rank 0).
## 4.3 Parallel Array Doubling Workflow
- Validated execution across exactly 4 processes with unit chunk size of 4.
- Populated 16-element integer array [1..16] in root sendBuffer on Process 0.
- Invoked MPI.COMM_WORLD.Scatter to distribute 4 integers to each rank.
- Executed local element-wise multiplication by 2 across each worker buffer.
- Invoked MPI.COMM_WORLD.Gather to collect doubled chunks back into root buffer.
- Verified final aggregated output [2, 4, 6, ..., 32] on Process 0.

# Question 2: Cluster Execution, Device Drivers, Native Compilation, and Daemons
## 2.1 Comparison of MPJ Express Communication Drivers
- Analyzed niodev driver built on non-blocking java.nio TCP/IP socket channels.
- Evaluated niodev portability across standard Ethernet clusters without native binaries.
- Analyzed hybdev hybrid driver combining intra-node SMP shared memory with niodev.
- Highlighted hybdev latency reduction on multi-socket multicore compute nodes.
- Analyzed native device driver leveraging JNI to call native C/C++ MPI libraries.
## 2.2 Compiling nativempjdev.dll in Visual Studio
- Created an empty C++ project in Visual Studio targeting x64 architecture.
- Configured project properties Configuration Type to Dynamic Library (.dll).
- Added %JAVA_HOME%\include and %JAVA_HOME%\include\win32 to include directories.
- Added native MPI SDK Include path to C/C++ Additional Include Directories.
- Linked native MPI library directory and added msmpi.lib to Linker dependencies.
- Imported C source files and JNI headers from src/mpjdev/natmpjdev/lib/.
- Built nativempjdev.dll and deployed binary into MPJ Express lib/ folder.
## 2.3 Cluster Machines File & Daemon Administration
- Created plain-text machines configuration file listing target compute node hosts.
- Verified mpjdaemon.bat -boot starts background MPJDaemon service on localhost.
- Verified mpjdaemon.bat -status reports active daemon process ID.
- Documented mpjclean behavior for terminating hung user processes on Linux clusters.
- Verified mpjdaemon.bat -halt gracefully shuts down active daemon instances.
## 2.4 JVM Memory, CLI Arguments & Logging Configuration
- Documented passing JVM heap flags (-Xms and -Xmx) via mpjrun execution script.
- Explained how MPI.Init(args) strips MPJ flags and returns clean user arguments.
- Documented enabling DEBUG and INFO log levels in conf/log4j.properties.
- Explained verbose logging flags across execution scripts and MPJDaemon services.

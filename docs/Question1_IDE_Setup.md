# Question 1: IDE Setup, Debugger Plugin Integration, and Debugging Workflows
## 1.1 System Prerequisites
- Installed Java Development Kit (JDK) and configured JAVA_HOME environment variable.
- Extracted MPJ Express v0.44 archive to root directory and set MPJ_HOME.
- Added %JAVA_HOME%\bin and %MPJ_HOME%\bin to the Windows system PATH.
- Downloaded Eclipse IDE for Java Developers (x86_64) and extracted to local drive.
## 1.2 Debugger Plugin Installation
- Unpacked MPJ_Express_Debugger_1.0.0 archive to locate the Eclipse plugin JAR.
- Copied MPJ_Express_Debugger_1.0.0.jar into the Eclipse plugins/ directory.
- Launched eclipse.exe with Administrator privileges to register new OSGi bundles.
- Opened Run > Run Configurations and verified MPJ Express Application entry.
## 1.3 Java Project & Multicore Configuration
- Created a new Java Project named PDC_Assignment_03 in Eclipse workspace.
- Disabled module-info.java creation to maintain classpath compatibility with MPJ.
- Opened Build Path > Configure Build Path > Libraries > Add External JARs.
- Linked mpj.jar from the MPJ Express lib/ directory into the project classpath.
- Created a new MPJ Express Application launch profile in Run Configurations.
- Configured MPJ_HOME path parameter under the MPJ Parameters tab.
- Set number of processes (np = 4) and communication device (dev = multicore).
## 1.4 Local Debugging Workflow
- Assigned base JDWP debug port value 8000 under MPJ Parameters.
- Placed breakpoints in the Java editor margin to pause parallel execution.
- Launched application in Debug mode and switched to Eclipse Debug Perspective.
- Inspected individual MPI rank threads independently inside the Debug panel.
- Verified Step Into (F5), Step Over (F6), and Step Return (F7) thread controls.
## 1.5 Remote Debugging & Working Directory State Partitioning
- Contrasted localhost port-based multicore debugging with host-based cluster debugging.
- Explained working directory state partition errors caused by unshared node paths.
- Documented resolution using shared network storage (NFS/SMB) and -wdir parameter.

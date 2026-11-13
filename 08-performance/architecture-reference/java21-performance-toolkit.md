# Java 21 Performance Toolkit

Use `jcmd <pid> VM.flags`, `GC.heap_info`, and `Thread.print`; observe GC with `jstat -gc <pid> 1000`; use Java Flight Recorder for allocation, CPU, locks, threads, and GC events. Heap dumps can contain sensitive data and must be protected.

On Windows, find Java PIDs with `jcmd -l` or `Get-Process java`. Confirm the PID before running diagnostics.

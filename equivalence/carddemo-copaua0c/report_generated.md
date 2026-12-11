# COPAUA0C (generated): the Java side did not build or run

TimeWeaver setup: ignoring JPA class transformer
2026-12-10T19:31:28.852-05:00  WARN 2297157 --- [aws-mainframe-modernization-carddemo] [         task-1] org.hibernate.orm.deprecation            : HHH90000025: H2Dialect does not need to be specified explicitly using 'hibernate.dialect' (remove the property setting and it will be selected by default)
2026-12-10T19:31:28.959-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [           main] c.g.modernized.EquivalenceRunTest        : Started EquivalenceRunTest in 1.05 seconds (process running for 1.477)
2026-12-10T19:31:29.424-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [         task-1] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-12-10T19:31:29.516-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [         task-1] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-12-10T19:31:29.748-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [           main] j.LocalContainerEntityManagerFactoryBean : Closing JPA EntityManagerFactory for persistence unit 'default'
2026-12-10T19:31:29.753-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown initiated...
2026-12-10T19:31:29.754-05:00  INFO 2297157 --- [aws-mainframe-modernization-carddemo] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown completed.

Failures (1):
  JUnit Jupiter:EquivalenceRunTest:run()
    MethodSource [className = 'com.gitgalaxy.modernized.EquivalenceRunTest', methodName = 'run', methodParameterTypes = '']
    => java.lang.IllegalStateException: a queue manager for a port with no cobolrt.mq
       com.gitgalaxy.modernized.EquivalenceRunTest.mqAttach(EquivalenceRunTest.java:130)
       com.gitgalaxy.modernized.EquivalenceRunTest.run(EquivalenceRunTest.java:278)
       java.base/java.lang.reflect.Method.invoke(Method.java:569)
       java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
       java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
     Caused by: java.lang.ClassNotFoundException: com.gitgalaxy.modernized.cobolrt.cics.DetMq
       java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
       java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
       java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
       java.base/java.lang.Class.forName0(Native Method)
       java.base/java.lang.Class.forName(Class.java:377)
       com.gitgalaxy.modernized.EquivalenceRunTest.mqAttach(EquivalenceRunTest.java:128)
       [...]
Tests run: 1, Failures: 1
OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

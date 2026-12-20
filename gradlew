#!/bin/sh
APP_HOME=$( cd -P "$( dirname "$0" )" >/dev/null 2>&1 && pwd )
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar
JAVACMD=java
if [ -n "$JAVA_HOME" ] ; then JAVACMD="$JAVA_HOME/bin/java" ; fi
exec "$JAVACMD" -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"

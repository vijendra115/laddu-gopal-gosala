@echo off
setlocal
if exist keystore.properties (
  gradlew.bat bundleRelease assembleRelease
) else (
  echo Configure keystore.properties or release signing environment before release build.
  gradlew.bat bundleRelease assembleRelease
)

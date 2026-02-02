-- Run the application

mvn clean install
Navigate to Felix folder and run java -jar bin/felix.jar
install file:/path/discount-api.jar
install file:/path/discount-provider.jar
install file:/path/discount-consumer.jar
Start Bundles
start 1   // API bundle
start 2   // Provider bundle
start 3   // Consumer bundle
Stop OSGi Runtime
exit
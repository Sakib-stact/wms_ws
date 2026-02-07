# Read Me First
The following was discovered as part of building this project:

* The original package name 'com.wms.auth.wms-ws' is invalid and this project uses 'com.wms.auth.wms_ws' instead.

# Getting Started

### Subproject build

[source,groovy,tabsize=2]
----
./gradlew clean :module-auth-as:build 
----


### Reference Documentation
For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.7/gradle-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.7/gradle-plugin/packaging-oci-image.html)

### Additional Links
These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

src/main/java/com/example/applicationname/
├── domain/
│   ├── model/
│   │   └── Product.java (Domain entities, value objects)
│   └── service/
│       └── ProductService.java (Domain services/business rules - no Spring annotations)
├── application/
│   ├── port/
│   │   ├── in/
│   │   │   └── CreateProductUseCase.java (Inbound port interface)
│   │   └── out/
│   │       └── ProductRepositoryPort.java (Outbound port interface)
│   └── service/
│       └── CreateProductService.java (Implementation of inbound port/use case - where logic orchestrates)
└── infrastructure/
├── adapter/
│   ├── input/
│   │   └── web/
│   │       └── ProductController.java (REST controller - primary adapter)
│   └── output/
│       ├── db/
│       │   ├── ProductJpaEntity.java (JPA entity model)
│       │   └── ProductJpaAdapter.java (Implements ProductRepositoryPort using Spring Data JPA)
│       └── externalapi/
│           └── ExternalApiAdapter.java (Implements an external API port)
├── config/
│   └── ApplicationConfig.java (Spring @Configuration to wire beans and inject dependencies)
└── Application.java (@SpringBootApplication launcher)


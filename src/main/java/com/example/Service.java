```java
package com.example;

import java.util.Objects;

public class Service {
    
    private Dependency dependency;

    public Service(Dependency dependency) {
        this.dependency = Objects.requireNonNull(dependency, "Dependency must not be null");
    }

    public void performAction() {
        if (dependency != null) {
            dependency.execute();
        }
    }

    public void setDependency(Dependency dependency) {
        this.dependency = dependency;
    }
}

class Dependency {
    public void execute() {
        // Execution logic
    }
}
```
```java
package com.example;

import java.util.Objects;

public class Service {
    private Dependency dependency;

    public Service(Dependency dependency) {
        this.dependency = Objects.requireNonNull(dependency, "Dependency cannot be null");
    }

    public void performAction() {
        if (dependency != null) {
            dependency.execute();
        } else {
            throw new IllegalStateException("Dependency was not initialized.");
        }
    }

    // Other methods
}
```
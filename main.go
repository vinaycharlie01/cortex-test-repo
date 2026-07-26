```go
package main

import "fmt"

func main() {
	var somePointer *int
	// Ensure somePointer is initialized before dereferencing
	if somePointer != nil {
		fmt.Println(*somePointer)
	} else {
		fmt.Println("somePointer is nil, cannot dereference")
	}
}
```
package main

import "fmt"

type User struct {
	Name string
}

func main() {
	var user *User = nil
	// Code bug: accessing nil pointer
	fmt.Println("User name is:", user.Name)
}

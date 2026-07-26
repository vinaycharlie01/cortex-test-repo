package main

import "fmt"

type User struct {
	Name string
}

func main() {
	var user *User = nil
	if user != nil {
		fmt.Println("User name is:", user.Name)
	} else {
		fmt.Println("User is nil")
	}
}
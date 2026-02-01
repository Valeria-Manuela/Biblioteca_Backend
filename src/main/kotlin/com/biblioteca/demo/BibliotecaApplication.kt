package com.biblioteca.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.boot.runApplication

@SpringBootApplication
@EntityScan("com.biblioteca.demo.Model")
class BibliotecaApplication

fun main(args: Array<String>) {
	runApplication<BibliotecaApplication>(*args)
}

package com.MyFirstProject;

public class Course {
		
	private int id;
	private String name;
	private String author;
	
	
	
	
	
	// need to create some methods
	// constructor
	// Getters
	// toString
	
	
	//below is Constructor
	
	public Course(int id, String name, String author) {
		super();
		this.id = id;
		this.name = name;
		this.author = author;
	}
	
	
	// below is Getters 
	
		public int getId() {
			return id;
		}


		
		public String getName() {
			return name;
		}


		public String getAuthor() {
			return author;
		}
		
		
	// below is toString method
	
	@Override
	public String toString() {
		return "Course [id=" + id + ", name=" + name + ", author=" + author + "]";
	}


	
}

// when ever we print an object of the course class the toString method is called and all tgh details of the course will be printed 

// Getters used for retrieve the value of or when ever we need them course

// The super() in Java is a reference variable that is used to refer parent class constructors. 
//super can be used to call parent class' variables and methods. super() can be used to call parent class' constructors only.

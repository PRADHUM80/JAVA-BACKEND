package com.forcliy.HashColission;

import java.util.HashSet;

public class Student
{
	int id;

	public Student(int id) {
		super();
		this.id = id;
	}
	
	@Override
	public int hashCode() {
        return 10; // Same hash code for every object
    }

}


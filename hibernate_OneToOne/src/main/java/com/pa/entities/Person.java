package com.pa.entities;

import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table

public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "p_id")
	@SequenceGenerator(name = "p_id", sequenceName = "person_id", initialValue = 1001,allocationSize = 1)
	@Column
	private int personId;
	
	@Column
	private String name;
	
	@Column(unique = true)
	private long contactNumber;
	
	@Column
	private LocalDate dob;
	
	@Column
	private int age;
	//cascadeType.all will save,update automatically the details of address into person
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn
	private Address address;
	
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public int getPersonId() {
		return personId;
	}

	public void setPersonId(int personId) {
		this.personId = personId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [personId=" + personId + ", name=" + name + ", contactNumber=" + contactNumber + ", dob=" + dob
				+ ", age=" + age + ", address=" + address + "]";
	}

}

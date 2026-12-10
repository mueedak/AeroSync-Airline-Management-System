#include "Person.h"
#include<iostream>
using namespace std;

Person::Person()
{
	name = "";
	email = "";
	phone = 0;
	age = 0;
	id = 0;
}

Person::Person(string name, string email, int phone,int id, int age)
{
	this->name = name;
	this->email = email;
	this->phone = phone;
	this->age = age;
	this->id = id;
}

Person::~Person() {};

void Person::setName(string n)
{
	name = n;
}

void Person::setEmail(string e)
{
	email = e;
}

void Person::setPhone(int ph)
{
	phone = ph;
}

string Person::getName()
{
	return name;
}

string Person::getEmail()
{
	return email;

}

int Person::getPhone()
{
	return phone;
}

void Person::setAge(int a)
{
	age = a;
}

void Person::setId(int ID)
{
	id = ID;
}

int Person::getAge()
{
	return age;
}

int Person::getId()
{
	return id;
}

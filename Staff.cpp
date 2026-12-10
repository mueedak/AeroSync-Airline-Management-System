#include "Staff.h"
#include<iostream>
using namespace std;

Staff::Staff()
{
	position = "";
	salary = 0;
}

Staff::Staff(string name, int id, int age, string position, double salary)
	: Person(name, "", 0, id, age), position(position), salary(salary) {
}

void Staff::displayInfo() const
{
	cout << "\n=| STAFF INFORMATION |=";
	cout << "\nName: " << name;
	cout << "\nID: " << id;
	cout << "\nAge: " << age;
	cout << "\nPosition: " << position;
	cout << "\nSalary: " << salary;

}

void Staff::updateInfo()
{
	cout << "\nEnter New Name: ";
	getline(cin, name);
	cout << "\nEnter New Position: ";
	getline(cin, position);
	cout << "\nEnter New Salary: ";
	cin >> salary;
}
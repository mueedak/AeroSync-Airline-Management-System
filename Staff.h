#ifndef STAFF_H
#define STAFF_H

#include"Person.h"
#include<string>
using namespace std;

class Staff: public Person
{
private:
	string position;
	double salary;

public:
	Staff();
	Staff(string name, int id, int age, string position, double salary);

	void setPosition(string pos);
	void setSalary(double sal);

	string getPosition();
	double getSalary();



	void displayInfo() const override;
	void updateInfo() override;
};

#endif // !STAFF_H
#ifndef PERSON_H
#define PERSON_H

#include<string>
using namespace std;

class Person
{
protected:

	string name;
	string email;
	int phone;
	int id;
	int age;

public:
	Person();
	Person(string name, string email, int phone, int id, int age);
	~Person();


	void setName(string name);
	void setEmail(string email);
	void setPhone(int phone);
	void setAge(int age);
	void setId(int id);
	
	string getName();
	string getEmail();
	int getPhone();
	int getAge();
	int getId();


	virtual void displayInfo() const=0;
	virtual void updateInfo()=0;
};

#endif // !PERSON_H
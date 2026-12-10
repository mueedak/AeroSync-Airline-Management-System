#include "Passenger.h"
#include"Booking.h"
#include<iostream>
#include<iomanip>
#include<fstream>
#include<string>
using namespace std;


int Passenger::totalPassengers = 0;
Passenger::Passenger() :Person() {};
Passenger::Passenger(string name,string email,string password,int phone,int age)
	:Person(name, email, phone,0, age), password(password)
{
    totalPassengers++;
};

int Passenger::getTotalPassengers() {
    return totalPassengers;
}

bool Passenger::checkPassword(string pass) const {
	return password == pass;
}

void Passenger::displayInfo() const
{
	cout << "\n== Passenger Informaion ==";
	cout << "\nName: " << name;
	cout << "\nEmail: " << email;
	cout << "\nContact No: " << phone;
	cout << "\nAge: " << age;
}

void Passenger::updateInfo()
{
	cout << "\nEnter New Name: ";
	getline(cin, name);
	cout << "\nEnter New Contact No: ";
	cin >> phone;
}


void Passenger::saveToFile() {
    ofstream file("passengers.txt", ios::app);
    file << name << " "
        << email << " "
        << phone << " "
        << id << " "
        << age << " "
        << password << endl;
    file.close();
    cout << "\nUser Saved!\n";
}

bool Passenger::loadFromFile(string userEmail)
{
    ifstream file("passengers.txt");

    string fileName, fileEmail, filePassword;
    int filePhone, fileId, fileAge;

    while (file >> fileName >> fileEmail >> filePhone
        >> fileId >> fileAge >> filePassword)
    {
        if (fileEmail == userEmail)
        {
            name = fileName;
            email = fileEmail;
            phone = filePhone;
            id = fileId;
            age = fileAge;
            password = filePassword;

            file.close();
            return true;
        }
    }

    file.close();
    return false;
}




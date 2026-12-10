#ifndef PASSENGER_H
#define PASSENGER_H

#include"Person.h"
#include"Flight.h"
#include"Booking.h"
#include<string>
#include<vector>

class Passenger: public Person
{
private:
	
	static int totalPassengers;
	string password;
	vector<string> bookedFlights;

public:
	Passenger();
	Passenger(string name,string email,string password,int phone, int age);

	// FILE HANDLING METHODS
	void saveToFile();                    // Save to passengers.txt
	bool loadFromFile(string email);  // Load from file
	string getName() const { return name; }
	string getEmail() const { return email; }

	static int getTotalPassengers();
	bool checkPassword(string pass) const;

	void displayInfo() const override;
	void updateInfo() override;

	//bool bookFlight(vector<Flight>& flights);
	void cancelFlight(vector<Flight>& flights);
	void viewBookedFlights(const vector<Flight>& flights) const;

	//void viewBookingHistory() const;
	//void cancelBookingRecord();


};

#endif // !PASSENGER_H


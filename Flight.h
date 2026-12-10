#ifndef FLIGHT_H
#define FLIGHT_H

#include"Person.h"
#include<string>

class Booking;

class Flight
{
	friend class Booking;

	private:
		string flightNo;
		string departureCity;
		string departureTime;
		string arrivalCity;
		string arrivalTime;
		string date;

		int totalSeats;
		int availSeats;
		double ticketPrice; //BASE PRICE (Eco, Domestic, Adult)

		string* bookedSeats;
		int bookedCount;
		int maxSeats;
		string tourType; // Domestic/International

		// Seat class capacities
		int firstClassSeats;
		int businessSeats;
		int economySeats;

		// Seat class booked counts
		int firstClassBooked;
		int businessBooked;
		int economyBooked;

public:
	 
	Flight();
	Flight(string flightNum, string depCity, string arrCity, string depTime,string date, string arrTime,
			int seats, double price,string tourType="Domestic", int firstClass=0,
			int business=0,int economy=0);

	~Flight();

	Flight(const Flight& other); //copy constructor
	Flight& operator=(const Flight& other); //Assignment Operator




	string getTourType() const;
	string getFlightNumber() const;
	string getDepartureCity() const;
	string getArrivalCity()const;
	string getDate() const;
	string getDepartureTime() const;  
	string getArrivalTime() const;
	int getAvailableSeats() const;
	double getTicketPrice() const;
	bool isFlightFull() const;

	int getAvailableSeatsByClass(const string& seatClass) const;

	//PRICING
	double calculatePrice(const string& seatClass,
		const string& passengerType) const;

	bool bookSeat(string passengerKey,
		const string& seatClass,
		const string& passengerType);

	void cancelBooking(string passengerId);
	void displayFlightInfo() const;
	void displaySeatAvailability() const;
	void displayBasicInfo() const;
	
};

#endif // !FLIGHT_H
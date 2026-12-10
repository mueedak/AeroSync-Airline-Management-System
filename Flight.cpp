#include "Flight.h"
#include"Booking.h"
#include<iomanip>
#include<iostream>
#include<string>

string Flight::getDepartureCity() const
{
	return departureCity;
}

string Flight::getDate() const 
{ 
	return date;
}

string Flight::getArrivalCity() const
{
	return arrivalCity;
}

string Flight::getFlightNumber() const
{
	return flightNo;
}

int Flight::getAvailableSeats() const
{
	return availSeats;
}

double Flight::getTicketPrice() const
{
	return ticketPrice;
}

bool Flight::isFlightFull() const
{
	return availSeats == 0;
}

string Flight:: getTourType() const
{
	return tourType;
}

string Flight::getDepartureTime() const {
	return departureTime;
}

string Flight::getArrivalTime() const {
	return arrivalTime;
}


int Flight::getAvailableSeatsByClass(const string& seatClass) const {
	if (seatClass == "First Class") return firstClassSeats - firstClassBooked;
	if (seatClass == "Business")    return businessSeats - businessBooked;
	return                                 economySeats - economyBooked;
}



double Flight::calculatePrice(const string& seatClass,
	const string& passengerType) const
{
	double seatMult = 1.0;
	double passMult = 1.0;

	// Seat class multiplier
	if (seatClass == "Business")
		seatMult = 1.8;

	else if (seatClass == "First Class")
		seatMult = 2.5;

	// Passenger type multiplier
	if (passengerType == "Child")
		passMult = 0.75;

	else if (passengerType == "Infant")
		passMult = 0.10;

	return ticketPrice * seatMult * passMult;
}



Flight::Flight()
{
	flightNo = "";
	departureCity = "";
	arrivalCity = "";
	date = "";
	departureTime = "";
	arrivalTime = "";
	tourType=("Domestic");
	date = "";
	totalSeats = 0;
	availSeats = 0;
	ticketPrice = 0;
	bookedCount = 0;
	maxSeats = 0;

	firstClassSeats = 0;
	businessSeats = 0; 
	economySeats = 0;

	firstClassBooked = 0;
	businessBooked = 0;
	economyBooked = 0;

	bookedSeats = nullptr;
	
}

Flight::Flight(string flightNum, string depCity, string arrCity,
	string depDate,string depTime, string arrTime, int seats, double price,string tourType,
	int firstClass, int business, int economy )
	: flightNo(flightNum), departureCity(depCity), arrivalCity(arrCity),date(depDate),
	departureTime(depTime), arrivalTime(arrTime),tourType(tourType), totalSeats(seats),
	availSeats(seats), ticketPrice(price), bookedCount(0), maxSeats(seats),
	firstClassBooked(0),businessBooked(0),economyBooked(0)

{

	if (firstClass == 0 && business == 0 && economy == 0) {
		firstClassSeats = seats / 5;
		businessSeats = seats / 5;
		economySeats = seats - firstClassSeats - businessSeats;
	}
	else {
		if (firstClass + business + economy != seats) {
			cout << "\nInvalid seat distribution!";

			firstClassSeats = seats / 5;
			businessSeats = seats / 5;
			economySeats = seats - firstClassSeats - businessSeats;
		}
		else {
			firstClassSeats = firstClass;
			businessSeats = business;
			economySeats = economy;
		}
	}


	//  DYNAMIC ALLOCATION
	bookedSeats = new std::string[maxSeats];

	// Initialize to empty strings
	for (int i = 0; i < maxSeats; i++) {
		bookedSeats[i] = "";
	}
}

Flight::~Flight()
{
	delete[] bookedSeats;
}

Flight::Flight(const Flight& other)
	: flightNo(other.flightNo), departureCity(other.departureCity),
	arrivalCity(other.arrivalCity), departureTime(other.departureTime),
	arrivalTime(other.arrivalTime),tourType(other.tourType),
	totalSeats(other.totalSeats),availSeats(other.availSeats),
	ticketPrice(other.ticketPrice),
	bookedCount(other.bookedCount), maxSeats(other.maxSeats),
	firstClassSeats(other.firstClassSeats),
	businessSeats(other.businessSeats),
	economySeats(other.economySeats),
	firstClassBooked(other.firstClassBooked),
	businessBooked(other.businessBooked),
	economyBooked(other.economyBooked)
{

	//  DEEP COPY
	bookedSeats = new string[maxSeats];
	for (int i = 0; i < bookedCount; i++) {
		bookedSeats[i] = other.bookedSeats[i];
	}
}

Flight& Flight::operator=(const Flight& other) {
	if (this != &other) {
		delete[] bookedSeats;  // Cleanup old memory

		// Copy all data
		flightNo = other.flightNo;
		departureCity = other.departureCity;
		arrivalCity = other.arrivalCity;
		departureTime = other.departureTime;
		arrivalTime = other.arrivalTime;
		tourType = other.tourType;
		totalSeats = other.totalSeats;
		availSeats = other.availSeats;
		ticketPrice = other.ticketPrice;
		bookedCount = other.bookedCount;
		maxSeats = other.maxSeats;
		firstClassSeats = other.firstClassSeats;
		businessSeats = other.businessSeats;
		economySeats = other.economySeats;
		firstClassBooked = other.firstClassBooked;
		businessBooked = other.businessBooked;
		economyBooked = other.economyBooked;

		//  DEEP COPY ARRAY
		bookedSeats = new string[maxSeats];
		for (int i = 0; i < bookedCount; i++) {
			bookedSeats[i] = other.bookedSeats[i];
		}
	}
	return *this;
}

bool Flight::bookSeat(string passengerKey,const string& seatClass,
						const string& passengerType) 
{


	if (seatClass == "First Class" &&
		firstClassBooked >= firstClassSeats) {
		cout << "\nNo First Class seats available!";
		return false;
	}
	if (seatClass == "Business" &&
		businessBooked >= businessSeats) {
		cout << "\nNo Business Class Seats Available!";
		return false;
	}
	if (seatClass == "Economy" &&
		economyBooked >= economySeats) {
		cout << "\nNo Economy Class Seats Available!";
		return false;
	}
	string key = passengerKey + "_" + seatClass;
	for (int i = 0; i < bookedCount; i++) {
		if (bookedSeats[i] == key) {
			cout << "\nAlready Booked This Class on Flight!";
			return false;
		}
	}

	// Book
	bookedSeats[bookedCount++] = key;
	availSeats--;

	if (seatClass == "First Class") firstClassBooked++;
	else if (seatClass == "Business")    businessBooked++;
	else                                  economyBooked++;

	// Show final price
	double finalPrice = calculatePrice(seatClass, passengerType);
	cout << fixed << setprecision(2);
	cout << "\n--- Booking Summary ---";
	cout << "\nFlight     : " << flightNo;
	cout << "\nTour Type  : " << tourType;
	cout << "\nSeat Class : " << seatClass;
	cout << "\nPassenger  : " << passengerType;
	cout << "\nFinal Price: $" << finalPrice;
	cout << "\n-----------------------";

	return true;

}

void Flight::cancelBooking(string passengerKey) {


	for (int i = 0; i < bookedCount; i++) {
		// Key starts with passengerId_
		string key = bookedSeats[i];
		if (key.find(passengerKey + "_") == 0) {
			// Detect which class to free
			string seatClass = key.substr(passengerKey.size() + 1);
			if (seatClass == "First Class") firstClassBooked--;
			else if (seatClass == "Business")    businessBooked--;
			else                                  economyBooked--;

			// Shift array left
			for (int j = i; j < bookedCount - 1; j++)
				bookedSeats[j] = bookedSeats[j + 1];

			bookedSeats[bookedCount - 1] = "";
			bookedCount--;
			availSeats++;
			return;
		}
	}
}

void Flight::displayFlightInfo() const
{
	cout<< "\n=== Flight Information ===";
	cout << "\nFlight No: " << flightNo;
	cout << "\nTour Type: " << tourType;
	cout << "\nFrom: " << departureCity << "-> To: " << arrivalCity;
	cout << "\nDate: " << date;
	cout << "\nDeparture: " << departureTime << " Arrival: " << arrivalTime;
	cout << "\nSeats Available: " << availSeats << "/" << totalSeats;
	cout << "\nBase Price: "<<fixed<<setprecision(2) << ticketPrice << endl;
	//displaySeatAvailability();
}


void Flight::displaySeatAvailability() const {
	cout << "\n--- Seat Availability ---";
	cout << "\nFirst Class : " << (firstClassSeats - firstClassBooked)
		<< "/" << firstClassSeats
		<< "  [PKR " << fixed << setprecision(2)
		<< calculatePrice("First Class", "Adult") << " adult]";
	cout << "\nBusiness    : " << (businessSeats - businessBooked)
		<< "/" << businessSeats
		<< "  [PKR " << calculatePrice("Business", "Adult") << " adult]";
	cout << "\nEconomy     : " << (economySeats - economyBooked)
		<< "/" << economySeats
		<< "  [PKR " << calculatePrice("Economy", "Adult") << " adult]";
}

void Flight::displayBasicInfo() const
{
	cout << "\n=== Flight Information ===";
	cout << "\nFlight No  : " << flightNo;
	cout << "\nTour Type  : " << tourType;
	cout << "\nFrom       : " << departureCity << "\t -> To: " << arrivalCity;
	cout << "\nDeparture  : " << departureTime;
	cout << "\nArrival    : " << arrivalTime;
}
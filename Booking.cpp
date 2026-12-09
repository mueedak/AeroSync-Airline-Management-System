#include "Booking.h"
#include"Flight.h"
#include"Passenger.h"
#include"Ticket.h"
#include<iostream>

Booking::Booking() : passengerName(""), passengerEmail(""), flightNo(""),
deptCity(""),arrCity(""), seatClass(""), passengerType(""), finalPrice(0.0),
baggageType("7KG"), baggageCost(0.0) {}

Booking::Booking(string passName, string passEmail, string flightNumber,string depCity,string arrCity
    ,string sClass,string passType, double price,string bagType, double bagCost)
    : passengerName(passName), passengerEmail(passEmail), flightNo(flightNumber),deptCity(depCity)
    ,arrCity(arrCity),seatClass(sClass), passengerType(passType), finalPrice(price),
    baggageType(bagType),baggageCost(bagCost) {
}

double Booking::calculatePrice(const Flight& flight, const string& sClass,
    const string& passType) const {
    double seatMult = 1.0;
    double passMult = 1.0;

    if (sClass == "Business") seatMult = 1.8;
    else if (sClass == "First Class") seatMult = 2.5;

    if (passType == "Child") passMult = 0.75;
    else if (passType == "Infant") passMult = 0.10;

    return flight.getTicketPrice() * seatMult * passMult;
}

bool Booking::bookFlight(Passenger& passenger, vector<Flight>& flights) {
    // City selection
    string depCity, arrCity;
    string domesticCities[] = {
        "[ISL] Islamabad", "[LHR] Lahore", "[KHI] Karachi", "[PWR] Peshawar"
    };
    string internationalCities[] = {
        "[DUB] Dubai", "[IST] Istanbul", "[DOH] Doha", "[JED] Jeddah", "[TOK] Tokyo"
    };

    int typeChoice;
    cout << "\n+=======|BOOK FLIGHT|=======+" << endl;
    cout << "\nSelect Tour Type:";
    cout << "\n1. Domestic";
    cout << "\n2. International";
    cout << "\nEnter choice: ";
    cin >> typeChoice;
    string tourFilter = (typeChoice == 2) ? "International" : "Domestic";

    int depChoice, arrChoice;
    if (tourFilter == "Domestic")
    {
        cout << "\n===| Domestic Cities |===";
        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }
        cout << "\nSelect Departure City: ";
        cin >> depChoice;
        depCity = domesticCities[depChoice - 1];

        cout << "\nSelect Arrival City: ";
        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }
        cout << "\nEnter choice: ";
        cin >> arrChoice;
        arrCity = domesticCities[arrChoice - 1];
    }
    else
    {
        cout << "\n===| International Flight |===";
        cout << "\nSelect Departure City (Pakistan):";
        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }
        cout << "\nEnter Choice: ";
        cin >> depChoice;
        depCity = domesticCities[depChoice - 1];

        cout << "\nSelect Destination City:";
        for (int i = 0; i < 5; i++) {
            cout << "\n" << i + 1 << ". " << internationalCities[i];
        }
        cout << "\nEnter choice: ";
        cin >> arrChoice;
        arrCity = internationalCities[arrChoice - 1];
    }

    if (depCity == arrCity) {
        cout << "\nDeparture and Arrival cities cannot be same!";
        return false;
    }

    // Find available flights using getline method
    vector<pair<int, Flight>> availableFlights;
    ifstream fin("flights.txt");
    if (!fin) {
        cout << "\nNo Flights Available!";
        return false;
    }

    string flightNoStr, fileTourType, fileDepCity, fileArrCity;
    string depDate,depTime, arrTime, seatsStr, firstStr, busStr, ecoStr, priceStr;
    int index = 0;

    cout << "\n\nSearching for Flights From " << depCity << " To " << arrCity << "...\n";

    while (getline(fin, flightNoStr, '|'))
    {
        getline(fin, fileTourType, '|');
        getline(fin, fileDepCity, '|');
        getline(fin, fileArrCity, '|');
        getline(fin, depDate, '|');
        getline(fin, depTime, '|');
        getline(fin, arrTime, '|');
        getline(fin, seatsStr, '|');
        getline(fin, firstStr, '|');  
        getline(fin, busStr, '|');   
        getline(fin, ecoStr, '|');
        getline(fin, priceStr);

        if (fileDepCity == depCity && fileArrCity == arrCity && fileTourType == tourFilter) {
            Flight f(flightNoStr, fileDepCity, fileArrCity,depDate, depTime, arrTime,
                stoi(seatsStr), stod(priceStr), fileTourType, stoi(firstStr), stoi(busStr), stoi(ecoStr));
            availableFlights.push_back({ index, f });
        }
        index++;
    }
    fin.close();

    if (availableFlights.empty()) {
        cout << "\nNo Flights Available for the Selected Route!";
        return false;
    }

    // Display available flights
    cout << "\n========== AVAILABLE FLIGHTS ==========\n";
    for (size_t i = 0; i < availableFlights.size(); ++i) {
        cout << "\n" << i + 1 << ". ";
        availableFlights[i].second.displayFlightInfo();
    }

    // Select flight
    int flightChoice;
    cout << "\nSelect Flight (1-" << availableFlights.size() << "): ";
    cin >> flightChoice;

    if (flightChoice < 1 || flightChoice >(int)availableFlights.size()) {
        cout << "\nInvalid choice!";
        return false;
    }

    Flight& selectedFlight = availableFlights[flightChoice - 1].second;
    selectedFlight.displaySeatAvailability();
    cout << endl;

    // Select seat class
    int seatChoice;
    cout << "\nSelect Seat Class:";
    cout << "\n1. Economy     [Base Price]";
    cout << "\n2. Business    [1.8x Price]";
    cout << "\n3. First Class [2.5x Price]";
    cout << "\nEnter choice: ";
    cin >> seatChoice;

    string seatClass;
    if (seatChoice == 2) seatClass = "Business";
    else if (seatChoice == 3) seatClass = "First Class";
    else seatClass = "Economy";

    // Select passenger type
    int passChoice;
    cout << "\nSelect Passenger Type:";
    cout << "\n1. Adult  [Full Price]";
    cout << "\n2. Child  [75% Price]";
    cout << "\n3. Infant [10% Price]";
    cout << "\nEnter choice: ";
    cin >> passChoice;

    string passType;
    if (passChoice == 2) passType = "Child";
    else if (passChoice == 3) passType = "Infant";
    else passType = "Adult";

    Baggage baggage;
    baggage.selectBaggage();

    baggageType = baggage.getType();
    baggageCost = baggage.getCost();


    // Price preview and confirmation
    double previewPrice = calculatePrice(selectedFlight, seatClass, passType)+baggage.getCost();
    cout << fixed << setprecision(2);
    cout << "\nEstimated Price: PKR" << previewPrice;
    cout << "\nConfirm booking? (1=Yes / 2=No): ";
    int confirm;
    cin >> confirm;

    if (confirm != 1) {
        cout << "\nBooking cancelled.";
        return false;
    }

    // Create passenger key (name + email)
    string passengerKey = passenger.getName() + "_" + passenger.getEmail();

    // Book the flight - NO ID NEEDED
    if (selectedFlight.bookSeat(passengerKey, seatClass, passType)) {

        updateFlightSeatsInFile(selectedFlight.getFlightNumber(),seatClass);

        *this = Booking(
            passenger.getName(),
            passenger.getEmail(),
            selectedFlight.getFlightNumber(),
            depCity,
            arrCity,
            seatClass,
            passType,
            previewPrice,
            baggageType,
            baggageCost
        );


        saveBookingToFile();

        Ticket t(
            passenger.getName(),
            passenger.getEmail(),
            selectedFlight.getFlightNumber(),
            depCity,
            arrCity,
            depDate,
            depTime,
            arrTime,
            seatClass,
            passType,
            previewPrice,
            baggageType
        );

        t.generateTicket();

        cout << "\nFlight Booked Successfully!"<<endl;
        return true;
    }

    return false;
}
void Booking::cancelBooking(Passenger& passenger, vector<Flight>& flights) {
    cout << "\n+========|CANCEL BOOKING|========+";
    cout << "\n\nEnter Name: ";
    string inputName;
    cin.ignore();
    getline(cin, inputName);

    cout << "Enter Email: ";
    string inputEmail;
    getline(cin,inputEmail);

    // FIRST PASS: Show bookings
    cout << "\n=== Your Bookings ===\n";
    ifstream fin("bookings.txt");

    if (!fin)
    {
        cout << "Error Reading in file";
    }
    string fileName, fileEmail, fNo,fDep,fArr ,sClass, pType, bagType, bagCostStr, priceStr;
    while (getline(fin, fileName, '|')) {
        getline(fin, fileEmail, '|');
        getline(fin, fNo, '|');
        getline(fin, fDep, '|');
        getline(fin, fArr, '|');
        getline(fin, sClass, '|');
        getline(fin, pType, '|');
        getline(fin, bagType, '|');
        getline(fin, bagCostStr, '|');
        getline(fin, priceStr);

        if (fileName == inputName && fileEmail == inputEmail) {
            cout << "\nFlight No: " << fNo;
            cout << "\nFrom" << fDep;
            cout << "-> To: " << fArr;
            cout << "\nClass: " << sClass;
            cout << "\nType: " << pType;
            cout << "\nBaggage: " << bagType;
            cout << "\nPrice: " << priceStr;
            cout << endl;
        }
    }
    fin.close();

    // SECOND PASS: Verify specific flight
    string flightNum;
    cout << "\nEnter Flight No: ";
    cin >> flightNum;

    // Verify exists (third pass)
    ifstream finVerify("bookings.txt");
    bool exists = false;
    string vDep, vArr;
    while (getline(finVerify, fileName, '|')) {
        getline(finVerify, fileEmail, '|');
        getline(finVerify, fNo, '|');
        getline(finVerify, vDep, '|');
        getline(finVerify, vArr, '|');
        getline(finVerify, sClass, '|');
        getline(finVerify, pType, '|');
        getline(finVerify, bagType, '|');
        getline(finVerify, bagCostStr, '|');
        getline(finVerify, priceStr);

        if (fileName == inputName && fileEmail == inputEmail && fNo == flightNum) {
            exists = true;
            break;
        }
    }
    finVerify.close();

    if (!exists) {
        cout << "\nFlight not found!";
        return;
    }

    // Confirm & Delete
    cout << "\nConfirm Cancellation? (1=Yes): ";
    int yes; cin >> yes;
    if (yes == 1) {
        string key = inputName + "_" + inputEmail;
        // Update flights
        for (auto& f : flights) {
            if (f.getFlightNumber() == flightNum) {
                f.cancelBooking(key);
            }
        }
        // Remove from file
        removeBookingFromFile(inputName, inputEmail, flightNum);
        cout << "\nCancellation Done!";
    }
}
void Booking::viewBookedFlights(const Passenger& passenger, const vector<Flight>& flights) const {

    cout << "\n\n+=======|VIEW BOOKED FLIGHT|=======+";
    cout << "\nEnter Informtion to View Booked Flights";
    cout << "\nEnter Name: ";
    string inputName;
    cin.ignore();
    getline(cin, inputName);

    cout << "Enter Email: ";
    string inputEmail;
    getline(cin, inputEmail);


    ifstream fin("bookings.txt");
    if (!fin) {
        cout << "\nNo Booked Flights!";
        return;
    }

    bool hasBookings = false;
    string passName, passEmail, fNo, vDep, vArr, sClass, pType, priceStr;
    string baggageType, baggageCostStr;
    cout << "\n== Booked Flights ==";

    while (getline(fin, passName, '|'))
    {
        getline(fin, passEmail, '|');
        getline(fin, fNo, '|');
        getline(fin, vDep, '|');
        getline(fin, vArr, '|');
        getline(fin, sClass, '|');
        getline(fin, pType, '|');
        getline(fin, baggageType, '|');
        getline(fin, baggageCostStr, '|');
        getline(fin, priceStr);

        if (passName == inputName && passEmail == inputEmail) {
            cout << "\nFlight No: " << fNo;
            cout << "\nFrom" << vDep;
            cout << "-> To: " << vArr;
            cout << "\nClass: " << sClass;
            cout << "\nType: " << pType;
            cout << "\nBaggage Type: " << baggageType;
            cout << "\nBaggage Cost: " << baggageCostStr;
            cout << "\nPrice: " << priceStr;
            cout << endl;
        }
    }
    fin.close();
    //if (!hasBookings) cout << "\nNo Booked Flights!";
}

void Booking::saveBookingToFile() const {
    ofstream fout("bookings.txt", ios::app);
    fout << passengerName << "|"
         << passengerEmail << "|"
         << flightNo << "|"
         << deptCity<<"|" 
         << arrCity<<"|"
         << seatClass<< "|"
         << passengerType << "|"
         << baggageType << "|"
         << baggageCost << "|"
        << fixed << setprecision(2) << finalPrice << endl;
    fout.close();
}

bool Booking::loadBookingFromFile(const string& passEmail) {
    ifstream fin("bookings.txt");
    string passName, fileEmail, fNo,vDep,vArr, sClass, pType,bagType, bagCostStr, priceStr;

    while (getline(fin, passName, '|'))
    {
        getline(fin, fileEmail, '|');
        getline(fin, fNo, '|');
        getline(fin, vDep, '|');
        getline(fin, vArr, '|');
        getline(fin, sClass, '|');
        getline(fin, pType, '|');
        getline(fin, bagType, '|');
        getline(fin, bagCostStr, '|');
        getline(fin, priceStr);

        if (fileEmail == passEmail) {
            passengerName = passName;
            passengerEmail = fileEmail;
            flightNo = fNo;
            seatClass = sClass;
            passengerType = pType;
            baggageType = bagType;
            baggageCost = stod(bagCostStr);

            finalPrice = stod(priceStr);
            fin.close();
            return true;
        }
    }
    fin.close();
    return false;
}

void Booking::removeBookingFromFile(const string& passName, const string& passEmail, const string& flightNum) {
    // Read all bookings into temp file
    ifstream fin("bookings.txt");
    ofstream fout("temp_bookings.txt");

    if (!fin || !fout) {
        cout << "\nFile error during cleanup!";
        return;
    }

    string fileName, fileEmail, fNo,rDep,rArr, sClass, pType,bagType, bagCostStr, priceStr;
    bool deleted = false;

    while (getline(fin, fileName, '|'))
    {
        getline(fin, fileEmail, '|');
        getline(fin, fNo, '|');
        getline(fin, rDep, '|');
        getline(fin, rArr, '|');
        getline(fin, sClass, '|');
        getline(fin, pType, '|');
        getline(fin, bagType, '|');
        getline(fin, bagCostStr, '|');
        getline(fin, priceStr);

        if (!(fileName == passName && fileEmail == passEmail && fNo == flightNum)) {
            fout << fileName << "|" << fileEmail << "|" << fNo << "|" << rDep << "|"
                << rArr << "|"<< sClass << "|" << pType << "|" << bagType << "|"
                << bagCostStr << "|" << priceStr << endl;
        }
        else {
            deleted = true;
        }
    }

    fin.close();
    fout.close();

    // Replace original file
    remove("bookings.txt");
    rename("temp_bookings.txt", "bookings.txt");
}

void Booking::updateFlightSeatsInFile(const string& flightNo, const string& seatClass)
{
    ifstream fin("flights.txt");
    ofstream fout("temp.txt");

    string fNo, type, dep, arr, date;
    string depTime, arrTime, priceStr;
    string totalStr, firstStr, busStr, ecoStr; 

    while (getline(fin, fNo, '|'))
    {
        getline(fin, type, '|');
        getline(fin, dep, '|');
        getline(fin, arr, '|');
        getline(fin, date, '|');
        getline(fin, depTime, '|');
        getline(fin, arrTime, '|');
        getline(fin, totalStr, '|');
        getline(fin, firstStr, '|');  
        getline(fin, busStr, '|');    
        getline(fin, ecoStr, '|');    
        getline(fin, priceStr);

        int total = stoi(totalStr);
        int first = stoi(firstStr);
        int bus = stoi(busStr);
        int eco = stoi(ecoStr);

        if (fNo == flightNo)
        {
            total--;
            if (seatClass == "First Class") 
                first--;
            else if (seatClass == "Business")
                bus--;
            else
                eco--;
        }

        fout << fNo << "|"
             << type << "|" 
             << dep << "|"
             << arr << "|"
             << date << "|"
             << depTime << "|"
             << arrTime << "|"
             << total << "|" << first << "|" << bus << "|" << eco << "|"
             << priceStr << endl;
    }

    fin.close();
    fout.close();
    remove("flights.txt");
    rename("temp.txt", "flights.txt");
}
#include "Admin.h"
#include<iostream>
#include<iomanip>
#include<fstream>

using namespace std;

Admin::Admin() : Person(), username("admin"), password("admin123") {}
Admin::Admin(string name, int id, string uname, string pwd)
    : Person(name,"",0, id, 0), username(uname), password(pwd) {
}

bool Admin::login(string uname, string pwd) {
    return (username == uname && password == pwd);
}

void Admin::displayInfo() const
{
    cout << "\n=== Admin Information ===";
    cout << "\nName: " << name;
    cout << "\nID: " << id;
    cout<< "\nUsername: " << username << std::endl;
}

void Admin::updateInfo() {
    cout << "Update admin info not allowed!";
}

void Admin::addStaff() {
    string name;
    int age, id;
    cout << "\n+======|ADD STAFF|======+" << endl;
    cout << "\nEnter Staff Name: ";
    cin.ignore();
    getline(cin, name);

    cout << "Enter Staff ID: ";
    cin >> id;

    cout << "Enter Age: ";
    cin >> age;

    // POSITION SELECTION
    cout << "\n=== Select Position ===";
    cout << "\n1. Pilot [Salary: 200000]";
    cout << "\n2. Air Hostess [Salary: 80000]";
    cout << "\n3. Flight Engineer [Salary: 150000]";
    cout << "\n4. First Officer [Salary: 180000]";
    cout << "\nEnter choice: ";

    int choice;
    cin >> choice;

    string position;
    double salary;

    switch (choice) {
    case 1:
        position = "Pilot";
        salary = 200000;
        break;
    case 2:
        position = "Air Hostess";
        salary = 80000;
        break;
    case 3:
        position = "Flight Engineer";
        salary = 150000;
        break;
    case 4:
        position = "First Officer";
        salary = 180000;
        break;
    default:
        cout << "\nInvalid choice! Default assigned: Air Hostess";
        position = "Air Hostess";
        salary = 80000;
    }

    //staffList.emplace_back(name, id, age, position, salary);

    // SAVE TO FILE
    ofstream fout("staff.txt", ios::app);

    fout << name << "|"
        << id << "|"
        << age << "|"
        << position << "|"
        << salary << endl;

    fout.close();

    cout << "\nStaff Added Successfully!";
}

void Admin::viewStaff()
{
    ifstream fin("staff.txt");

    if (!fin) {
        cout << "\nNo staff records found!";
        return;
    }

    cout << "\n+======|VIEW STAFF|======+";
    cout << "\n1. All Staff";
    cout << "\n2. Pilot";
    cout << "\n3. Air Hostess";
    cout << "\n4. Flight Engineer";
    cout << "\n5. First Officer";
    cout << "\nEnter choice: ";

    int choice;
    cin >> choice;

    string filter;

    switch (choice) {
    case 2: filter = "Pilot"; break;
    case 3: filter = "Air Hostess"; break;
    case 4: filter = "Flight Engineer"; break;
    case 5: filter = "First Officer"; break;
    default: filter = "ALL";
    }

    cout << "\n=== STAFF RECORDS ===\n";

    string name, id, age, position, salary;

    while (getline(fin, name, '|')) {
        getline(fin, id, '|');
        getline(fin, age, '|');
        getline(fin, position, '|');
        getline(fin, salary);

        if (filter == "ALL" || position == filter) {
            cout << "\n----------------------";
            cout << "\nName     : " << name;
            cout << "\nID       : " << id;
            cout << "\nAge      : " << age;
            cout << "\nPosition : " << position;
            cout << "\nSalary   : " << salary;
            cout << "\n----------------------";
        }
    }

    fin.close();
}

void Admin::updateStaff()
{
    ifstream fin("staff.txt");
    ofstream fout("temp.txt");

    if (!fin || !fout) {
        cout << "\nFile error!";
        return;
    }

    int id;
    cout << "\n+======|UPDATE STAFF|======+" << endl;
    cout << "\nEnter Staff ID to Update: ";
    cin >> id;

    string name, fileId, age, position, salary;
    bool found = false;

    while (getline(fin, name, '|'))
    {
        getline(fin, fileId, '|');
        getline(fin, age, '|');
        getline(fin, position, '|');
        getline(fin, salary);

        if (stoi(fileId) == id)
        {
            found = true;

            cout << "\nStaff Found! Enter New Data\n";

            cout << "Enter New Name: ";
            cin.ignore();
            getline(cin, name);

            cout << "Enter New Age: ";
            getline(cin, age);

            cout << "\nSelect New Position:";
            cout << "\n[1]. Pilot";
            cout << "\n[2]. Air Hostess";
            cout << "\n[3]. Flight Engineer";
            cout << "\n[4]. First Officer";
            cout << "\nChoice: ";

            int choice;
            cin >> choice;

            if (choice == 1) {
                position = "Pilot";
                salary = "200000";
            }
            else if (choice == 2) {
                position = "Air Hostess";
                salary = "80000";
            }
            else if (choice == 3) {
                position = "Flight Engineer";
                salary = "150000";
            }
            else {
                position = "First Officer";
                salary = "180000";
            }
        }

        fout << name << "|" << fileId << "|" << age << "|"
            << position << "|" << salary << endl;
    }

    fin.close();
    fout.close();

    remove("staff.txt");
    rename("temp.txt", "staff.txt");

    if (found)
        cout << "\nStaff Updated Successfully!";
    else
        cout << "\nStaff Not Found!";
}


void Admin::deleteStaff()
{
    ifstream fin("staff.txt");
    ofstream fout("temp.txt");

    if (!fin || !fout) {
        cout << "\nFile error!";
        return;
    }

    int id;
    cout << "\n+======|DELETE STAFF|======+" << endl;
    cout << "\nEnter Staff ID to Delete: ";
    cin >> id;

    string name, fileId, age, position, salary;
    bool found = false;

    while (getline(fin, name, '|'))
    {
        getline(fin, fileId, '|');
        getline(fin, age, '|');
        getline(fin, position, '|');
        getline(fin, salary);

        if (stoi(fileId) == id)
        {
            found = true;
            continue; // skip this record (DELETE)
        }

        fout << name << "|" << fileId << "|" << age << "|"
            << position << "|" << salary << endl;
    }

    fin.close();
    fout.close();

    remove("staff.txt");
    rename("temp.txt", "staff.txt");

    if (found)
        cout << "\nStaff Deleted Successfully!";
    else
        cout << "\nStaff Not Found!";
}


void Admin::addFlight() {
    string flightNum, depCity,depDate, arrCity, depTime, arrTime, tourType;
    int seats;
    double price;


    // Tour type
    int typeChoice;
    cout << "\n+======|ADD FLIGHTS|======+" << endl;
    cout << "\nSelect Flight Type:";
    cout << "\n1. Domestic";
    cout << "\n2. International";
    cout << "\nEnter choice: ";
    cin >> typeChoice;
    tourType = (typeChoice == 2) ? "International" : "Domestic";

    cout << "\nEnter Flight No: ";
    cin >> flightNum;

    string domesticCities[] = {
     "[ISL] Islamabad",
     "[LHR] Lahore",
     "[KHI] Karachi",
     "[PWR] Peshawar"
    };

    string internationalCities[] = {
        "[DUB] Dubai",
        "[IST] Istanbul",
        "[DOH] Doha",
        "[JED] Jeddah",
        "[TOK] Tokyo"
    };

    int depChoice, arrChoice;
   
    // ================= DOMESTIC =================
    if (tourType == "Domestic")
    {
        cout << "\n===| Domestic Cities |===";

        
        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }

      cout << "\nSelect Departure City:";
        cin >> depChoice;

        depCity = domesticCities[depChoice - 1];

        cout << "\nSelect Arrival City:";
        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }

        cout << "\nEnter choice: ";
        cin >> arrChoice;

        arrCity = domesticCities[arrChoice - 1];
    }

    // ================= INTERNATIONAL =================
    else
    {
        cout << "\n===| International Flight |===";

        // Departure from Pakistan
        cout << "\n\nSelect Departure City (Pakistan):";

        for (int i = 0; i < 4; i++) {
            cout << "\n" << i + 1 << ". " << domesticCities[i];
        }

        cout << "\nEnter Choice: ";
        cin >> depChoice;

        depCity = domesticCities[depChoice - 1];

        // Arrival foreign city
        cout << "\nSelect Destination City:";

        for (int i = 0; i < 5; i++) {
            cout << "\n" << i + 1 << ". " << internationalCities[i];
        }

        cout << "\nEnter choice: ";
        cin >> arrChoice;

        arrCity = internationalCities[arrChoice - 1];
    }

    // Validation
    if (depCity == arrCity)
    {
        cout << "\nDeparture and Arrival cities cannot be same!";
        return;
    }

    cout << "\n===| Date Information |===" << endl;
    cout << "Enter Departure Date [DD-MM-YYYY]: ";
    cin.ignore();
    getline(cin, depDate);


    cout << "\n===|Time Information|==="<<endl;
    cout << "Enter Departure Time: ";
    getline(cin, depTime);
    cout << "Enter Arrival Time: ";
    getline(cin, arrTime);

    // Seat class breakdown
    int firstClass, business, economy;
    cout << "\n===|Seat Class Distribution|==="<<endl;
    cout << "\n\nEnter Total Seats: ";
    cin >> seats;
    cout << "\nEnter First Class Seats: ";
    cin >> firstClass;
    cout << "Enter Business Seats   : ";
    cin >> business;
    economy = seats - firstClass - business;
    if (economy < 0) {
        cout << "\nInvalid! First Class + Business exceeds total. Setting Economy to 0.";
        economy = 0;
    }
    cout << "Economy seats (auto)   : " << economy;

    cout << "\nEnter BASE ticket price (Economy/Domestic/Adult): ";
    cin >> price;

    


    flightList.emplace_back(flightNum, depCity, arrCity,depDate, depTime, arrTime, seats, price,tourType);

    ofstream fout("flights.txt", ios::app);

    fout << flightNum << "|"
        << tourType << "|"
        << depCity << "|"
        << arrCity << "|"
        << depDate <<"|"
        << depTime << "|"
        << arrTime << "|"
        << seats << "|"
        <<firstClass<<"|"
        <<business<<"|"
        <<economy<<"|"
        << price << endl;

    fout.close();

    std::cout << "\nFlight Added Successfully!"<<endl;
}




void Admin::viewFlights()
{
    ifstream fin("flights.txt");

    if (!fin)
    {
        cout << "\nNo flights available!";
        return;
    }

    cout << "\n+======|VIEW FLIGHTS|======+\n";
    cout << "\n====|ALL FLIGHTS|====\n";
    string flightNo, depCity, arrCity,depDate;
    string depTime, arrTime, tourType;
    string seats,firstSeat,busSeat,ecoSeat, price;
    string firstClass, business, economy;

    while (getline(fin, flightNo, '|'))
    {
        getline(fin, tourType, '|');
        getline(fin, depCity, '|');
        getline(fin, arrCity, '|');
        getline(fin, depDate, '|');
        getline(fin, depTime, '|');
        getline(fin, arrTime, '|');
        getline(fin, seats, '|');
        getline(fin, firstSeat, '|');
        getline(fin, busSeat, '|');
        getline(fin, ecoSeat, '|');
        getline(fin, price);

        cout << "\n================================";
        cout << "\nFlight No      : " << flightNo;
        cout << "\nTour Type      : " << tourType;
        cout << "\nRoute          : " << depCity << " -> " << arrCity;
        cout << "\nDate           : " << depDate;
        cout << "\nDeparture Time : " << depTime;
        cout << "\nArrival Time   : " << arrTime;
        cout << "\nTotal Seats    : " << seats;
        cout << "\nBase Price     : " << price;
        cout << "\n================================\n";
    }

    fin.close();
}
void Admin::viewFlightStatus() {
    viewFlights();
}

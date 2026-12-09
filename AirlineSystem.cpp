#include "AirlineSystem.h"
#include"Ticket.h"
#include"Utility.h"
#include<string>

AirlineSystem::AirlineSystem():
	admin("System Admin", 101,"admin","admin123")
	{};

void AirlineSystem::displayMainMenu() {
    cout << "\n================================";
    cout << "\n          HAM AIRLINES   ";
    cout << "\n================================";
    cout << "\n[1]. Admin Panel";
    cout << "\n[2]. Passenger Panel";
    cout << "\n[3]. Exit";
    cout << "\nEnter your choice: ";
}

void AirlineSystem::AdminPanel()
{
    Utility::clearScreen();
    string username, pwd;

    cout << "\n+======== ADMIN LOGIN ========+";
    cin.ignore();
    cout << "\n\nEnter Username: ";
    getline(cin, username);
    cout << "Enter Password: ";
    getline(cin, pwd);

if (admin.login(username, pwd)) {
    cout << "\nLogin Successful as Admin!";
    cout << "\nWelcome Back!" << endl;
    Utility::pause();
    int choice;
    do {
        Utility::clearScreen();
        cout << "\n+======= ADMIN PANEL =======+"<<endl;
        cout << "\n[1]. Add Staff";
        cout << "\n[2]. Update Staff";
        cout << "\n[3]. Delete Staff";
        cout << "\n[4]. View Staff";
        cout << "\n[5]. Add Flight";
        cout << "\n[6]. View Flights";
        cout << "\n[7]. Logout";
        cout << "\nEnter choice: ";
        cin >> choice;

        switch (choice) {
        case 1:
            Utility::clearScreen();
            admin.addStaff();
            Utility::pause();
            break;
        case 2:
            Utility::clearScreen();
            admin.updateStaff();
            Utility::pause();
            break;

        case 3:
            Utility::clearScreen();
            admin.deleteStaff();
            Utility::pause();
            break;

        case 4:
            Utility::clearScreen();
            admin.viewStaff();
            Utility::pause();
            break;
        case 5:
            Utility::clearScreen();
            admin.addFlight();
            Utility::pause();
            break;
        case 6:
            Utility::clearScreen();
            admin.viewFlights();
            Utility::pause();
            break;
        case 7:
            cout << "\nLogging Out...";
            Utility::pause();
            break;

        default:
            cout << "\nInvalid choice!"<<endl;
        }
    } while (choice != 7);
}
else {
    cout << "\nInvalid Credentials!"<<endl;
}
}

void AirlineSystem::PassengerPanel() 
{
    Utility::clearScreen();
    cout << "\n+=====|PASSENGER LOGIN/SIGN-UP|=====+"<<endl;
    cout << "\n[1]. Create Account";
    cout << "\n[2]. Login Now";
    cout << "\n[3]. Back";
    cout << "\nEnter choice: ";

    int option;
    cin >> option;

    if (option == 3)
    {
        return;
    }

    if (option == 1) {
        // --- REGISTRATION ---
        string name, email, password, confirmPass;
        int phone, age;

        cin.ignore();
        cout << "\n+=====|PASSENGER REGISTRATION|======+"<<endl;

        cout << "\nEnter Name: ";
        getline(cin, name);

        cout << "Enter Email: ";
        cin >> email;

        cout << "Enter Phone: ";
        cin >> phone;

        cout << "Enter Age: ";
        cin >> age;

        cout << "Enter Password: ";
        cin >> password;

        cout << "Confirm Password: ";
        cin >> confirmPass;

        if (password != confirmPass) {
            cout << "\nPasswords do not match! Try again.";
            Utility::pause();
            return;
        }

        Passenger newUser(name, email, password, phone, age);
        newUser.saveToFile();  // Always saves
        cout << "\nRegistered!\n";

        currentPassenger = Passenger(name, email, password, phone, age);
        cout << "\nRegistration Successful!"<<endl;

        cout << "\nTotal Registered Passengers: "
            << Passenger::getTotalPassengers()<<endl<<endl;

        Utility::pause();

    }
    else if (option == 2) {
        // --- LOGIN ---
        Utility::clearScreen();

        string email, password;

        cout << "\n+=======|PASSENGER LOGIN|=======+";
        cout << "\n\nEnter Email: ";
        cin >> email;

        cout << "Enter Password: ";
        cin >> password;

        Passenger tempUser;

        if (tempUser.loadFromFile(email) &&
            tempUser.checkPassword(password))
        {
            currentPassenger = tempUser;

            cout << "\nLogin Successful! Welcome "
                << currentPassenger.getName()<<"!"<<endl;
            Utility::pause();
        }
        else
        {
            cout << "\nInvalid Email or Password!";
            Utility::pause();
            return;
        }
    }
    else {
        cout << "\nInvalid Option!\nPlease Enter Valid Input!"<<endl;
        return;
    }

    Booking passengerBooking;
    // --- PASSENGER PANEL ---
    int choice;
    do {
        Utility::clearScreen();
        cout << "\n+=======|PASSENGER PANEL|=======+"<<endl;
        cout << "\n[1]. Book Flight";
        cout << "\n[2]. Cancel Flight";
        cout << "\n[3]. View Booked Flights";
        cout << "\n[4]. Generate Ticket";
        cout << "\n[5]. Update Profile";
        cout << "\n[6]. Logout"<<endl;
        cout << "\nEnter Choice: ";
        cin >> choice;

        switch (choice) {
        case 1:
            Utility::clearScreen();
            passengerBooking.bookFlight(currentPassenger, admin.getFlights());
            Utility::pause();
            break;
        case 2:
            Utility::clearScreen();
            passengerBooking.cancelBooking(currentPassenger, admin.getFlights());
            Utility::pause();
            break;
        case 3:
            Utility::clearScreen();
            passengerBooking.viewBookedFlights(currentPassenger, admin.getFlights());
            Utility::pause();
            break;
        case 4:
        {
            Utility::clearScreen();
            Ticket t;
            t.searchTicket();
            Utility::pause();
            break;
        }
        case 5:
            Utility::clearScreen();
            currentPassenger.updateInfo();
            Utility::pause();
            break;
        case 6:
            cout << "\nLogged Out Successfully!"<<endl;
            break;
        default:
            cout << "\nInvalid Choice!\nEnter Valid Choice"<<endl;
            Utility::pause();
        }
    } while (choice != 6);
}

void AirlineSystem::run() {
    int choice;
    do {
        Utility::clearScreen();
        displayMainMenu();
        cin >> choice;
        //cin.ignore();

        switch (choice) {
        case 1: 
            AdminPanel();
            Utility::pause();
            break;
        case 2:
            PassengerPanel();
            Utility::pause();
            break;
        case 3:
            cout << "\nThank you for using Airline Management System!";
            cout << "\nFor Booking Visit AMZ.com.pk";
            break;

        default:
            cout << "\nInvalid Choice!";
            Utility::pause();
        }
    } while (choice != 3);
}
#include "Baggage.h"
#include <iostream>
using namespace std;

Baggage::Baggage() 
{
    type = "7 KG";
    weight = 7;
    cost = 0;
}

void Baggage::selectBaggage() {
    int choice;

    cout << "\nSelect Baggage Option:";
    cout << "\n1. 20 KG  [Free with ticket]";
    cout << "\n2. Above 20 KG [+1500 per extra KG]";
    cout << "\nEnter choice: ";
    cin >> choice;

    if (choice == 2) {
        int extraKG;
        cout << "\nEnter total baggage weight (must be more than 20 KG): ";
        cin >> extraKG;

        while (extraKG <= 20) {
            cout << "Weight must exceed 20 KG. Enter again: ";
            cin >> extraKG;
        }

        type = to_string(extraKG) + " KG";
        weight = extraKG;
        cost = (extraKG - 20) * 1500;   // Only charge for extra KGs beyond 20

        cout << "Extra KG: " << (extraKG - 20) << " KG";
        cout << "\nAdditional Cost: Rs." << cost;
    }
    else {
        type = "20 KG";
        weight = 20;
        cost = 0;
    }
}

string Baggage::getType() const {
    return type;
}

double Baggage::getCost() const {
    return cost;
}
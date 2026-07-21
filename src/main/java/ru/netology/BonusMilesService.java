package ru.netology;

public class BonusMilesService {

    public int calculate(int ticketPrice) {
        int rublesPerMile = 20;
        int bonusMiles = ticketPrice / rublesPerMile;
        return bonusMiles;
    }
}
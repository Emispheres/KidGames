/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.Random;

/**
 *
 * @author Florian Manse
 */
public class RandomInt {
    int randomInt;

    public RandomInt(int min, int max) {
        do{
            Random random = new Random();
            randomInt = random.nextInt(max - min+1) + min;
        }while(min>randomInt || randomInt>max);
    }

    @Override
    public String toString() {
        return String.valueOf(randomInt);
    }

    public int getRandomInt() {
        return randomInt;
    }
}

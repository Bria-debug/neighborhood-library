package com.pluralsight;

import java.util.Scanner;

public class InventoryManagementSystem {
    public static void showavailableBooks(Book[] inventory) {

    }
    public static void main(String[] args) {

        Book[] inventory = {
                // Lucid Dreaming & Dream Work
                new Book(1, "978-1567184990", "Exploring the World of Lucid Dreaming", "", false),
                new Book(2, "978-0345410306", "Creative Dreaming", "", false),
                new Book(3, "978-1878424341", "The Art of Dreaming", "", false),
                new Book(4, "978-1611804690", "Dream Yoga", "", false),

                // Consciousness & Awareness
                new Book(5, "978-0060959043", "Cosmic Consciousness", "", false),
                new Book(6, "978-0892540020", "The Power of Now", "", false),
                new Book(7, "978-0140193732", "The Doors of Perception", "", false),
                new Book(8, "978-0874779646", "The Cosmic Serpent", "", false),

                // Out of Body Experiences
                new Book(9, "978-1591810193", "Journeys Out of the Body", "", false),
                new Book(10, "978-0892541461", "Far Journeys", "", false),
                new Book(11, "978-1571746481", "Adventures Beyond the Body", "", false),
                new Book(12, "978-1571744661", "Astral Dynamics", "", false),

                // Past Lives & Reincarnation
                new Book(13, "978-0671741662", "Many Lives Many Masters", "", false),
                new Book(14, "978-0671865788", "Life After Life", "", false),
                new Book(15, "978-0553561890", "Journey of Souls", "", false),
                new Book(16, "978-1567184990", "Destiny of Souls", "", false),

                // Akashic Records & Universal Knowledge
                new Book(17, "978-1622032815", "How to Read the Akashic Records", "", false),
                new Book(18, "978-1591797982", "The Infinite Wisdom of the Akashic Records", "", false),
                new Book(19, "978-1591799092", "Akashic Records: Case Studies of Past Lives", "", false),
                new Book(20, "978-1591796664", "Opening the Akashic Records", "", false),

        };
        Scanner scannington = new Scanner(System.in);

        while (true) {

            System.out.println("Welcome to Heaven's Esoteric Corner");
            System.out.println("Please choose an option");
            System.out.println("    222. Show available books");
            System.out.println("    555. Show checked out books");
            System.out.println("    777. Exit Program\n");
            int userChoice = scannington.nextInt();
            scannington.nextLine();

            switch (userChoice) {
                case 222:
                    break;
                case 555:
                    break;
                case 777:
                    scannington.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("error, try again");
            }


        }

    }}
public static void main(String[] args) {
    // Step 2: Create john
    User john = new User("John", 1954, 2, 18);
    john.displayInfo();

    System.out.println("--------------------");

    // Step 4 & 6: Create nicolas
    Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
    nicolas.displayInfo(); // Test overridden method

    System.out.println();
    nicolas.displayInfo(true);

    System.out.println();
    nicolas.displayInfo(false);
}
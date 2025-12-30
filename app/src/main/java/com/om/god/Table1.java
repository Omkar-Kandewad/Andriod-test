package com.om.god;

public class Table1 {
    public static String question[] = {
            "1.What is the result of the following SQL query?\n" +
                    "SELECT 15 + 25;",
            "2.What does the UPDATE statement do in SQL?",
            "3.What is the purpose of the DELETE statement in SQL?",
            "4.What is the result of the following SQL query?\n" +
                    "SELECT COUNT(*) FROM Users;",
            "5.What is wrong with this SQL command:\n" +
                    "DELETE FROM Products WHERE;",
    };
    public static String choices[][] = {
            {"40", "15", "'30+15'", "25"},
            {"Deletes records", "Modifies existing records", "Inserts new records", "Creates a table"},
            {"To drop a table", "To remove specific rows from a table", "To modify rows", "To create a new table"},
            {"The number of rows in Users", "The list of users", "The first user in the table", "Total data size of Users"},
            {"Incomplete WHERE clause", "Syntax is correct", "Extra space in statement", "Unnecessary semicolon"},
    };
    public static String correctAnswers[] = {
            "40",
            "Modifies existing records",
            "To remove specific rows from a table",
            "The number of rows in Users",
            "Incomplete WHERE clause",
    };
}

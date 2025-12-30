package com.om.god;

public class query1 {
    public static String question[] = {
            "1.Which of the following is not a DDL command?",
            "2.Which of the following is the correct order of a SQL statement?",
            "3.Which of the following command is not Data definition language?",
            "4.An SQL INSERT statement adds ............... records to any single table in a relational database.",
            "5.With SQL Insert, It is not possible to add data in specific columns.",
    };
    public static String choices[][] = {
            {"TRUNCATE","ALTER","CREATE","UPDATE"},
            {"SELECT, GROUP BY, WHERE, HAVING","SELECT, WHERE, GROUP BY, HAVING","SELECT, HAVING, WHERE, GROUP BY","SELECT, WHERE, HAVING, GROUP BY"},
            {"CREATE", "INSERT", "ALTER", "DROP"},
            {" One", " One or More", "only two", "None of Above"},
            {"True", "False", "None", "Maybe"},
    };
    public static String correctAnswers[] = {
            "UPDATE",
            "SELECT, WHERE, GROUP BY, HAVING",
            "INSERT",
            "One or More",
            "False",
    };
}

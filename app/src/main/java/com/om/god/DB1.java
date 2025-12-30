package com.om.god;

public class DB1 {
    public static String question[] = {
            "1.How to select particular Database",
            "2.Which command is used to access a MySQL database via command line?",
            "3.MySQL belongs to which category of database management systems?",
            "4.What type of SQL statement is used to add new data into a database?",
            "5.To see all the databases which command is used?",
};
public static String choices[][] = {
        {"use Table_name", "select * from tab", "use database_name", "name"},
        {"connect to mysql", "mysql -u user -p", "ssh database", "open mysql"},
        {"Hierarchical DBMS", "Network DBMS", "Relational DBMS", "Object-oriented DBMS"},
        {"CREATE", "INSERT", "SELECT", "UPDATE"},
        {"Show database;", "Show databases;", "Show database();", "Show_all database;"},
        };
public static String correctAnswers[] = {
        "use database_name",
        "mysql -u user -p",
        "Relational DBMS",
        "INSERT",
        "Show databases;",
        };
}

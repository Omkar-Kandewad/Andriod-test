package com.om.god;

public class triger1 {
        public static String question[] = {
                "1.Triggers are not supported for",
                "2.What are the after triggers?",
                "3.The variables in the triggers are declared using",
                "4. Which of the following is NOT an Oracle-supported trigger?",
                "5.What are the different in triggers?",
        };
        public static String choices[][] = {
                {"Delete", "Update", "Views", "Insert"},
                {"Triggers generated after a particular operation", "These triggers run after an insert, update or delete on a table", "These triggers run after an insert, views, update or delete on a table", "All of the mentioned"},
                {"–", "@", "/", "/@"},
                {"BEFORE", "DURING", "AFTER", "INSTEAD OF"},
                {"Define, Create", "Drop, Comment", "Insert, Update, Delete", "All of the mentionedv"},
        };
        public static String correctAnswers[] = {
                "Views",
                "These triggers run after an insert, update or delete on a table",
                "@",
                "DURING",
                "Insert, Update, Delete",
        };
}


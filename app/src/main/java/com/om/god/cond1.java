package com.om.god;

public class cond1 {
    public static String question[] = {
            "1.Select odd one out?",
            "2.Which of the following statements is/are correct?",
            "3.Which of the following operators is/are used in “Condition Evaluation”?",
            "4.In a LIKE clause, you can could ask for any value ending in \"qpt\" by writing ",
            "5.What is the purpose of the index in Mysql server?",
    };
    public static String choices[][] = {
            {"Equality Conditions","Inequality Conditions","Range condition","Between"},
            {"True AND true =true","True AND false= false","False AND false= false","All of the mentioned"},
            {"AND","OR","NOT","All of the mentioned"},
            {"LIKE %qpt","LIKE *ton","LIKE ton$","LIKE ^.*ton$"},
            {"To enhance the query performance", "To provide an index to a record", "To perform fast searches", "All of the mentioned"},
    };
    public static String correctAnswers[] = {
            "Between",
            "All of the mentioned",
            "All of the mentioned",
            "LIKE %qpt",
            "All of the mentioned",
    };
}

/*
========================================================
            JAVA DATA TYPES - BASIC TO ADVANCED
========================================================

This program demonstrates:
1. Primitive Data Types
2. Non-Primitive Data Types
3. Type Casting
4. Wrapper Classes
5. Arrays
6. Strings
7. Objects

========================================================
*/

public class  JavaDataTypes{

    public static void main(String[] args) {

        /*
        ========================================================
                    PRIMITIVE DATA TYPES
        ========================================================

        Java Primitive Data Types:

        1. byte
        2. short
        3. int
        4. long
        5. float
        6. double
        7. char
        8. boolean

        ========================================================
        */


        /*
        ========================================================
                            BYTE
        ========================================================

        byte:
        - Size: 1 byte
        - Range: -128 to 127

        ========================================================
        */

        byte age = 25;

        System.out.println("Byte Value: " + age);


        /*
        ========================================================
                            SHORT
        ========================================================

        short:
        - Size: 2 bytes

        ========================================================
        */

        short salary = 30000;

        System.out.println("Short Value: " + salary);


        /*
        ========================================================
                            INT
        ========================================================

        int:
        - Size: 4 bytes
        - Most commonly used integer datatype

        ========================================================
        */

        int marks = 95;

        System.out.println("Int Value: " + marks);


        /*
        ========================================================
                            LONG
        ========================================================

        long:
        - Size: 8 bytes
        - Used for very large values

        ========================================================
        */

        long mobile = 9876543210L;

        System.out.println("Long Value: " + mobile);


        /*
        ========================================================
                            FLOAT
        ========================================================

        float:
        - Decimal number
        - Size: 4 bytes

        ========================================================
        */

        float percentage = 89.5f;

        System.out.println("Float Value: " + percentage);


        /*
        ========================================================
                            DOUBLE
        ========================================================

        double:
        - High precision decimal datatype
        - Size: 8 bytes

        ========================================================
        */

        double pi = 3.1415926535;

        System.out.println("Double Value: " + pi);


        /*
        ========================================================
                            CHAR
        ========================================================

        char:
        - Stores single character
        - Uses single quotes

        ========================================================
        */

        char grade = 'A';

        System.out.println("Char Value: " + grade);


        /*
        ========================================================
                            BOOLEAN
        ========================================================

        boolean:
        - Stores true or false

        ========================================================
        */

        boolean isJavaEasy = true;

        System.out.println("Boolean Value: " + isJavaEasy);


        /*
        ========================================================
                    NON-PRIMITIVE DATA TYPES
        ========================================================

        Examples:
        - String
        - Arrays
        - Classes
        - Objects

        ========================================================
        */


        /*
        ========================================================
                            STRING
        ========================================================

        String stores text data.

        ========================================================
        */

        String name = "Mohammed Zahid";

        System.out.println("String Value: " + name);


        /*
        ========================================================
                            ARRAY
        ========================================================

        Array stores multiple values.

        ========================================================
        */

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array Values:");

        for (int num : numbers) {
            System.out.println(num);
        }


        /*
        ========================================================
                        TYPE CASTING
        ========================================================

        Type Casting:
        1. Widening Casting
        2. Narrowing Casting

        ========================================================
        */


        /*
        ========================================================
                    WIDENING CASTING
        ========================================================

        Small datatype converted to larger datatype.

        ========================================================
        */

        int num1 = 100;

        double num2 = num1;

        System.out.println("Widening Casting: " + num2);


        /*
        ========================================================
                    NARROWING CASTING
        ========================================================

        Large datatype converted to smaller datatype.

        ========================================================
        */

        double num3 = 99.99;

        int num4 = (int) num3;

        System.out.println("Narrowing Casting: " + num4);


        /*
        ========================================================
                        WRAPPER CLASSES
        ========================================================

        Primitive datatypes converted into objects.

        Examples:
        - Integer
        - Double
        - Character

        ========================================================
        */

        Integer value = 500;

        Double price = 999.99;

        Character letter = 'Z';

        System.out.println("Wrapper Integer: " + value);
        System.out.println("Wrapper Double: " + price);
        System.out.println("Wrapper Character: " + letter);


        /*
        ========================================================
                            OBJECT
        ========================================================

        Object creation using class.

        ========================================================
        */

        Student s1 = new Student();

        s1.id = 101;
        s1.name = "Zahid";

        System.out.println("Student ID: " + s1.id);
        System.out.println("Student Name: " + s1.name);


        /*
        ========================================================
                        PROGRAM END
        ========================================================

        Java Data Types are divided into:

        1. Primitive Data Types
        2. Non-Primitive Data Types

        They are used to store different kinds of data.

        ========================================================
        */
    }
}


/*
========================================================
                    STUDENT CLASS
========================================================
*/

class Student {

    int id;
    String name;
}
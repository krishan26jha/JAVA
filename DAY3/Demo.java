public class Demo {
    public static void main(String[] args) {
        //Integers --> byte, short, int, long
        // Binary(2), Octal(8), Hexadecimal (16) number system
        //byte b = 5;  // decimal
        //byte b = 0b101; // Binary
        //byte b = 07; // 0 - 7 --> octal
        byte b = 0XA; // hexadecimal (0 - 15) --> 0-9, A,B,C,D,E,F
        short s = 10;
        int i = 4000;
        long l = 3412__56_789;

        // Real numbers
        float f = 10.5_4f;  // single precision
        //double d = 23.0987;  // double precision --> standard way
        double d  = 6.02____2e23; // 6.022 * 10^23

        //charcters
        char c = 'a'; // 'a' --> integer --> binary --> store

        // boolean
        boolean bool = false;

        System.out.println("Integer values --> " + b +  " , " + s + " , " + i + " , " + l);
        System.out.println("Floating values --> " + f +  " , " + d);
        System.out.println("Character values --> " + c);
        System.out.println("Boolean values --> " + bool);

         
    } 
}

// Summary:
// byte (1 byte), short (2 bytes), int (4 bytes), and long (8 bytes) are used to store integer values.
// Numbers can be written in decimal (5), binary (0b101), octal (07), and hexadecimal (0xA) formats.
// Underscores (_) can be used in numbers for readability and are ignored by the compiler.
// float stores decimal numbers using 4 bytes and provides about 6–7 digits of precision.
// double stores decimal numbers using 8 bytes and provides about 15–16 digits of precision.
// double is more accurate than float and is the default decimal type in Java.
// A float literal must end with f (e.g., 10.5f).
// Scientific notation can be written using e (e.g., 6.022e23 means 6.022 × 10²³).
// char stores a single character and internally uses Unicode values.
// boolean stores only two values: true or false.
// The + operator is used to concatenate strings with variables.
// Java execution starts from the main() method.
// double is called double precision because it uses twice the memory and offers roughly twice the precision of float.
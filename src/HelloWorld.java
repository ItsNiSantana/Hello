public class HelloWorld {
    public static void main(String[] args){
        System.out.println("Hello, World! my name is " + args[0] + "!");
        //println pula 1 linha, já print continua na mesma linha
        // os tipos de variáveis são: int, double, boolean, char e strings
        //expressoẽs de condição: if, else e else if
        //expressões de comparação: <, >, <=, >=, == e !=
        //operadores lógicos: &&, ||, !
        //loops: while, do{}while; e for.

        /*public static void exampleMethod() {
            System.out.println("Hello Method!");
        }

        The method above is a public, static, method called exampleMethod() that takes in no parameters and returns no values.

        A public method can be accessed by any part of a program, including other classes.
        A static method can be called throughout a program without creating an object of the class.
        A void method does not return a value.
        The above declaration contains empty parentheses; therefore, this method takes no parameters.
        All code placed within the brackets ({ and }) is considered the method body.

        To call a method exampleMethod();

        To return a value from a function, we first must change our method declaration to include the data type of the return value. 
        The return type is placed before the method name. To return a value, use the return keyword followed by the return value inside the method body
         */

        //strings methods: .leigth()(returns the length or total number of characters), .concat()(concatenates one String to the end of another String.),
        //.equals()(we can’t use the primitive equality operator == to check for equality. Instead, we use the String‘s .equals() method), .indexOf()(If 
        // we want to know the index of the first occurrence of a character in a string, we can use the .indexOf() method on a string.), .charAt()(The .charAt() method returns the character located at the String‘s specified index),
        //.substring()(There may be times when we only want a part of a string. In such cases, we may want to extract a substring from a string.), .toUpperCase() and .toLowerCase()
        //(There will be times when we have a word in a case other than what we need it in: .toUpperCase(): returns the string value converted to uppercase and .toLowerCase(): returns the string value converted to lowercasea)
        
        // to declare an array: int[] lottoNumbers; String[] clothingItems;
        //to declare an populated array, the values must be contained within curly brackets and separeted by commas: int[] lottoNumbers = {12, 29, 4, 38, 3}; String[] clothingItems = {"Huipil", "Beanie", "Kimono", "Sari"};
        //to access an individual element: String[] clothingItems = {"Huipil", "Beanie", "Kimono", "Sari"}; System.out.println(clothingItems[2]); and it prints Kimono.
        //To change a value, select the element via its index and use the assignment operator to set a new value: clothingItems[1] = "Sweater"; System.out.println(clothingItems[1]);
        //Arrays can be declared as empty and populated at a later time: dataType[] emptyArrayName = new dataType[number of elements in array];
        /*To traverse an array, use a for loop to iterate from 0 to one less than the length of the array. Inside the loop, use the loop control variable to access the element at the current index:
        int[] lottoNumbers = {12, 29, 4, 38, 3};
        for (int i = 0; i < lottoNumbers.length; i++) {
        // Output the current index value:
            System.out.println(lottoNumbers[i]);
        }
        Prints:
        12
        29
        4
        38
        3
         */
        /*for-each 
        int[] lottoNumbers = {12, 29, 4, 38, 3};
        for (int num: lottoNumbers) {
            System.out.println(num);
        }
        */

        /*2D Arrays
        To declare: int[][] nums;
        To declare and populate: int[][] nums = {{10, 9, 8}, {7, 6, 5}, {4, 3, 2}}; 
        Accessing an Element: System.out.println(nums[0][1]);
        Updating: letters[1][1] = 'b';
        Creating an empty 2D Array: int[][] intArray = new int[2][3];
        Row-Major Order:
        char[][] letters = {{'A', 'a'}, {'B', 'b'}, {'C', 'c'}};
        for (int i = 0; i < letters.length; i++){  
            for (int j = 0; j < letters[0].length; j++){
                System.out.print(letters[i][j]);
            }
        }

        Column-major order:
        char[][] letters = {{'A', 'a'}, {'B', 'b'}, {'C', 'c'}};

        for (int i = 0; i < letters[0].length; i++){
            for (int j = 0; j < letters.length; j++){
                System.out.print(letters[j][i]);
            }
        }
        */
    }
}

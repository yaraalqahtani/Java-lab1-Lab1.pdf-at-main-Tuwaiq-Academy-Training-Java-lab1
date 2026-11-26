//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//    two numbers , takes two numbers as input
//    Test Data:
//    Input first number: 125
//    Input second number: 24
//    Expected Output :
//    125 + 24 = 149
//    125 - 24 = 101
//    125 x 24 = 3000
//    125 / 24 = 5
//    125 mod 24 = 5
    Scanner input=new Scanner(System.in);
System.out.println("Input first number:");
int num1=input.nextInt();
    System.out.println("Input second number:");
    int num2=input.nextInt();
    System.out.println(num1+"+ "+num2+" = "+(num1+num2));
    System.out.println(num1+"- "+num2+" = "+(num1-num2));
    System.out.println(num1+"x "+num2+" = "+(num1*num2));
    System.out.println(num1+"/ "+num2+" = "+(num1/num2));
    System.out.println(num1+"mod "+num2+" = "+(num1%num2));
//    2. Write a Java program that takes a number as input and prints its multiplication table up to
//    10.
//    Test Data:
//    Input a number: 8
//    Output :
//    8 x 1 = 8
//    8 x 2 = 16
//    8 x 3 = 24
//...
//    8 x 10 = 80
    System.out.println("Input a number:");

    int n=input.nextInt();
for (int i=1;i<=10;i++){

    System.out.println(i+" x "+n+" = "+(i*n));
}

//    3. Write a Java program to print the area and perimeter of a circle.
//    1
//    2
//
//    Test Data:
//    Radius = 7.5
//    Expected Output
//    Perimeter is = 47.12388980384689
//    Area is = 176.71458676442586
    System.out.println("Input a Radius:");
double Radius=input.nextDouble();

double Area= Math.PI * Radius * Radius;
double Perimeter = 2*Math.PI*Radius;
    System.out.println("Perimeter is "+Perimeter);
    System.out.println("Area is "+Area);

//    4. Java program to find out the average of a set of integers
    System.out.println("Enter the count of numbers: ");
    int count=input.nextInt();
    int sum=0;

   for (int in=0;in<count;in++){
       System.out.println("Enter an integer:  ");
       int set=input.nextInt();
       sum=sum+set;
   }
    double average = sum / count;
    System.out.println("The average is:   "+average);


//    5. Write a Java program that accepts three integers as input, adds the first two integers
//    together, and then determines whether the sum is equal to the third integer.
//
//            Sample Output:
//    Input the first number : 5
//    Input the second number: 10
//    Input the third number : 15
//    The result is: true  --------
//    Input the first number : 10
//    Input the second number: 20
//    Input the third number : 25
//    The result is: false
    System.out.println("Enter an number 1:  ");
    int number1=input.nextInt();
    System.out.println("Enter an number 2:  ");
    int number2=input.nextInt();
    System.out.println("Enter an number 3:  ");
    int number3=input.nextInt();
    int sum1=number1+number2;
    if (sum1==number3){
        System.out.println("The result is:"+true);
    }
else {
        boolean b = false;
        System.out.println("The result is:"+ b);

    }
//    6. Write a Java program to reverse a word.
//    Sample Output:
//    Input a word: dsaf
//    Reverse word: fasd

    input.nextLine();
    System.out.print("Input a word:");
   String word1= input.nextLine();
    System.out.println("  the word:"+word1);
for(int q= word1.length()-1;q>=0;q--){
    System.out.print( word1.charAt(q));
}
    System.out.print( "");

//    7 -  Java program to check whether the given number is even or odd
//    Enter a number:
//    33
//    The number is Odd
//    Enter a number:
//    24
//    The number is Even
    System.out.println("Enter a number:");
    int numm1= input.nextInt();
    if (numm1%2==0){
        System.out.println(" The number is Even");
    }
    else {
        System.out.println(" The number is odd");



//    (celsius * 1.8) + 32
//    8 - Java program to convert the temperature in Centigrade to Fahrenheit
//    3
//    Enter temperature in Centigrade:
//    43
//    Temperature in Fahrenheit is: 109.4
    System.out.println("Enter temperature in Centigrade:");
double Centigrade= input.nextDouble();
    double Fahrenheit=(Centigrade * 1.8) + 32;
    System.out.println(" temperature in Fahrenheit:"+Fahrenheit);
}
//9.Write a Java program that takes a string and a number from the user,then prints the
//character in the given index.
//Test Data:
//Input a string: Java Bootcamp
//Input a number: 1
//Expected Output:
//a
    System.out.println("Input a string: ");
String character=input.nextLine();

    System.out.println("Input a number: ");
    int characternum=input.nextInt();
    if (characternum>=0&&characternum<=character.length()-1){
        System.out.println(""+character.charAt(characternum));
    }
else {
        System.out.println(" wrong value" );
    }
//    10. Write a Java program to print the area and perimeter of a rectangle.
//            Test Data:
//    Width = 5.5 Height = 8.5
//    Expected Output
//    Area is 5.6 * 8.5 = 47.60
//    Perimeter is 2 * (5.6 + 8.5) = 28.20
    System.out.println(" enter Width" );
double Width=input.nextDouble();
    System.out.println(" enter Height" );
double Height=input.nextDouble();
    System.out.println(" Area is "+ Width+"* "+Height+"= "+(Width*Height));
    System.out.println(" Perimeter is 2 * ("+Width+"+ "+Height+") = "+(2*(Width+Height)));

//    11. Write a Java program to compare two numbers.
//    Input Data:
//    Input first integer: 25
//    Input second integer: 39
//    Expected Output
//    25 != 39
//    25 < 39
//    25 <= 39

    System.out.println(" enter first int num" );
    int fnum=input.nextInt();
    System.out.println(" enter second int num" );
    int snum=input.nextInt();
    if (fnum==snum){
        System.out.println(fnum+" ==" +snum);}
    if (fnum!=snum){
        System.out.println(fnum+" !=" +snum);}

 if (fnum<snum){
        System.out.println(fnum+" <" +snum);}

     if (fnum<=snum){
        System.out.println(fnum+" <=" +snum);
    }
     if (fnum>snum){
        System.out.println(fnum+" >" +snum);
    }
     if (fnum>=snum){
        System.out.println(fnum+" >=" +snum);
    }


//    12. Write a Java program to convert seconds to hours, minutes and seconds.
//    Sample Output:
//    Input seconds: 86399
//    23:59:59
//

    System.out.println(" enter  seconds" );
    int second=input.nextInt();
    int hours=second/3600;
    int r=second%3600;
    int minutes=r/60;
    int Seconds =r%60;
    System.out.println(hours+":" +minutes+":"+Seconds);

//    13. Write a Java program that accepts four integers from the user and prints equal if all
//    four are equal, and not equal otherwise.
//            Sample Output:
//    Input first number: 25
//    Input second number: 37
//    Input third number: 45
//    Input fourth number: 23
//    Numbers are not equal!
    System.out.println(" enter first number");
    int firstnumber=input.nextInt();
    System.out.println(" enter second number");
    int secondnumber=input.nextInt();
    System.out.println(" enter third number");
    int thirdnumber=input.nextInt();
    System.out.println(" enter fourth number");
    int fourthnumber=input.nextInt();

    if(firstnumber==secondnumber&&secondnumber==thirdnumber&&thirdnumber==fourthnumber){
        System.out.println("number are equals");
    }
    else {
        System.out.println("number are not equals");
    }

//    14. Write a Java program that reads an integer and check whether it is negative, zero, or
//    positive.
//            Test Data Input a number: 7 Expected Output :
//    Number is positive
    System.out.println(" input a number");
    int checknum=input.nextInt();
    if (checknum>0){
        System.out.println(" Number is positive");
    }
    if(checknum<0){
        System.out.println(" Number is negative");
    }
    if(checknum==0){
        System.out.println(" Number is zero");
    }

//    15.Write a program to enter the numbers till the user wants and at the end it
//    should display the count of positive, negative and zeros entered  (End loop use -1 ,
//            Don’t count -1).

int count1=0;
int count2=0;
int count3=0;
  
    System.out.println(" input a number");
    int numb = input.nextInt();
while (numb!=-1) {

    if (numb>0){
       count1++;
   }
    else if (numb<0){
        count2++;
    }
  else {
        count3++;
    }
    System.out.println(" input a number");
     numb = input.nextInt();
}

System.out.println("count of positive"+count1);
    System.out.println("count of negative"+count2);
    System.out.println("count of zero"+count3);


//    16 - Write a program that prompts the user to input an integer and then outputs the
//    number with the digits reversed.
//            For example, if the input is 12345, the output should be 54321.
    System.out.println("input an integer");
int inputnumer= input.nextInt();
String d=String.valueOf(inputnumer);

    for(int j=d.length()-1;j>=0;j--){

        System.out.print(d.charAt(j));
}
//    17 - Write a program to enter the numbers till the user wants and at the end the
//    program should display the largest and smallest numbers entered.
//            enter the number : 4
//    enter the number : 5
//    enter the number : -1
//    enter the number : 9
//    the large number : 9
//    the small number : -1
    System.out.println("enter the numbers or -1 to stop");
    int numbber=input.nextInt();
    int largest=numbber;
    int smalest=numbber;
    if ( numbber== 0) {
        System.out.println("No numbers  entered.");
    }
    while (numbber!=0){

if (numbber>largest){
    largest=numbber;

}
        if (numbber<smalest){
            System.out.println("smallest "+numbber);
        }
    }
    System.out.println("large "+largest);
    System.out.println("smallest "+smalest);



//    18 - Determine and print the number of times the character ‘a’ appears in the input
//    entered by the user.
//    Enter String:
//    Java bootcamp
//    Output: Number of a's: 3
    System.out.println(" enter string ");
String ll= input.nextLine();
int count4=0;
    for (int i = 0; i < ll.length(); i++) {
        if (ll.charAt(i) == 'a') {
            count4++;}}
    System.out.println("  Number of"+"a"+count4);





}
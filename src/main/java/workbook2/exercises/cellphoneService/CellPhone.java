package workbook2.exercises.cellphoneService;

public class CellPhone {
}

            //Second part of prompt:
//EXERCISE 2
//Open your cellphone-service application.  Modify the CellPhone class as
//follows.
//Step 1
//Add a dial(String phoneNumber) method to the CellPhone class that will
//        accept a phone number parameter and displays the message "owner's phone is calling
//phone-parameter"
//Example
//cellPhone1.dial("855-555-2222");
////This would display: Dana Wyatt's phone is calling 855-555-2222
//Back in the Main() method, create a second instance of the CellPhone class.
//In your CellPhoneApplication class, add a static method called display() that
//accepts a CellPhone object as a parameter.  (see below)
//public static void display(CellPhone phone) {
//}
//Use this method to print and format some of the property values from the CellPhone
//parameter phone.  Then call that method twice from within your Main method --
//passing your two CellPhone objects.
//display(cellPhone1);
//display(cellPhone2);
//Exercises – Cell Phone Service
//Finally, write code to have your first cell phone dial your second one using the code:
//        cellPhone1.dial(cellPhone2.getPhoneNumber());
//Then your second cell phone dial your first one using the code:
//        cellPhone2.dial(cellPhone1.getPhoneNumber());

        //last part of prompt:
//EXERCISE 3
//Modify the CellPhone class from the previous exercise.
//Step 1
//Add an overloaded constructor to the class.  This one should take 5 input parameters, 1
//        for each property.
//Back in the Main() method, create a new CellPhone object. Instantiate the new cell
//phone by calling the overloaded constructor that has 5 parameters.
//Call the display() method passing the new cell phone to verify that all your data
//members display correctly.
//        Also try dialing the new phone from one of the other phones.
//        (Optional)
//In your CellPhone class, add an overloaded version of the dial method. The second
//method should accept a CellPhone object as an input parameter. This overloaded
//method should get the phone number of the input parameter.
//Your class should have 2 methods that look similar to this.
//public void dial(String phoneNumber){ ... }
//public void dial(CellPhone phone) { ... }
package workbook4.exercises.hotelOperations;

public class Hotel {
}
//check if there are rooms
//available for the current day only. The hotel has 2 types of rooms a King Suite and a
//Basic Double room. Your Hotel class should track the name, numberOfSuites,
//numberOfRooms, bookedSuites and bookedBasicRooms.  There should be
//no public setters for these variables.
//There should be 2 constructors. One sets only the number of suites and rooms. In this
//constructor the number of bookedSuites and bookedBasicRooms should default
//to 0. The other constructor should specify the number of bookedSuites and
//bookedBasicRooms.
//Hotel(String name, int numberOfSuites, int numberOfRooms)
//Hotel(String name, int numberOfSuites
//, int numberOfRooms, int bookedSuites
//, int bookedBasicRooms)
//Methods
//A user should be able to book one or more rooms (if they are available). The user will
//specify how many rooms they would like, and if it is a suite or a basic room.
//public boolean bookRoom(int roomCount, boolean suite)
//The bookRoom method should determine if there are enough rooms available and
//update the booked inventory if they are. The method should return true/false
//based on whether the rooms were able to be booked.
//The class should also include getAvailableSuites() and
//getAvailableRooms(). These are derived getters that SHOULD NOT have a
//private backing variable. Instead, these getters should calculate the response based on
//other member variables.
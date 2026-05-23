package klu.SpringBoot_MVC_Annotations;

public class Customer {
	
        String name;
        String location;
        //constructor class is needed so that to get the values from the controller class
        
        
        
		public String getName() {
			return name;
		}
		public Customer(String name, String location) {
			super();
			this.name = name;
			this.location = location;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		@Override
		public String toString() {
			return "Customer [name=" + name + ", location=" + location + "]";
		}
        
		
		
        
}

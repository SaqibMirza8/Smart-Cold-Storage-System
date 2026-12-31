package models;

public class Admin extends Person{
    private final String password;

    private Admin(String id,String name,String password){
         super(id,name);
         this.password=password;

    }
    public boolean checkPassword(String input){
        return password.equals(input);
    }

@Override
public String getRoleDetails(){
    return "Admin:"+ getName();
    }
}

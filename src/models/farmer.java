package models;

public class farmer extends Person{
      private String phone;
      public farmer(String id,String name,String phone){
          super(id,name);
          this.phone=phone;

      }
      public String getphone(){
          return phone;
      }
    public void setPhone(String phone){
          this.phone=phone;
      }
          @Override
        public String getRoleDetails(){
              return "farmer:"+ getName()+", phone:"+ phone;

        }
    }


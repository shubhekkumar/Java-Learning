public class user {
    private String username;
    private String password;
    private int age;

    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        }else {
            System.out.println("Age must be 18 or above");
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password.length() >= 8) {
            this.password = password;
        } else {
            System.out.println("Password must contain at least 8 characters");
        }
    }

    public static void main(String[] args) {
        user a = new user();
        a.setUsername("Shubhek Sam");
        a.setAge(11);
        a.setPassword("1234fsdv");
        System.out.printf(a.getUsername()+" "+a.getPassword()+" "+a.getAge()
        );
    }
}

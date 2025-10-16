public class Student {
    private int id;
    private String name;
    private int age;
    private String marjor;

    
    public Student(){

    }


    public Student(int id, String name, int age, String marjor) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marjor = marjor;
    }

    /**
     * @return int return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) { 
        this.id = id;
    }

    /**
     * @return String return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return int return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * @param age the age to set
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * @return String return the marjor
     */
    public String getMarjor() {
        return marjor;
    }

    /**
     * @param marjor the marjor to set
     */
    public void setMarjor(String marjor) {
        this.marjor = marjor;
    }


    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", age=" + age + ", marjor=" + marjor + "]";
    }
    




}

class Student
{
    string name;
    int age;

    void display()
    {
        System.out.println("Name :" + name);
        System.out.println("age :" + age);
    }

    public static void main(String[] args) {
      Student s1 = new Student();
      s1.name = "Teju";
      s1.age = "23";
    }
}
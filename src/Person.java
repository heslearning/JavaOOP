public class Person{
        public String name;
        public Integer age;

        public Person(String name, Integer age) {
            this.name = name;
            this.age = age;
        }

        public void sayHi(){
            System.out.println("Hey my name is " + name);
        }

        public void introduce(){
            System.out.printf("I'm %s, and I am %d years old.", name, age);
        }


}








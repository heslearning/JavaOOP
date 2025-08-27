public class Footballer extends Person{
    private String club;
    private Integer apps;
    private Integer goals;
    private Integer assists;
    private Integer number;


    public Footballer(String name, Integer age, String club, Integer apps, Integer goals, Integer assists, Integer number) {
        super(name, age);
        this.club = club;
        this.apps = apps;
        this.goals = goals;
        this.assists = assists;
        this.number = number;
    }


    public void Stats() {
        System.out.printf("%d games: %d goals, %d assists",apps, goals, assists);
    }

    public Integer getApps() {return apps;}
    public Integer getGoals() {return goals;}
    public Integer getAssists() {return assists;}

    public void setApps(Integer Apps){
        this.apps = Apps;
    }
    public void setGoals(Integer goals){
        this.goals = goals;
    }

    @Override
    public void introduce() {
        System.out.printf("I'm %s, and I'm %d. Career stats: %d games: %d goals and %d assists.", name, age, apps, goals, assists);
    }
}

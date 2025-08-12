public enum WeekDay {
    MONDAY(1, "Lunes"), 
    TUESDAY(2, "Martes"), 
    WEDNESDAY(3, "Miercoles"), 
    THURSDAY(4, "Jueves"), 
    FRIDAY(5, "Viernes"), 
    SATURDAY(6, "Sábado"), 
    SUNDAY(7, "Domingo");

    private Integer num;
    private String name;

    WeekDay(Integer num, String name){
        this.num = num;
        this.name = name;
    }

    public Integer getNum() {
        return num;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getName();
    }
    
}


package Lesson09.ObjectInArray;

class Mushroom {
    private String name;
    private String color;

    public Mushroom(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getName () {
        return name;
    }

    public String getColor () {
        return color;
    }

    @Override
    public String toString() {
        return name + " (" + color + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mushroom other = (Mushroom) obj;
        return name.equals(other.name) && color.equals(other.color);
    }
}

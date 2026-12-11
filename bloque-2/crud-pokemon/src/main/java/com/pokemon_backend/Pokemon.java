package com.pokemon_backend;

public class Pokemon {
    private int id;
    private String name;
    private String type;
    private int baseExperience;
    private int sortOrder;
    private int weight;

    public Pokemon( String name, String type, int baseExperience, int order, int weight) {
        this.name = name;
        this.type = type;
        this.baseExperience = baseExperience;
        this.sortOrder = order;
        this.weight = weight;
    }

    public Pokemon(int id, String name, String type, int baseExperience, int order, int weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.baseExperience = baseExperience;
        this.sortOrder = order;
        this.weight = weight;
    }

    //
    public Pokemon(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getBaseExperience() {
        return baseExperience;
    }

    public void setBaseExperience(int baseExperience) {
        this.baseExperience = baseExperience;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "com.pokemon_backend.Pokemon: " +
                "\nid: "+id+
                "\nname: "+name+
                "\ntype: "+type+
                "\nbaseExperience: "+baseExperience+
                "\norder: "+ sortOrder +
                "\nweight: "+weight;
    }
}

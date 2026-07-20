package design_pattern.builder;

import org.testng.annotations.Test;

class House {
    private String foundation;
    private String walls;
    private String roof;

    public House(String foundation, String walls, String roof) {
        this.foundation = foundation;
        this.walls = walls;
        this.roof = roof;
    }

    @Override
    public String toString() {
        return ("House with " + foundation + " foundation, " + walls + " walls, and " + roof + " roof.");
    }
}

class HouseBuilder {
    private String foundation;
    private String walls;
    private String roof;

    public HouseBuilder setFoundation(String foundation) {
        this.foundation = foundation;
        return this;
    }

    public HouseBuilder setWalls(String walls) {
        this.walls = walls;
        return this;
    }

    public HouseBuilder setRoof(String roof) {
        this.roof = roof;
        return this;
    }

    public House build() {
        return new House(foundation, walls, roof);
    }
}

// Usage
public class BuilderHouse {


    @Test
    public void main() {
        House house = new HouseBuilder()
                .setFoundation("Concrete")
                .setWalls("Brick")
                .setRoof("Tile")
                .build();
        System.out.println(house);
    }
}

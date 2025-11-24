package theater;


/**
 * Represents a play with a name and type.
 *
 * @null This class may contain null fields if not provided.
 */

public class Play {

    private String name;
    private String type;

    public Play(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}

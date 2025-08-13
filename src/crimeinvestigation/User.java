
package crimeinvestigation;
import java.io.Serializable;

public class User implements Serializable {
    private int nid;
    private String name;
    private int dob;
    private String address;

    public User(int nid, String name, int dob, String address) {
        this.nid = nid;
        this.name = name;
        this.dob = dob;
        this.address = address;
    }

    public int getNid() {
        return nid;
    }

    public String getName() {
        return name;
    }

    public int getDob() {
        return dob;
    }

    public String getAddress() {
        return address;
    }
}

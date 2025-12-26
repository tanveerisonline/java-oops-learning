package person;
import java.util.Arrays;  // <-- Make sure this import is here!
public class Family {
    private boolean isMarried;
    private boolean hasChildren;
    private String wifeName;
    private String[] childrenNames;

    public Family() {

    }

    public Family(boolean isMarried,boolean hasChildren,String wifeName,String[] childrenNames){
        this.isMarried = isMarried;
        this.hasChildren = hasChildren;
        this.wifeName = wifeName;
        this.childrenNames = childrenNames;
    }

    public boolean isMarried() {
        return isMarried;
    }

    public void setMarried(boolean married) {
        isMarried = married;
    }

    public boolean HasChildren() {
        return hasChildren;
    }

    public void setHasChildren(boolean hasChildren) {
        this.hasChildren = hasChildren;
    }

    public String getWifeName() {
        return wifeName;
    }

    public void setWifeName(String wifeName) {
        this.wifeName = wifeName;
    }

    public String[] getChildrenNames() {
        return childrenNames;
    }

    public void setChildrenNames(String[] childrenNames) {
        this.childrenNames = childrenNames;
    }

    // toString() method
    @Override
    public String toString() {
        return "Family{" +
                "isMarried=" + isMarried +
                ", hasChildren=" + hasChildren +
                ", wifeName='" + wifeName + '\'' +
                ", childrenNames=" + Arrays.toString(childrenNames) +
                '}';
    }

}

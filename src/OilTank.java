/**
 * Class to describe the state of an oil tank object
 *
 * @version 1.0
 * @author Loïck Sansen
 *
 * @invar Capacity must always be non-negative
 *      | capacity >= 0
 *
 * @invar Content must always be non-negative
 *      | content >= 0
 *
 * @invar Content must not exceed the capacity of the tank
 *      | content <= capacity
 *
 * @note The overuse of documentation is mandatory within the course and has been done as we were taught.
 *
 * @note This class is programmed totally as instructed
 */
public class OilTank {

// ===========================================
//  Fields
// ===========================================
    /**
     * capacity associated with this oil tank
     */
    private int capacity = 0;

    /**
     * content associated with this oil tank
     */
    private int content = 0;

// ===========================================
//  Constructors
// ===========================================

    /**
     * Initialize a new oil tank object with given capacity and given contents
     *
     * @param capacity Capacity of the tank
     * @param content  Content of the tank
     * @effect Capacity of this tank is set to the given capacity
     * | setCapacity(capacity)
     * @effect Content of this tank is set to the given content
     * | setContent(content)
     */
    public OilTank(int capacity, int content) {
        this.setCapacity(capacity);
        this.setContent(content);
    }

    /**
     * Initialize a new oil tank object with given capacity and no contents
     *
     * @param capacity Capacity of the tank
     * @effect Initialize this tank with given capacity and zero content
     * | this(capacity, 0)
     */
    public OilTank(int capacity) {
        this(capacity, 0);
    }

    /**
     * Initialize a new oil tank with a capacity of 5000 and no contents
     *
     * @effect Initialize this tank with a capacity of 5000 and zero content
     * | this(5000, 0)
     */
    public OilTank() {
        this(5000, 0);
    }


// ===========================================
//  Setters & Getters
// ===========================================

    /**
     * Set the capacity of this tank to the given capacity
     *
     * @param capacity The capacity of the tank
     * @post If the given capacity is strictly positive, the capacity of this tank is set to that capacity
     * | if (capacity > 0)
     * |   then new.getCapacity() == capacity
     */
    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    /**
     * Set the content of this tank to given content
     *
     * @param content Content of the tank
     * @post The content of this tank will be set to the given content, clamped between 0 and capacity
     * | new.getContent() == Math.max(0, Math.min(content, getCapacity()))
     */
    public void setContent(int content) {
        if (content < 0) {
            this.content = 0;
        } else if (content > this.capacity) {
            this.content = this.capacity;
        } else {
            this.content = content;
        }
    }

    /**
     * Returns the capacity of this oil tank
     *
     * @return capacity of this oil tank
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the content of this oil tank
     *
     * @return content of this oil tank
     */
    public int getContent() {
        return content;
    }

// ===========================================
//  Simple Methods
// ===========================================

    /**
     * Adds a given amount to the contents of this tank
     *
     * @param amount The amount of oil to add
     * @post Content is increased by amount, clamped to capacity
     * | new.getContent() == Math.min(getContent() + amount, getCapacity())
     */
    public void add(int amount) {
        if (amount < 0) {
            this.remove(-amount);
        } else if (this.content + amount > this.capacity) {
            this.content = this.capacity;
        } else {
            this.content += amount;
        }
    }

    /**
     * Removes a given amount from the contents of this tank
     *
     * @param amount The amount of oil to remove
     * @post Content is decreased by amount, clamped to zero
     * | new.getContent() == Math.max(getContent() - amount, 0)
     */
    public void remove(int amount) {
        if (amount < 0) {
            this.add(-amount);
        } else if (this.content - amount < 0) {
            this.content = 0;
        } else {
            this.content -= amount;
        }
    }

    /**
     * Fills this tank fully to its capacity
     *
     * @post Content of this tank equals its capacity
     * | new.getContent() == getCapacity()
     */
    public void fillToCapacity() {
        setContent(this.capacity);
    }

    /**
     * Removes all contents from this oil tank
     *
     * @post Content of this tank is zero
     * | new.getContent() == 0
     */
    public void removeAll() {
        setContent(0);
    }


// ===========================================
//  Complex Methods
// ===========================================

    /**
     * Transfers all contents
     *
     * @param other The other oil tank to transfer to
     */
    public void transfer(OilTank other) {
        if (other == null) {
            return;
        }
        int spaceInOther = other.getCapacity() - other.getContent(); // free space in other tank
        if (this.content > spaceInOther) {
            other.add(spaceInOther);
            this.remove(spaceInOther);
        } else {
            other.add(this.content);
            this.removeAll();
        }
    }

    /**
     * Checks if this tank is percentually fuller than the other tank
     *
     * @param other The other oil tank to compare to
     * @return True if this tank is percentually fuller than the other tank, false otherwise
     */
    public boolean isFullerThan(OilTank other) {
        if (other == null) {
            return false;
        }

        double percentualContentOther = (double) this.getContent() / this.getCapacity() * 100; // *100 is redundant
        double percentualContentThis = (double) other.getContent() / other.getCapacity() * 100;

        return percentualContentOther > percentualContentThis;
    }

    /**
     * Returns the tank with the largest not largest non-filled capacity
     *
     * @param tank1 The first oil tank to compare
     * @param tank2 The second oil tank to compare
     * @param tank3 The third oil tank to compare
     * @return The tank with the largest not largest non-filled capacity
     */
    public static OilTank largestNonFilledCapacity(OilTank tank1, OilTank tank2, OilTank tank3) {
        if (tank1 == null || tank2 == null || tank3 == null){
            return null;
        }

        int free1 = tank1.getCapacity() - tank1.getContent();
        int free2 = tank2.getCapacity() - tank2.getContent();
        int free3 = tank3.getCapacity() - tank3.getContent();

        if (free1 == free2 && free1 == free3){
            System.out.printf("All tanks have the same free capacity left.");
            return null;
        }

        if (free1 >= free2 && free1 >= free3){
            return tank1;
        } else if (free2 >= free1 && free2 >= free3){
            return tank2;
        } else {
            return tank3;
        }
    }


    /**
     * Returns a string representation of this oil tank
     *
     * @return A string representation of this oil tank
     */
    @Override
    public String toString() {
        return "OilTank[capacity=" + capacity + ", content=" + content + "]";
    }

    /**
     * Returns a description of the oil tank
     *
     * @param tank The tank to describe
     * @return A description of the given tank
     * @note is static since it describes the given tank and not this tank
     */
    public static String describeOilTank(OilTank tank) {
        if (tank != null) {
            return tank + "\n" +
                    "Capacity: " + tank.getCapacity() + "\n" +
                    "Content: " + tank.getContent();
        } else {
            return "";
        }
    }


    /**
     * Checks if this tank has the same content and capacity as the other tank
     *
     * @param other The tank to compare to
     * @return True if this tank has the same content and capacity as the other tank, false otherwise
     */
    public boolean isEqualTo(OilTank other) {
        if (other == null) {
            return false;
        }
        return this.getCapacity() == other.getCapacity() && this.getContent() == other.getContent();
    }

    /**
     * Create a copy of the given oil tank
     *
     * @param tank The tank to copy
     *
     * @return A copy of the given tank
     *
     * @note is static because it creates a copy of the given tank. this is never used
     */
    public static OilTank createCopy(OilTank tank) {
        if (tank != null) {
            return new OilTank(tank.getCapacity(), tank.getContent());
        } else {
            return null;
        }
    }
}
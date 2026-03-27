import be.kuleuven.cs.som.annotate.Basic;
import be.kuleuven.cs.som.annotate.Model;
import be.kuleuven.cs.som.annotate.Raw;


/**
 * Oil tank class to describe the states of oil tanks
 *
 * @author Loïck Sansen
 *
 * @version 1.0
 *
 * @invar Capacity must always be positive
 *      | capacity >= 0
 *
 * @invar Content must always be positive
 *      | content >= 0
 *
 * @invar Content must not exceed the capacity of the tank
 *      | content <= capacity
 */
public class OilTank {
// ==========================================================
// Attributes
// ==========================================================
    private int capacity = 0;
    private int content = 0;

// ==========================================================
// Constructors
// ==========================================================

    /**
     * Create an oil tank with given capacity and no contents
     *
     * @effect Capacity is set to given capacity
     *      | setCapacity(capacity)
     *
     * @effect Content is set the given content
     *      | setContent(content)
     *
     * @post The content of this oil tank is zero
     *      | new.getContent() == 0
     *
     * @param capacity The given capacity of the oil tank
     *
     * @param content The given content of the oil tank which starts at zero
     */
    public OilTank(int capacity, int content){
        this.setCapacity(capacity);
        this.setContent(content);
    }

    /**
     * Create an oil tank with given capacity and no contents
     *
     * @param capacity The capacity of the oil
     *
     * @effect a new oil tank is initialized with a given capacity and no content
     *      | this(capacity, 0)
     *
     *
     */
    public OilTank(int capacity) {
        this(capacity, 0);
    }

    /**
     * Create an oil tank with a capacity of 5000 and no contents
     *
     * @effect a new oil tank is initialized with a capacity of 5000
     *      | this(5000, 0)
     */
    public OilTank() {
        this(5000);
    }

// ==========================================================
// Methods
// ==========================================================

    /**
     * Sets the capacity of the oil tank
     *
     * @param capacity The Capacity of the oil tank
     */
    @Basic @Raw
    private void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Sets the content of the oil tank
     *
     * @param content Content of the oil tank
     */
    @Basic @Raw
    private void setContent(int content) {
        this.content = content;
    }

    /**
     * Returns the content of the oil tank
     *
     * @return content of the oil tank
     */
    @Basic @Raw
    public int getContent() {
        return content;
    }

    /**
     * Returns the capacity of the oil tank
     *
     * @return capacity of the oil tank
     */
    @Basic @Raw
    public int getCapacity() {
        return capacity;
    }

    /**
     * Adds given amount to current content
     *
     * @effect if the sum of the current content and the amount exceeds the capacity,
     *         the content is set to the capacity of the tank.
     *      | if (amount + getContent() > getCapacity())
     *      |   then setContent(getCapacity())
     *
     * @effect If the sum of the current content and the amount does not exceed the capacity,
     *         the content is increased by the given amount.
     *      | if (amount + getContent() <= getCapacity())
     *      |   then setContent(getContent() + amount)
     *
     * @post If the amount is not positive, the content remains unchanged.
     *      | if (amount <= 0)
     *      |   then new.getContent() == getContent()
     *
     * @param amount Amount added to the content of the oil tank
     *
     * @note this. is optional if there is no ambiguity. Compiler figures out you mean the instance variable.
     */
    public void addContent(int amount) {
        if (amount > 0) {
            if (amount + getContent() > getCapacity()) {
                setContent(getCapacity());
            } else {
                setContent(getContent() + amount);
            }
        }
    }

    /**
     * Removes given amount from current content
     *
     * @effect If the difference between the content and given amount is negative,
     *         the content is set to 0.
     *      | if (getContent - amount <= 0)
     *      |   then setContent(0)
     *
     * @effect If the difference between the content and given amount is positive,
     *         the content is reduced by the given amount.
     *      | if (getContent() - amount > 0)
     *      |   then new.getContent = setContent(getContent - amount)
     *
     * @param amount Amount removed from the content
     */
    public void removeContent(int amount) {
        if (amount > 0) {
            if (getContent() - amount < 0) {
                setContent(0);
            } else {
                setContent(getContent() - amount);
            }
        }
    }

    /**
     * Fills tank to its full capacity
     *
     * @effect Content is set to capacity
     *      | setContent(getCapacity())
     */
    public void fillToCapacity() {
        setContent(getCapacity());
    }

    /**
     * Empty this oil tank
     *
     * @effect Content is set to zero
     *      | setContent(0)
     */
    public void empty(){
        setContent(0);
    }




}

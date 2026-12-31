
enum STATUS {
    ACTIVE,
    INACTIVE
}

public class __3EnumEg {

    public static final String state = "ACTIVE";

    public static void main(String[] args) {
        /**
         * ENUM (ENUMERATION) : Enum in java is the special type of data type used to define collection of fixed constants.
         * 
         * 
         * Difference bw constants and enum
         * 
         *  Constants:
         *   Store single constant value
         * 
         *  Enum :
         *      Fixed set of constant values
         * 
         * */
        String stateVal = state;
        stateVal = "UPDATED_VAL";

        STATUS st = STATUS.INACTIVE;
        // st = "hereo"; // here can't be changed.
    }
}

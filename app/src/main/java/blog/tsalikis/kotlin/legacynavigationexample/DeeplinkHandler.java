package blog.tsalikis.kotlin.legacynavigationexample;

public interface DeeplinkHandler {

    void navigateToActivityA();

    /**
     * Navigate to Activity A and load Fragment A1
     */
    void navigateToActivityAFragmentA1();

    /**
     * Navigate to Activity A and load Fragment A2
     */
    void navigateToActivityAFragmentA2();

    /**
     * Navigate to Activity B
     */
    void navigateToActivityB();

    /**
     * Navigate to Activity B and load Fragment B1
     */
    void navigateToActivityBFragmentB1();

    /**
     * Navigate to Activity B and load Fragment B2
     */
    void navigateToActivityBFragmentB2();
}

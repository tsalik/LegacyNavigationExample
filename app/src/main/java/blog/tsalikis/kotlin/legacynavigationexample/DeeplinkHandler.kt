package blog.tsalikis.kotlin.legacynavigationexample

interface DeeplinkHandler {
    /**
     * Navigate to Activity A
     */
    fun navigateToActivityA()

    /**
     * Navigate to Activity A and load Fragment A1
     */
    fun navigateToActivityAFragmentA1()

    /**
     * Navigate to Activity A and load Fragment A2
     */
    fun navigateToActivityAFragmentA2()

    /**
     * Navigate to Activity B
     */
    fun navigateToActivityB()

    /**
     * Navigate to Activity B and load Fragment B1
     */
    fun navigateToActivityBFragmentB1()

    /**
     * Navigate to Activity B and load Fragment B2
     */
    fun navigateToActivityBFragmentB2()
}

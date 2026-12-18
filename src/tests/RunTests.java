// SPDX-License-Identifier: GPL-3.0-or-later
package tests;

// Runs every test class. TempTests is left out on purpose.
// When you add a test class, give it a "public static int run()" that
// returns its failure count, and add one line for it below.
public final class RunTests
{
    private RunTests()
    {
    }

    public static void main(String[] args)
    {
        int failures = 0;

        failures += BBTest.run();

        System.out.println();
        if (failures == 0)
        {
            System.out.println("ALL TESTS PASSED");
        }
        else
        {
            System.out.println(failures + " CHECK(S) FAILED");
            System.exit(1);
        }
    }
}

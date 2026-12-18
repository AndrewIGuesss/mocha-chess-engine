// SPDX-License-Identifier: GPL-3.0-or-later
package tests;

import core.BB;

public final class BBTest
{
    private static int failures = 0;

    private BBTest()
    {
    }

    private static void check(String name, boolean passed)
    {
        if (passed)
        {
            System.out.println("PASS  " + name);
        }
        else
        {
            System.out.println("FAIL  " + name);
            failures++;
        }
    }

    public static void main(String[] args)
    {
        System.exit(run() == 0 ? 0 : 1);
    }

    // Runs every check and returns the number that failed.
    public static int run()
    {
        failures = 0;
        System.out.println("== BBTest ==");

        // squares (a1 = 0, row 0 = rank 1)
        check("sq(3, 4) == 28 (e4)", BB.sq(3, 4) == 28);
        check("row(28) == 3", BB.row(28) == 3);
        check("col(28) == 4", BB.col(28) == 4);
        check("sq(0, 0) == 0 (a1)", BB.sq(0, 0) == 0);
        check("sq(7, 7) == 63 (h8)", BB.sq(7, 7) == 63);
        check("row(63) == 7, col(63) == 7", BB.row(63) == 7 && BB.col(63) == 7);

        // single bits
        check("bit(0) == 1", BB.bit(0) == 1L);
        check("bit(63) == Long.MIN_VALUE", BB.bit(63) == Long.MIN_VALUE);
        check("has(bit(63), 63)", BB.has(BB.bit(63), 63));
        check("!has(bit(63), 62)", !BB.has(BB.bit(63), 62));
        check("clear(set(0, 28), 28) == 0", BB.clear(BB.set(0L, 28), 28) == 0L);

        // counting
        check("count(0xFF) == 8", BB.count(0xFFL) == 8);
        check("count(bit(63)) == 1", BB.count(BB.bit(63)) == 1);
        check("lowestSetBit(bit(28)) == 28", BB.lowestSetBit(BB.bit(28)) == 28);

        // loop over a1, e4, h8 (h8 makes the board negative)
        long board = BB.set(BB.set(BB.set(0L, 0), 28), 63);
        StringBuilder visited = new StringBuilder();
        while (board != 0)
        {
            visited.append(BB.lowestSetBit(board)).append(' ');
            board = BB.clearLowestSetBit(board);
        }
        check("loop visits \"0 28 63\" (got \"" + visited.toString().trim() + "\")",
            visited.toString().trim().equals("0 28 63"));

        // masks
        check("FILES[0] == A_FILE", BB.FILES[0] == BB.A_FILE);
        check("FILES[7] == H_FILE", BB.FILES[7] == BB.H_FILE);
        check("RANKS[7] == 0xFF00000000000000L", BB.RANKS[7] == 0xFF00000000000000L);
        check("count of every file and rank is 8", allEight());

        System.out.println();
        System.out.println("bit(1), b1: one 1 on the bottom line, second from the left");
        System.out.println(BB.boardToString(BB.bit(1)));
        System.out.println();
        System.out.println("A_FILE: a column of 1s on the left");
        System.out.println(BB.boardToString(BB.A_FILE));
        System.out.println();
        System.out.println("RANKS[0]: a full bottom line");
        System.out.println(BB.boardToString(BB.RANKS[0]));
        System.out.println();

        if (failures == 0)
        {
            System.out.println("BBTest: all checks passed.");
        }
        else
        {
            System.out.println("BBTest: " + failures + " check(s) FAILED.");
        }
        return failures;
    }

    private static boolean allEight()
    {
        for (int i = 0; i < 8; i++)
        {
            if (BB.count(BB.FILES[i]) != 8 || BB.count(BB.RANKS[i]) != 8)
            {
                return false;
            }
        }
        return true;
    }
}

// SPDX-License-Identifier: GPL-3.0-or-later
package core;

public final class BB
{
    private BB(){}

    public static int sq(int row, int col) {return row * 8 + col;}
    public static int row(int sq) {return sq / 8;}
    public static int col(int sq) {return sq % 8;}

    public static long bit(int sq) {return 1L << sq;}
    public static boolean has(long board, int sq) {return (board & bit(sq)) != 0;}
    public static long set(long board, int sq) {return board | bit(sq);}
    public static long clear(long board, int sq) {return board & ~bit(sq);}

    public static int count(long board) {return Long.bitCount(board);}
    public static int lowestSetBit(long board) {return Long.numberOfTrailingZeros(board);}
    public static long clearLowestSetBit(long board) {return board & board - 1;}

    public static final long A_FILE = 0x0101010101010101L;
    public static final long H_FILE = 0x8080808080808080L;
    public static final long[] FILES = new long[8];
    public static final long[] RANKS = new long[8];
    static
    {
        FILES[0] = A_FILE;
        RANKS[0] = 0xFFL;
        for (int i = 1; i < 8; i++)
        {
            FILES[i] = FILES[0] << i;
            RANKS[i] = RANKS[0] << (8 * i);
        }
    }

    public static String boardToString(long board)
    {
        StringBuilder boardSB = new StringBuilder();
        for (int row = 7; row >= 0; row--)
        {
            boardSB.append(row + 1);
            boardSB.append(" |");
            for (int col = 0; col <= 7; col++)
            {
                if (has(board, sq(row, col))) boardSB.append(" 1");
                else boardSB.append(" .");
            }
            boardSB.append("\n");
        }
        boardSB.append("   ----------------\n");
        boardSB.append("    a b c d e f g h");
        return boardSB.toString();
    }
}

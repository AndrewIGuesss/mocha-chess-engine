package tests;

public class _TempTests 
{
    public static void main(String[] args) 
    {
        System.out.println(core.BB.bit(0));
        System.out.println(core.BB.bit(63));
        System.out.println(core.BB.has(core.BB.bit(63), 63));
        System.out.println(core.BB.clear(core.BB.set(0L, 28), 28));
        System.out.println(core.BB.FILES[7] == core.BB.H_FILE);
        System.out.println(core.BB.boardToString(core.BB.RANKS[0]));
    }
}

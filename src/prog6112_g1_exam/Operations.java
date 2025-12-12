package prog6112_g1_exam;
    
public class Operations implements IOperations
{
    @Override
    public int TotalOperations(int[][] operations) 
    {
        int total = 0;
        for (int[] row : operations) 
        {
            for (int operation : row) 
            {
                total += operation;
            }
        }
        return total;
    }

    @Override
    public double AverageOperations(int[][] operations) 
    {
        float total = 0;
        int count = 0;
        for (int[] row : operations) 
        {
            for (int operation : row) 
            {
                total += operation;
                count++;
            }
        }
        return total / count;
    }

    @Override
    public int MaxOperations(int[][] operations) 
    {
        int max = Integer.MIN_VALUE;
        for (int[] row : operations) 
        {
            for (int operation : row) 
            {
                if (operation > max) 
                {
                    max = operation;
                }
            }
        }
        return max;
    }

    @Override
    public int MinOperations(int[][] operations) 
    {
        int min = Integer.MAX_VALUE;
        for (int[] row : operations) 
        {
            for (int operation : row) 
            {
                if (operation < min) 
                {
                    min = operation;
                }
            }
        }
        return min;
    }
    
}


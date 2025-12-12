package Question_2;

public class Operations implements IOperations
{
    private int[][] operationsData;

    //PASSING 2D ARRAY INTO OBJECT
    public Operations(int[][] operationsData)
    {
        this.operationsData = operationsData;
    }

    @Override
    public int[][] GetOperationsData()
    {
        return operationsData;
    }

    @Override
    public int GetTotalOperations()
    {
        int total = 0;
        for (int[] row : operationsData) 
        {
            for (int value : row)
            {
                total += value;
            }
        }
        return total;
    }

    @Override
    public int GetTotalOperationsForYearOne()
    {
        int total = 0;

        // Year 1 = row 0
        for (int value : operationsData[0])
        {
            total += value;
        }

        return total;
    }

    @Override
    public int GetTotalOperationsForYearTwo()
    {
        int total = 0;

        // Year 2 = row 1
        for (int value : operationsData[1])
        {
            total += value;
        }

        return total;
    }
}

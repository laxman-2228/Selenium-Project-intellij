package org.testNGs.practic;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EducationDependOnMethods {

    @Test(priority = 0, expectedExceptions = Exception.class)
    public void tenthStd(){
        int a = 20;
        System.out.println(a/0);
        Assert.assertTrue(true);
        System.out.println("Finished Tenth Standerd");
    }

    @Test(dependsOnMethods = "tenthStd", alwaysRun = true )
    public void twelthStd(){
        System.out.println("Finished Twelth Standerd");
    }

    @Test(dependsOnMethods = "twelthStd")
    public void engineering(){
        System.out.println("Finished Engineering");
    }
}

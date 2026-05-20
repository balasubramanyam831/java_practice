package com.loose.coupling;

import com.tight.coupling.UserManager;

public class LooseCouplingExample {
   public static void main(String args[]) {
        UserDatabaseProvider databaseProvider = new UserDatabaseProvider();
       UserManager userManagerWithDB = new UserManager(databaseProvider);
       System.out.println(userManagerWithDB.getUserInfo());
    }
}

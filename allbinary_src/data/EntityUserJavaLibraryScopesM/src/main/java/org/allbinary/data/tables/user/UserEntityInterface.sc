#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.data.tables.user
# jinterface UserEntityInterface extends BasicDataTableInterface
# jabstract UserEntityInterface getAdministrators_0
# jabstract UserEntityInterface getStoreManagers_1
# jabstract UserEntityInterface getCustomers_0
# jabstract UserEntityInterface getUsersWithRole_1
# jabstract UserEntityInterface getUsers_1
# jabstract UserEntityInterface getUser_1
# jabstract UserEntityInterface login_2
# jabstract UserEntityInterface deleteWhere_2
# jabstract UserEntityInterface insert_1
# jabstract UserEntityInterface update_2
global UserEntityInterface__sinit = 0:i64
# jsig UserEntityInterface__clinit -> i64
fn UserEntityInterface__clinit ()
    returning i64
    if ((deref UserEntityInterface__sinit) != 0:i64)
        return 0:i64
    UserEntityInterface__sinit = 1:i64
    return 0:i64


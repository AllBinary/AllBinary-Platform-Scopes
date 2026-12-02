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
# jpackage org.allbinary.business.user
# jinterface UserFactoryInterface extends Serializable
# jabstract UserFactoryInterface getInstance_1
global UserFactoryInterface__sinit = 0:i64
# jsig UserFactoryInterface__clinit -> i64
fn UserFactoryInterface__clinit ()
    returning i64
    if ((deref UserFactoryInterface__sinit) != 0:i64)
        return 0:i64
    UserFactoryInterface__sinit = 1:i64
    return 0:i64


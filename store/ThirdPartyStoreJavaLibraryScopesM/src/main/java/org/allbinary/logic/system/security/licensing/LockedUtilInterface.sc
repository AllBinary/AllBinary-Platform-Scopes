#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.logic.system.security.licensing
# jinterface LockedUtilInterface
# jabstract LockedUtilInterface isLocked_0
# jabstract LockedUtilInterface isLockedFeature_1
global LockedUtilInterface__sinit = 0:i64
# jsig LockedUtilInterface__clinit -> i64
fn LockedUtilInterface__clinit ()
    returning i64
    if ((deref LockedUtilInterface__sinit) != 0:i64)
        return 0:i64
    LockedUtilInterface__sinit = 1:i64
    return 0:i64


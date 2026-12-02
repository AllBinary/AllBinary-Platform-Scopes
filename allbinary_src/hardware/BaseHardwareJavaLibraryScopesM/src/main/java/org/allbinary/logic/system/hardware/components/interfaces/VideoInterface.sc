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
# jpackage org.allbinary.logic.system.hardware.components.interfaces
# jinterface VideoInterface
global VideoInterface__sinit = 0:i64
# jsig VideoInterface__clinit -> i64
fn VideoInterface__clinit ()
    returning i64
    if ((deref VideoInterface__sinit) != 0:i64)
        return 0:i64
    VideoInterface__sinit = 1:i64
    return 0:i64


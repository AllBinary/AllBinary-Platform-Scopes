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
# jpackage org.allbinary.logic.util.cache
# jinterface PoolInterface extends CacheInterface
# jabstract PoolInterface remove_1
global PoolInterface__sinit = 0:i64
# jsig PoolInterface__clinit -> i64
fn PoolInterface__clinit ()
    returning i64
    if ((deref PoolInterface__sinit) != 0:i64)
        return 0:i64
    PoolInterface__sinit = 1:i64
    return 0:i64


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
# jinterface CacheInterface
# jabstract CacheInterface add_1
# jabstract CacheInterface addArray_1
# jabstract CacheInterface clear_0
global CacheInterface__sinit = 0:i64
# jsig CacheInterface__clinit -> i64
fn CacheInterface__clinit ()
    returning i64
    if ((deref CacheInterface__sinit) != 0:i64)
        return 0:i64
    CacheInterface__sinit = 1:i64
    return 0:i64


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.util
# jclass ABStack extends Stack
global ABStack__sinit = 0:i64
# jsig ABStack__clinit -> i64
fn ABStack__clinit ()
    returning i64
    if ((deref ABStack__sinit) != 0:i64)
        return 0:i64
    ABStack__sinit = 1:i64
    (Stack__clinit)
    return 0:i64
# jsig ABStack__initFields i64 -> i64
fn ABStack__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABStack__init_0 i64 -> i64
fn ABStack__init_0 (this)
    returning i64
    let this = (jI this)
    (Stack__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABStack__initFields this)
# jsig ABStack__new_0 -> i64
fn ABStack__new_0 ()
    returning i64
    (ABStack__clinit)
    local this : i64 = (jnew (deref jcid_ABStack) (deref jsize_ABStack))
    (ABStack__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


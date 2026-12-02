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
# jpackage org.allbinary.debug
# jclass DebugFactory extends Object
global DebugFactory__sinit = 0:i64
# jsig DebugFactory__clinit -> i64
fn DebugFactory__clinit ()
    returning i64
    if ((deref DebugFactory__sinit) != 0:i64)
        return 0:i64
    DebugFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DebugFactory__initFields i64 -> i64
fn DebugFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DebugFactory__init_0 i64 -> i64
fn DebugFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DebugFactory__initFields this)
# jsig DebugFactory__new_0 -> i64
fn DebugFactory__new_0 ()
    returning i64
    (DebugFactory__clinit)
    local this : i64 = (jnew (deref jcid_DebugFactory) (deref jsize_DebugFactory))
    (DebugFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DebugFactory__s_getInstance_0 -> i64
fn DebugFactory__s_getInstance_0 ()
    returning i64
    (DebugFactory__clinit)
    return (NoDebug__s_getInstance_0)


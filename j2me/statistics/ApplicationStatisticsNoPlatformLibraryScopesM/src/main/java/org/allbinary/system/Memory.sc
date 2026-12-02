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
# jpackage org.allbinary.system
# jclass Memory extends Object
global Memory__sinit = 0:i64
# jsig Memory__clinit -> i64
fn Memory__clinit ()
    returning i64
    if ((deref Memory__sinit) != 0:i64)
        return 0:i64
    Memory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Memory__initFields i64 -> i64
fn Memory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Memory__init_0 i64 -> i64
fn Memory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Memory__initFields this)
# jsig Memory__new_0 -> i64
fn Memory__new_0 ()
    returning i64
    (Memory__clinit)
    local this : i64 = (jnew (deref jcid_Memory) (deref jsize_Memory))
    (Memory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Memory__s_getInfo_0 -> i64
fn Memory__s_getInfo_0 ()
    returning i64
    (Memory__clinit)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


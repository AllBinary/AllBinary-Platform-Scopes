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
# jpackage org.allbinary.game.part
# jclass PartInterfaceUtil extends Object
global PartInterfaceUtil__sinit = 0:i64
global PartInterfaceUtil__sv_SINGLETON = 0:i64
# jsig PartInterfaceUtil__sget_SINGLETON -> i64
fn PartInterfaceUtil__sget_SINGLETON ()
    returning i64
    (PartInterfaceUtil__clinit)
    return (deref PartInterfaceUtil__sv_SINGLETON)
# jsig PartInterfaceUtil__sset_SINGLETON i64 -> i64
fn PartInterfaceUtil__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PartInterfaceUtil__clinit)
    PartInterfaceUtil__sv_SINGLETON = v
    return v
# jsig PartInterfaceUtil__clinit -> i64
fn PartInterfaceUtil__clinit ()
    returning i64
    if ((deref PartInterfaceUtil__sinit) != 0:i64)
        return 0:i64
    PartInterfaceUtil__sinit = 1:i64
    (Object__clinit)
    PartInterfaceUtil__sv_SINGLETON = (jr_newArray 0:i64)
    return 0:i64
# jsig PartInterfaceUtil__initFields i64 -> i64
fn PartInterfaceUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PartInterfaceUtil__init_0 i64 -> i64
fn PartInterfaceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PartInterfaceUtil__initFields this)
# jsig PartInterfaceUtil__new_0 -> i64
fn PartInterfaceUtil__new_0 ()
    returning i64
    (PartInterfaceUtil__clinit)
    local this : i64 = (jnew (deref jcid_PartInterfaceUtil) (deref jsize_PartInterfaceUtil))
    (PartInterfaceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PartInterfaceUtil__s_getZeroArray_0 -> i64
fn PartInterfaceUtil__s_getZeroArray_0 ()
    returning i64
    (PartInterfaceUtil__clinit)
    return (PartInterfaceUtil__sget_SINGLETON)


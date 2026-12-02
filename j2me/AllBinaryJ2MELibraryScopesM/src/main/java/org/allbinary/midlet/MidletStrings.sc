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
# jpackage org.allbinary.midlet
# jclass MidletStrings extends Object
# jfield MidletStrings COMMAND_ACTION
global MidletStrings__sinit = 0:i64
global MidletStrings__sv_instance = 0:i64
# jsig MidletStrings__sget_instance -> i64
fn MidletStrings__sget_instance ()
    returning i64
    (MidletStrings__clinit)
    return (deref MidletStrings__sv_instance)
# jsig MidletStrings__sset_instance i64 -> i64
fn MidletStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (MidletStrings__clinit)
    MidletStrings__sv_instance = v
    return v
# jsig MidletStrings__clinit -> i64
fn MidletStrings__clinit ()
    returning i64
    if ((deref MidletStrings__sinit) != 0:i64)
        return 0:i64
    MidletStrings__sinit = 1:i64
    (Object__clinit)
    MidletStrings__sv_instance = (MidletStrings__new_0)
    return 0:i64
# jsig MidletStrings__initFields i64 -> i64
fn MidletStrings__initFields (this)
    returning i64
    let this = (jI this)
    (MidletStrings__uset_COMMAND_ACTION this (jr_str "commandAction"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MidletStrings__init_0 i64 -> i64
fn MidletStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MidletStrings__initFields this)
# jsig MidletStrings__new_0 -> i64
fn MidletStrings__new_0 ()
    returning i64
    (MidletStrings__clinit)
    local this : i64 = (jnew (deref jcid_MidletStrings) (deref jsize_MidletStrings))
    (MidletStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MidletStrings__s_getInstance_0 -> i64
fn MidletStrings__s_getInstance_0 ()
    returning i64
    (MidletStrings__clinit)
    return (MidletStrings__sget_instance)


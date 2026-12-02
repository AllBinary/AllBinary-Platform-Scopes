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
# jclass MidletIcon extends Object
global MidletIcon__sinit = 0:i64
global MidletIcon__sv_RESOURCE = 0:i64
# jsig MidletIcon__sget_RESOURCE -> i64
fn MidletIcon__sget_RESOURCE ()
    returning i64
    (MidletIcon__clinit)
    return (deref MidletIcon__sv_RESOURCE)
# jsig MidletIcon__sset_RESOURCE i64 -> i64
fn MidletIcon__sset_RESOURCE (v)
    returning i64
    let v = (jI v)
    (MidletIcon__clinit)
    MidletIcon__sv_RESOURCE = v
    return v
# jsig MidletIcon__clinit -> i64
fn MidletIcon__clinit ()
    returning i64
    if ((deref MidletIcon__sinit) != 0:i64)
        return 0:i64
    MidletIcon__sinit = 1:i64
    (Object__clinit)
    MidletIcon__sv_RESOURCE = (jr_str "icon")
    return 0:i64
# jsig MidletIcon__initFields i64 -> i64
fn MidletIcon__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MidletIcon__init_0 i64 -> i64
fn MidletIcon__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MidletIcon__initFields this)
# jsig MidletIcon__new_0 -> i64
fn MidletIcon__new_0 ()
    returning i64
    (MidletIcon__clinit)
    local this : i64 = (jnew (deref jcid_MidletIcon) (deref jsize_MidletIcon))
    (MidletIcon__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


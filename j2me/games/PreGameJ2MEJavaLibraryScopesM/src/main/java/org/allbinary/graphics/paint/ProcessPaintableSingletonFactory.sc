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
# jpackage org.allbinary.graphics.paint
# jclass ProcessPaintableSingletonFactory extends Object
global ProcessPaintableSingletonFactory__sinit = 0:i64
global ProcessPaintableSingletonFactory__sv_SINGLETON = 0:i64
# jsig ProcessPaintableSingletonFactory__sget_SINGLETON -> i64
fn ProcessPaintableSingletonFactory__sget_SINGLETON ()
    returning i64
    (ProcessPaintableSingletonFactory__clinit)
    return (deref ProcessPaintableSingletonFactory__sv_SINGLETON)
# jsig ProcessPaintableSingletonFactory__sset_SINGLETON i64 -> i64
fn ProcessPaintableSingletonFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ProcessPaintableSingletonFactory__clinit)
    ProcessPaintableSingletonFactory__sv_SINGLETON = v
    return v
# jsig ProcessPaintableSingletonFactory__clinit -> i64
fn ProcessPaintableSingletonFactory__clinit ()
    returning i64
    if ((deref ProcessPaintableSingletonFactory__sinit) != 0:i64)
        return 0:i64
    ProcessPaintableSingletonFactory__sinit = 1:i64
    (Object__clinit)
    ProcessPaintableSingletonFactory__sv_SINGLETON = (ProcessPaintable__new_0)
    return 0:i64
# jsig ProcessPaintableSingletonFactory__initFields i64 -> i64
fn ProcessPaintableSingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProcessPaintableSingletonFactory__init_0 i64 -> i64
fn ProcessPaintableSingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProcessPaintableSingletonFactory__initFields this)
    return 0:i64
# jsig ProcessPaintableSingletonFactory__new_0 -> i64
fn ProcessPaintableSingletonFactory__new_0 ()
    returning i64
    (ProcessPaintableSingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProcessPaintableSingletonFactory) (deref jsize_ProcessPaintableSingletonFactory))
    (ProcessPaintableSingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProcessPaintableSingletonFactory__s_getInstance_0 -> i64
fn ProcessPaintableSingletonFactory__s_getInstance_0 ()
    returning i64
    (ProcessPaintableSingletonFactory__clinit)
    return (ProcessPaintableSingletonFactory__sget_SINGLETON)


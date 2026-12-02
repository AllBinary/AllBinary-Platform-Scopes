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
# jclass StatePaintableFactory extends Object
global StatePaintableFactory__sinit = 0:i64
global StatePaintableFactory__sv_instance = 0:i64
# jsig StatePaintableFactory__sget_instance -> i64
fn StatePaintableFactory__sget_instance ()
    returning i64
    (StatePaintableFactory__clinit)
    return (deref StatePaintableFactory__sv_instance)
# jsig StatePaintableFactory__sset_instance i64 -> i64
fn StatePaintableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StatePaintableFactory__clinit)
    StatePaintableFactory__sv_instance = v
    return v
# jsig StatePaintableFactory__clinit -> i64
fn StatePaintableFactory__clinit ()
    returning i64
    if ((deref StatePaintableFactory__sinit) != 0:i64)
        return 0:i64
    StatePaintableFactory__sinit = 1:i64
    (Object__clinit)
    StatePaintableFactory__sv_instance = (StatePaintable__new_0)
    return 0:i64
# jsig StatePaintableFactory__initFields i64 -> i64
fn StatePaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StatePaintableFactory__init_0 i64 -> i64
fn StatePaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StatePaintableFactory__initFields this)
# jsig StatePaintableFactory__new_0 -> i64
fn StatePaintableFactory__new_0 ()
    returning i64
    (StatePaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_StatePaintableFactory) (deref jsize_StatePaintableFactory))
    (StatePaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StatePaintableFactory__s_getInstance_0 -> i64
fn StatePaintableFactory__s_getInstance_0 ()
    returning i64
    (StatePaintableFactory__clinit)
    return (StatePaintableFactory__sget_instance)


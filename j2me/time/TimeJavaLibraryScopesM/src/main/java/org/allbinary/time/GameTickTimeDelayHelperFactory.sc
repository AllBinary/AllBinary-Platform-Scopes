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
# jpackage org.allbinary.time
# jclass GameTickTimeDelayHelperFactory extends Object
global GameTickTimeDelayHelperFactory__sinit = 0:i64
global GameTickTimeDelayHelperFactory__sv_instance = 0:i64
# jsig GameTickTimeDelayHelperFactory__sget_instance -> i64
fn GameTickTimeDelayHelperFactory__sget_instance ()
    returning i64
    (GameTickTimeDelayHelperFactory__clinit)
    return (deref GameTickTimeDelayHelperFactory__sv_instance)
# jsig GameTickTimeDelayHelperFactory__sset_instance i64 -> i64
fn GameTickTimeDelayHelperFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameTickTimeDelayHelperFactory__clinit)
    GameTickTimeDelayHelperFactory__sv_instance = v
    return v
# jsig GameTickTimeDelayHelperFactory__clinit -> i64
fn GameTickTimeDelayHelperFactory__clinit ()
    returning i64
    if ((deref GameTickTimeDelayHelperFactory__sinit) != 0:i64)
        return 0:i64
    GameTickTimeDelayHelperFactory__sinit = 1:i64
    (Object__clinit)
    GameTickTimeDelayHelperFactory__sv_instance = (GameTickTimeDelayHelper__new_1 -1:i64)
    return 0:i64
# jsig GameTickTimeDelayHelperFactory__initFields i64 -> i64
fn GameTickTimeDelayHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameTickTimeDelayHelperFactory__s_getInstance_0 -> i64
fn GameTickTimeDelayHelperFactory__s_getInstance_0 ()
    returning i64
    (GameTickTimeDelayHelperFactory__clinit)
    return (GameTickTimeDelayHelperFactory__sget_instance)
# jsig GameTickTimeDelayHelperFactory__init_0 i64 -> i64
fn GameTickTimeDelayHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickTimeDelayHelperFactory__initFields this)
    return 0:i64
# jsig GameTickTimeDelayHelperFactory__new_0 -> i64
fn GameTickTimeDelayHelperFactory__new_0 ()
    returning i64
    (GameTickTimeDelayHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameTickTimeDelayHelperFactory) (deref jsize_GameTickTimeDelayHelperFactory))
    (GameTickTimeDelayHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


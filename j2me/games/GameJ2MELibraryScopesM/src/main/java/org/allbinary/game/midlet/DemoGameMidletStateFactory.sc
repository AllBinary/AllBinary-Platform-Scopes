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
# jpackage org.allbinary.game.midlet
# jclass DemoGameMidletStateFactory extends Object
# jfield DemoGameMidletStateFactory NONE START_DEMO START_GAME START_INPUT_MAPPING
global DemoGameMidletStateFactory__sinit = 0:i64
global DemoGameMidletStateFactory__sv_STATE = 0:i64
# jsig DemoGameMidletStateFactory__sget_STATE -> i64
fn DemoGameMidletStateFactory__sget_STATE ()
    returning i64
    (DemoGameMidletStateFactory__clinit)
    return (deref DemoGameMidletStateFactory__sv_STATE)
# jsig DemoGameMidletStateFactory__sset_STATE i64 -> i64
fn DemoGameMidletStateFactory__sset_STATE (v)
    returning i64
    let v = (jI v)
    (DemoGameMidletStateFactory__clinit)
    DemoGameMidletStateFactory__sv_STATE = v
    return v
# jsig DemoGameMidletStateFactory__clinit -> i64
fn DemoGameMidletStateFactory__clinit ()
    returning i64
    if ((deref DemoGameMidletStateFactory__sinit) != 0:i64)
        return 0:i64
    DemoGameMidletStateFactory__sinit = 1:i64
    (Object__clinit)
    DemoGameMidletStateFactory__sv_STATE = (DemoGameMidletStateFactory__new_0)
    return 0:i64
# jsig DemoGameMidletStateFactory__initFields i64 -> i64
fn DemoGameMidletStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DemoGameMidletStateFactory__uset_NONE this (DemoGameMidletState__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletStateFactory__uset_START_DEMO this (DemoGameMidletState__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletStateFactory__uset_START_GAME this (DemoGameMidletState__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletStateFactory__uset_START_INPUT_MAPPING this (DemoGameMidletState__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameMidletStateFactory__init_0 i64 -> i64
fn DemoGameMidletStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletStateFactory__initFields this)
    return 0:i64
# jsig DemoGameMidletStateFactory__new_0 -> i64
fn DemoGameMidletStateFactory__new_0 ()
    returning i64
    (DemoGameMidletStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameMidletStateFactory) (deref jsize_DemoGameMidletStateFactory))
    (DemoGameMidletStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameMidletStateFactory__s_getInstance_0 -> i64
fn DemoGameMidletStateFactory__s_getInstance_0 ()
    returning i64
    (DemoGameMidletStateFactory__clinit)
    return (DemoGameMidletStateFactory__sget_STATE)


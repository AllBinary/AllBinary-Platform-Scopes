#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2009 AllBinary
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
# jpackage org.allbinary.android.input.motion.api1
# jclass GameInputMotionInfoAPI1 extends GameInputMotionInfo
global GameInputMotionInfoAPI1__sinit = 0:i64
global GameInputMotionInfoAPI1__sv_instance = 0:i64
# jsig GameInputMotionInfoAPI1__sget_instance -> i64
fn GameInputMotionInfoAPI1__sget_instance ()
    returning i64
    (GameInputMotionInfoAPI1__clinit)
    return (deref GameInputMotionInfoAPI1__sv_instance)
# jsig GameInputMotionInfoAPI1__sset_instance i64 -> i64
fn GameInputMotionInfoAPI1__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputMotionInfoAPI1__clinit)
    GameInputMotionInfoAPI1__sv_instance = v
    return v
# jsig GameInputMotionInfoAPI1__clinit -> i64
fn GameInputMotionInfoAPI1__clinit ()
    returning i64
    if ((deref GameInputMotionInfoAPI1__sinit) != 0:i64)
        return 0:i64
    GameInputMotionInfoAPI1__sinit = 1:i64
    (GameInputMotionInfo__clinit)
    GameInputMotionInfoAPI1__sv_instance = (GameInputMotionInfoAPI1__new_0)
    return 0:i64
# jsig GameInputMotionInfoAPI1__initFields i64 -> i64
fn GameInputMotionInfoAPI1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputMotionInfoAPI1__s_getInstance_0 -> i64
fn GameInputMotionInfoAPI1__s_getInstance_0 ()
    returning i64
    (GameInputMotionInfoAPI1__clinit)
    return (GameInputMotionInfoAPI1__sget_instance)
# jsig GameInputMotionInfoAPI1__init_0 i64 -> i64
fn GameInputMotionInfoAPI1__init_0 (this)
    returning i64
    let this = (jI this)
    (GameInputMotionInfo__init_2 this 4:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionInfoAPI1__initFields this)
    return 0:i64
# jsig GameInputMotionInfoAPI1__new_0 -> i64
fn GameInputMotionInfoAPI1__new_0 ()
    returning i64
    (GameInputMotionInfoAPI1__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionInfoAPI1) (deref jsize_GameInputMotionInfoAPI1))
    (GameInputMotionInfoAPI1__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


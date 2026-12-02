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
# jpackage org.allbinary.android.input.motion.api5
# jclass GameInputMotionInfoAPI5 extends GameInputMotionInfo
global GameInputMotionInfoAPI5__sinit = 0:i64
global GameInputMotionInfoAPI5__sv_instance = 0:i64
# jsig GameInputMotionInfoAPI5__sget_instance -> i64
fn GameInputMotionInfoAPI5__sget_instance ()
    returning i64
    (GameInputMotionInfoAPI5__clinit)
    return (deref GameInputMotionInfoAPI5__sv_instance)
# jsig GameInputMotionInfoAPI5__sset_instance i64 -> i64
fn GameInputMotionInfoAPI5__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputMotionInfoAPI5__clinit)
    GameInputMotionInfoAPI5__sv_instance = v
    return v
# jsig GameInputMotionInfoAPI5__clinit -> i64
fn GameInputMotionInfoAPI5__clinit ()
    returning i64
    if ((deref GameInputMotionInfoAPI5__sinit) != 0:i64)
        return 0:i64
    GameInputMotionInfoAPI5__sinit = 1:i64
    (GameInputMotionInfo__clinit)
    GameInputMotionInfoAPI5__sv_instance = (GameInputMotionInfoAPI5__new_0)
    return 0:i64
# jsig GameInputMotionInfoAPI5__initFields i64 -> i64
fn GameInputMotionInfoAPI5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputMotionInfoAPI5__s_getInstance_0 -> i64
fn GameInputMotionInfoAPI5__s_getInstance_0 ()
    returning i64
    (GameInputMotionInfoAPI5__clinit)
    return (GameInputMotionInfoAPI5__sget_instance)
# jsig GameInputMotionInfoAPI5__init_0 i64 -> i64
fn GameInputMotionInfoAPI5__init_0 (this)
    returning i64
    let this = (jI this)
    (GameInputMotionInfo__init_2 this (Integer__sget_MAX_VALUE) 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionInfoAPI5__initFields this)
    return 0:i64
# jsig GameInputMotionInfoAPI5__new_0 -> i64
fn GameInputMotionInfoAPI5__new_0 ()
    returning i64
    (GameInputMotionInfoAPI5__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionInfoAPI5) (deref jsize_GameInputMotionInfoAPI5))
    (GameInputMotionInfoAPI5__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


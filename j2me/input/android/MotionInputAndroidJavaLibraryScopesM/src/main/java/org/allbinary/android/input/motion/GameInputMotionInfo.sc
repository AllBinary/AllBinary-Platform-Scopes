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
# jpackage org.allbinary.android.input.motion
# jclass GameInputMotionInfo extends Object
# jfield GameInputMotionInfo MAX_API MAX_POINTERS
global GameInputMotionInfo__sinit = 0:i64
# jsig GameInputMotionInfo__clinit -> i64
fn GameInputMotionInfo__clinit ()
    returning i64
    if ((deref GameInputMotionInfo__sinit) != 0:i64)
        return 0:i64
    GameInputMotionInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInputMotionInfo__initFields i64 -> i64
fn GameInputMotionInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputMotionInfo__init_2 i64 i64 i64 -> i64
fn GameInputMotionInfo__init_2 (this p_maxApi p_maxPointers)
    returning i64
    let this = (jI this)
    let p_maxApi = (jI p_maxApi)
    let p_maxPointers = (jI p_maxPointers)
    local l_maxApi : i64 = p_maxApi
    local l_maxPointers : i64 = p_maxPointers
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionInfo__initFields this)
    (GameInputMotionInfo__uset_MAX_API this (deref l_maxApi))
    (GameInputMotionInfo__uset_MAX_POINTERS this (deref l_maxPointers))
    return 0:i64
# jsig GameInputMotionInfo__new_2 i64 i64 -> i64
fn GameInputMotionInfo__new_2 (p_maxApi p_maxPointers)
    returning i64
    let p_maxApi = (jI p_maxApi)
    let p_maxPointers = (jI p_maxPointers)
    (GameInputMotionInfo__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionInfo) (deref jsize_GameInputMotionInfo))
    (GameInputMotionInfo__init_2 (deref this) p_maxApi p_maxPointers)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


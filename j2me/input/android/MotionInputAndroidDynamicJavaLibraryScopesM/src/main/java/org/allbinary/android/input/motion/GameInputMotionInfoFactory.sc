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
# jclass GameInputMotionInfoFactory extends Object
global GameInputMotionInfoFactory__sinit = 0:i64
# jsig GameInputMotionInfoFactory__clinit -> i64
fn GameInputMotionInfoFactory__clinit ()
    returning i64
    if ((deref GameInputMotionInfoFactory__sinit) != 0:i64)
        return 0:i64
    GameInputMotionInfoFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInputMotionInfoFactory__initFields i64 -> i64
fn GameInputMotionInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputMotionInfoFactory__init_0 i64 -> i64
fn GameInputMotionInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInputMotionInfoFactory__initFields this)
# jsig GameInputMotionInfoFactory__new_0 -> i64
fn GameInputMotionInfoFactory__new_0 ()
    returning i64
    (GameInputMotionInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionInfoFactory) (deref jsize_GameInputMotionInfoFactory))
    (GameInputMotionInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMotionInfoFactory__s_getInstance_0 -> i64
fn GameInputMotionInfoFactory__s_getInstance_0 ()
    returning i64
    (GameInputMotionInfoFactory__clinit)
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) <= 4:i64)))
        return (GameInputMotionInfoAPI1__s_getInstance_0)
    else
        return (GameInputMotionInfoAPI5__s_getInstance_0)


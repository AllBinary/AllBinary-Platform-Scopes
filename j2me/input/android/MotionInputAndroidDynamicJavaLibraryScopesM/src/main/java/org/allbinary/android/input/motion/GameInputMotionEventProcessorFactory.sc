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
# jclass GameInputMotionEventProcessorFactory extends Object
global GameInputMotionEventProcessorFactory__sinit = 0:i64
# jsig GameInputMotionEventProcessorFactory__clinit -> i64
fn GameInputMotionEventProcessorFactory__clinit ()
    returning i64
    if ((deref GameInputMotionEventProcessorFactory__sinit) != 0:i64)
        return 0:i64
    GameInputMotionEventProcessorFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInputMotionEventProcessorFactory__initFields i64 -> i64
fn GameInputMotionEventProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputMotionEventProcessorFactory__init_0 i64 -> i64
fn GameInputMotionEventProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInputMotionEventProcessorFactory__initFields this)
# jsig GameInputMotionEventProcessorFactory__new_0 -> i64
fn GameInputMotionEventProcessorFactory__new_0 ()
    returning i64
    (GameInputMotionEventProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionEventProcessorFactory) (deref jsize_GameInputMotionEventProcessorFactory))
    (GameInputMotionEventProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMotionEventProcessorFactory__s_getInstance_0 -> i64
fn GameInputMotionEventProcessorFactory__s_getInstance_0 ()
    returning i64
    (GameInputMotionEventProcessorFactory__clinit)
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) <= 4:i64)))
        return (GameInputMotionEventProcessorAPI1__s_getInstance_0)
    else
        return (GameInputMotionEventProcessorAPI5__s_getInstance_0)


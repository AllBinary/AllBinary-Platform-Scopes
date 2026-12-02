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
# jpackage org.allbinary.input.motion.gesture.configuration
# jclass MotionGestureConfigurationFactory extends Object
global MotionGestureConfigurationFactory__sinit = 0:i64
global MotionGestureConfigurationFactory__sv_config = 0:i64
# jsig MotionGestureConfigurationFactory__sget_config -> i64
fn MotionGestureConfigurationFactory__sget_config ()
    returning i64
    (MotionGestureConfigurationFactory__clinit)
    return (deref MotionGestureConfigurationFactory__sv_config)
# jsig MotionGestureConfigurationFactory__sset_config i64 -> i64
fn MotionGestureConfigurationFactory__sset_config (v)
    returning i64
    let v = (jI v)
    (MotionGestureConfigurationFactory__clinit)
    MotionGestureConfigurationFactory__sv_config = v
    return v
# jsig MotionGestureConfigurationFactory__clinit -> i64
fn MotionGestureConfigurationFactory__clinit ()
    returning i64
    if ((deref MotionGestureConfigurationFactory__sinit) != 0:i64)
        return 0:i64
    MotionGestureConfigurationFactory__sinit = 1:i64
    (Object__clinit)
    MotionGestureConfigurationFactory__sv_config = (MotionGestureConfiguration__new_0)
    return 0:i64
# jsig MotionGestureConfigurationFactory__initFields i64 -> i64
fn MotionGestureConfigurationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionGestureConfigurationFactory__init_0 i64 -> i64
fn MotionGestureConfigurationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfigurationFactory__initFields this)
    return 0:i64
# jsig MotionGestureConfigurationFactory__new_0 -> i64
fn MotionGestureConfigurationFactory__new_0 ()
    returning i64
    (MotionGestureConfigurationFactory__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureConfigurationFactory) (deref jsize_MotionGestureConfigurationFactory))
    (MotionGestureConfigurationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureConfigurationFactory__s_getInstance_0 -> i64
fn MotionGestureConfigurationFactory__s_getInstance_0 ()
    returning i64
    (MotionGestureConfigurationFactory__clinit)
    return (MotionGestureConfigurationFactory__sget_config)


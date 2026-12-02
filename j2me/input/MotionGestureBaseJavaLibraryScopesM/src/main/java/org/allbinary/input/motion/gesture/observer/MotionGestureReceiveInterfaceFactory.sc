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
# jpackage org.allbinary.input.motion.gesture.observer
# jclass MotionGestureReceiveInterfaceFactory extends Object
global MotionGestureReceiveInterfaceFactory__sinit = 0:i64
# jsig MotionGestureReceiveInterfaceFactory__clinit -> i64
fn MotionGestureReceiveInterfaceFactory__clinit ()
    returning i64
    if ((deref MotionGestureReceiveInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    MotionGestureReceiveInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionGestureReceiveInterfaceFactory__initFields i64 -> i64
fn MotionGestureReceiveInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionGestureReceiveInterfaceFactory__init_0 i64 -> i64
fn MotionGestureReceiveInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MotionGestureReceiveInterfaceFactory__initFields this)
# jsig MotionGestureReceiveInterfaceFactory__new_0 -> i64
fn MotionGestureReceiveInterfaceFactory__new_0 ()
    returning i64
    (MotionGestureReceiveInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureReceiveInterfaceFactory) (deref jsize_MotionGestureReceiveInterfaceFactory))
    (MotionGestureReceiveInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureReceiveInterfaceFactory__s_getInstance_0 -> i64
fn MotionGestureReceiveInterfaceFactory__s_getInstance_0 ()
    returning i64
    (MotionGestureReceiveInterfaceFactory__clinit)
    local l_configuration : i64 = (MotionGestureConfigurationFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isExecutingActionsAllowed_0 (deref l_configuration))))
        return (NullCompleteMotionGestureReceiver__new_0)
    else
        return (ResolveCompleteMotionGestureListener__new_0)


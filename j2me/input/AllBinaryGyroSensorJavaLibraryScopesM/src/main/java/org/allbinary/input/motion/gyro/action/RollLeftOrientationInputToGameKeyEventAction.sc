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
# jpackage org.allbinary.input.motion.gyro.action
# jclass RollLeftOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global RollLeftOrientationInputToGameKeyEventAction__sinit = 0:i64
global RollLeftOrientationInputToGameKeyEventAction__sv_instance = 0:i64
# jsig RollLeftOrientationInputToGameKeyEventAction__sget_instance -> i64
fn RollLeftOrientationInputToGameKeyEventAction__sget_instance ()
    returning i64
    (RollLeftOrientationInputToGameKeyEventAction__clinit)
    return (deref RollLeftOrientationInputToGameKeyEventAction__sv_instance)
# jsig RollLeftOrientationInputToGameKeyEventAction__sset_instance i64 -> i64
fn RollLeftOrientationInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (RollLeftOrientationInputToGameKeyEventAction__clinit)
    RollLeftOrientationInputToGameKeyEventAction__sv_instance = v
    return v
# jsig RollLeftOrientationInputToGameKeyEventAction__clinit -> i64
fn RollLeftOrientationInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref RollLeftOrientationInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    RollLeftOrientationInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    RollLeftOrientationInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RollLeftOrientationInputToGameKeyEventAction__initFields i64 -> i64
fn RollLeftOrientationInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RollLeftOrientationInputToGameKeyEventAction__s_getInstance_0 -> i64
fn RollLeftOrientationInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (RollLeftOrientationInputToGameKeyEventAction__clinit)
    if (jt (jb ((RollLeftOrientationInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RollLeftOrientationInputToGameKeyEventAction__sset_instance (RollLeftOrientationInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RollLeftOrientationInputToGameKeyEventAction__sget_instance)
# jsig RollLeftOrientationInputToGameKeyEventAction__init_0 i64 -> i64
fn RollLeftOrientationInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Roll Left Action") (jgetf_ROLL_LEFT (OrientationMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RollLeftOrientationInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig RollLeftOrientationInputToGameKeyEventAction__new_0 -> i64
fn RollLeftOrientationInputToGameKeyEventAction__new_0 ()
    returning i64
    (RollLeftOrientationInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_RollLeftOrientationInputToGameKeyEventAction) (deref jsize_RollLeftOrientationInputToGameKeyEventAction))
    (RollLeftOrientationInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


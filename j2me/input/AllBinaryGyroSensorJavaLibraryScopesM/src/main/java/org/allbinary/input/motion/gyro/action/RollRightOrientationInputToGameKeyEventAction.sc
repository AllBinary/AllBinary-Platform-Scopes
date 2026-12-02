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
# jclass RollRightOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global RollRightOrientationInputToGameKeyEventAction__sinit = 0:i64
global RollRightOrientationInputToGameKeyEventAction__sv_instance = 0:i64
# jsig RollRightOrientationInputToGameKeyEventAction__sget_instance -> i64
fn RollRightOrientationInputToGameKeyEventAction__sget_instance ()
    returning i64
    (RollRightOrientationInputToGameKeyEventAction__clinit)
    return (deref RollRightOrientationInputToGameKeyEventAction__sv_instance)
# jsig RollRightOrientationInputToGameKeyEventAction__sset_instance i64 -> i64
fn RollRightOrientationInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (RollRightOrientationInputToGameKeyEventAction__clinit)
    RollRightOrientationInputToGameKeyEventAction__sv_instance = v
    return v
# jsig RollRightOrientationInputToGameKeyEventAction__clinit -> i64
fn RollRightOrientationInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref RollRightOrientationInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    RollRightOrientationInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    RollRightOrientationInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RollRightOrientationInputToGameKeyEventAction__initFields i64 -> i64
fn RollRightOrientationInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RollRightOrientationInputToGameKeyEventAction__s_getInstance_0 -> i64
fn RollRightOrientationInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (RollRightOrientationInputToGameKeyEventAction__clinit)
    if (jt (jb ((RollRightOrientationInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RollRightOrientationInputToGameKeyEventAction__sset_instance (RollRightOrientationInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RollRightOrientationInputToGameKeyEventAction__sget_instance)
# jsig RollRightOrientationInputToGameKeyEventAction__init_0 i64 -> i64
fn RollRightOrientationInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Roll Right Action") (jgetf_ROLL_RIGHT (OrientationMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RollRightOrientationInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig RollRightOrientationInputToGameKeyEventAction__new_0 -> i64
fn RollRightOrientationInputToGameKeyEventAction__new_0 ()
    returning i64
    (RollRightOrientationInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_RollRightOrientationInputToGameKeyEventAction) (deref jsize_RollRightOrientationInputToGameKeyEventAction))
    (RollRightOrientationInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


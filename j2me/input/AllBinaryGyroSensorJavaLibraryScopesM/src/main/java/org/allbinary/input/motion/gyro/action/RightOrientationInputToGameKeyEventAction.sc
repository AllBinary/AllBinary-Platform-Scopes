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
# jclass RightOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global RightOrientationInputToGameKeyEventAction__sinit = 0:i64
global RightOrientationInputToGameKeyEventAction__sv_instance = 0:i64
# jsig RightOrientationInputToGameKeyEventAction__sget_instance -> i64
fn RightOrientationInputToGameKeyEventAction__sget_instance ()
    returning i64
    (RightOrientationInputToGameKeyEventAction__clinit)
    return (deref RightOrientationInputToGameKeyEventAction__sv_instance)
# jsig RightOrientationInputToGameKeyEventAction__sset_instance i64 -> i64
fn RightOrientationInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (RightOrientationInputToGameKeyEventAction__clinit)
    RightOrientationInputToGameKeyEventAction__sv_instance = v
    return v
# jsig RightOrientationInputToGameKeyEventAction__clinit -> i64
fn RightOrientationInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref RightOrientationInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    RightOrientationInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    RightOrientationInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RightOrientationInputToGameKeyEventAction__initFields i64 -> i64
fn RightOrientationInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RightOrientationInputToGameKeyEventAction__s_getInstance_0 -> i64
fn RightOrientationInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (RightOrientationInputToGameKeyEventAction__clinit)
    if (jt (jb ((RightOrientationInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RightOrientationInputToGameKeyEventAction__sset_instance (RightOrientationInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RightOrientationInputToGameKeyEventAction__sget_instance)
# jsig RightOrientationInputToGameKeyEventAction__init_0 i64 -> i64
fn RightOrientationInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Right Action") (jgetf_RIGHT (OrientationMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RightOrientationInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig RightOrientationInputToGameKeyEventAction__new_0 -> i64
fn RightOrientationInputToGameKeyEventAction__new_0 ()
    returning i64
    (RightOrientationInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_RightOrientationInputToGameKeyEventAction) (deref jsize_RightOrientationInputToGameKeyEventAction))
    (RightOrientationInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


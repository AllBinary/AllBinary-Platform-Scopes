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
# jpackage org.allbinary.input.motion.touch.action
# jclass RightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global RightTouchInputToGameKeyEventAction__sinit = 0:i64
global RightTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig RightTouchInputToGameKeyEventAction__sget_instance -> i64
fn RightTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (RightTouchInputToGameKeyEventAction__clinit)
    return (deref RightTouchInputToGameKeyEventAction__sv_instance)
# jsig RightTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn RightTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (RightTouchInputToGameKeyEventAction__clinit)
    RightTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig RightTouchInputToGameKeyEventAction__clinit -> i64
fn RightTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref RightTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    RightTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    RightTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RightTouchInputToGameKeyEventAction__initFields i64 -> i64
fn RightTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RightTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn RightTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (RightTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((RightTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RightTouchInputToGameKeyEventAction__sset_instance (RightTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RightTouchInputToGameKeyEventAction__sget_instance)
# jsig RightTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn RightTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Right Action") (jgetf_RIGHT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RightTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig RightTouchInputToGameKeyEventAction__new_0 -> i64
fn RightTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (RightTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_RightTouchInputToGameKeyEventAction) (deref jsize_RightTouchInputToGameKeyEventAction))
    (RightTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


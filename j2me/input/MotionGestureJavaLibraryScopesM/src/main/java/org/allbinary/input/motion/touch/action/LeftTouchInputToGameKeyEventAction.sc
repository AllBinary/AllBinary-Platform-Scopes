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
# jclass LeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global LeftTouchInputToGameKeyEventAction__sinit = 0:i64
global LeftTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig LeftTouchInputToGameKeyEventAction__sget_instance -> i64
fn LeftTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (LeftTouchInputToGameKeyEventAction__clinit)
    return (deref LeftTouchInputToGameKeyEventAction__sv_instance)
# jsig LeftTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn LeftTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (LeftTouchInputToGameKeyEventAction__clinit)
    LeftTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig LeftTouchInputToGameKeyEventAction__clinit -> i64
fn LeftTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref LeftTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    LeftTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    LeftTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig LeftTouchInputToGameKeyEventAction__initFields i64 -> i64
fn LeftTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LeftTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn LeftTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (LeftTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((LeftTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (LeftTouchInputToGameKeyEventAction__sset_instance (LeftTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (LeftTouchInputToGameKeyEventAction__sget_instance)
# jsig LeftTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn LeftTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Left Action") (jgetf_LEFT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LeftTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig LeftTouchInputToGameKeyEventAction__new_0 -> i64
fn LeftTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (LeftTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_LeftTouchInputToGameKeyEventAction) (deref jsize_LeftTouchInputToGameKeyEventAction))
    (LeftTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jclass UpTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global UpTouchInputToGameKeyEventAction__sinit = 0:i64
global UpTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig UpTouchInputToGameKeyEventAction__sget_instance -> i64
fn UpTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (UpTouchInputToGameKeyEventAction__clinit)
    return (deref UpTouchInputToGameKeyEventAction__sv_instance)
# jsig UpTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn UpTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (UpTouchInputToGameKeyEventAction__clinit)
    UpTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig UpTouchInputToGameKeyEventAction__clinit -> i64
fn UpTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref UpTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    UpTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    UpTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig UpTouchInputToGameKeyEventAction__initFields i64 -> i64
fn UpTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UpTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn UpTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (UpTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((UpTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (UpTouchInputToGameKeyEventAction__sset_instance (UpTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (UpTouchInputToGameKeyEventAction__sget_instance)
# jsig UpTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn UpTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Up Action") (jgetf_UP (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig UpTouchInputToGameKeyEventAction__new_0 -> i64
fn UpTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (UpTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_UpTouchInputToGameKeyEventAction) (deref jsize_UpTouchInputToGameKeyEventAction))
    (UpTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


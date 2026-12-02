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
# jclass DownTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DownTouchInputToGameKeyEventAction__sinit = 0:i64
global DownTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DownTouchInputToGameKeyEventAction__sget_instance -> i64
fn DownTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DownTouchInputToGameKeyEventAction__clinit)
    return (deref DownTouchInputToGameKeyEventAction__sv_instance)
# jsig DownTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn DownTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DownTouchInputToGameKeyEventAction__clinit)
    DownTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DownTouchInputToGameKeyEventAction__clinit -> i64
fn DownTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DownTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DownTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DownTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DownTouchInputToGameKeyEventAction__initFields i64 -> i64
fn DownTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DownTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DownTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((DownTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DownTouchInputToGameKeyEventAction__sset_instance (DownTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DownTouchInputToGameKeyEventAction__sget_instance)
# jsig DownTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn DownTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Down Action") (jgetf_DOWN (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DownTouchInputToGameKeyEventAction__new_0 -> i64
fn DownTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (DownTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DownTouchInputToGameKeyEventAction) (deref jsize_DownTouchInputToGameKeyEventAction))
    (DownTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


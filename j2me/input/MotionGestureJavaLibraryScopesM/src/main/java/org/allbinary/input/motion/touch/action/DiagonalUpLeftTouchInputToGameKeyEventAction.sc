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
# jclass DiagonalUpLeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DiagonalUpLeftTouchInputToGameKeyEventAction__sinit = 0:i64
global DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DiagonalUpLeftTouchInputToGameKeyEventAction__clinit)
    return (deref DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance)
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DiagonalUpLeftTouchInputToGameKeyEventAction__clinit)
    DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__clinit -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DiagonalUpLeftTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DiagonalUpLeftTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__initFields i64 -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DiagonalUpLeftTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DiagonalUpLeftTouchInputToGameKeyEventAction__sset_instance (DiagonalUpLeftTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance)
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Diagonal Up Left Action") (jgetf_DIAGONAL_UP_LEFT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiagonalUpLeftTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DiagonalUpLeftTouchInputToGameKeyEventAction__new_0 -> i64
fn DiagonalUpLeftTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (DiagonalUpLeftTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DiagonalUpLeftTouchInputToGameKeyEventAction) (deref jsize_DiagonalUpLeftTouchInputToGameKeyEventAction))
    (DiagonalUpLeftTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


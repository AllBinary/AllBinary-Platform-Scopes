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
# jclass DiagonalUpRightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DiagonalUpRightTouchInputToGameKeyEventAction__sinit = 0:i64
global DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DiagonalUpRightTouchInputToGameKeyEventAction__clinit)
    return (deref DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance)
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DiagonalUpRightTouchInputToGameKeyEventAction__clinit)
    DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__clinit -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DiagonalUpRightTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DiagonalUpRightTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__initFields i64 -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DiagonalUpRightTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DiagonalUpRightTouchInputToGameKeyEventAction__sset_instance (DiagonalUpRightTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance)
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Diagonal Up Right Action") (jgetf_DIAGONAL_UP_RIGHT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiagonalUpRightTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DiagonalUpRightTouchInputToGameKeyEventAction__new_0 -> i64
fn DiagonalUpRightTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (DiagonalUpRightTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DiagonalUpRightTouchInputToGameKeyEventAction) (deref jsize_DiagonalUpRightTouchInputToGameKeyEventAction))
    (DiagonalUpRightTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


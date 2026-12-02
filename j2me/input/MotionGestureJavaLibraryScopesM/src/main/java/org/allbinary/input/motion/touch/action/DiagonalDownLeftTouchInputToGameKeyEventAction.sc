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
# jclass DiagonalDownLeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DiagonalDownLeftTouchInputToGameKeyEventAction__sinit = 0:i64
global DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DiagonalDownLeftTouchInputToGameKeyEventAction__clinit)
    return (deref DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance)
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DiagonalDownLeftTouchInputToGameKeyEventAction__clinit)
    DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__clinit -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DiagonalDownLeftTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DiagonalDownLeftTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__initFields i64 -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DiagonalDownLeftTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DiagonalDownLeftTouchInputToGameKeyEventAction__sset_instance (DiagonalDownLeftTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance)
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Diagonal Down Left Action") (jgetf_DIAGONAL_DOWN_LEFT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiagonalDownLeftTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DiagonalDownLeftTouchInputToGameKeyEventAction__new_0 -> i64
fn DiagonalDownLeftTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (DiagonalDownLeftTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DiagonalDownLeftTouchInputToGameKeyEventAction) (deref jsize_DiagonalDownLeftTouchInputToGameKeyEventAction))
    (DiagonalDownLeftTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


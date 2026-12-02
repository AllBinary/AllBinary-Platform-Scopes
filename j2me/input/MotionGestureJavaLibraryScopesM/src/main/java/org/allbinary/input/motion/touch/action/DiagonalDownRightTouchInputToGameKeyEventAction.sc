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
# jclass DiagonalDownRightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DiagonalDownRightTouchInputToGameKeyEventAction__sinit = 0:i64
global DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DiagonalDownRightTouchInputToGameKeyEventAction__clinit)
    return (deref DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance)
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DiagonalDownRightTouchInputToGameKeyEventAction__clinit)
    DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__clinit -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DiagonalDownRightTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DiagonalDownRightTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__initFields i64 -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DiagonalDownRightTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DiagonalDownRightTouchInputToGameKeyEventAction__sset_instance (DiagonalDownRightTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance)
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Diagonal Down Right Action") (jgetf_DIAGONAL_DOWN_RIGHT (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiagonalDownRightTouchInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DiagonalDownRightTouchInputToGameKeyEventAction__new_0 -> i64
fn DiagonalDownRightTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (DiagonalDownRightTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DiagonalDownRightTouchInputToGameKeyEventAction) (deref jsize_DiagonalDownRightTouchInputToGameKeyEventAction))
    (DiagonalDownRightTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


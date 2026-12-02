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
# jpackage org.allbinary.input.motion
# jclass CompleteMotionGestureInputToGameMotionGestureInput extends Object
# jfield CompleteMotionGestureInputToGameMotionGestureInput logUtil
global CompleteMotionGestureInputToGameMotionGestureInput__sinit = 0:i64
global CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = 0:i64
# jsig CompleteMotionGestureInputToGameMotionGestureInput__sget_instance -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__sget_instance ()
    returning i64
    (CompleteMotionGestureInputToGameMotionGestureInput__clinit)
    return (deref CompleteMotionGestureInputToGameMotionGestureInput__sv_instance)
# jsig CompleteMotionGestureInputToGameMotionGestureInput__sset_instance i64 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__sset_instance (v)
    returning i64
    let v = (jI v)
    (CompleteMotionGestureInputToGameMotionGestureInput__clinit)
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = v
    return v
# jsig CompleteMotionGestureInputToGameMotionGestureInput__clinit -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__clinit ()
    returning i64
    if ((deref CompleteMotionGestureInputToGameMotionGestureInput__sinit) != 0:i64)
        return 0:i64
    CompleteMotionGestureInputToGameMotionGestureInput__sinit = 1:i64
    (Object__clinit)
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = (CompleteMotionGestureInputToGameMotionGestureInput__new_0)
    return 0:i64
# jsig CompleteMotionGestureInputToGameMotionGestureInput__initFields i64 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__initFields (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputToGameMotionGestureInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputToGameMotionGestureInput__init_0 i64 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CompleteMotionGestureInputToGameMotionGestureInput__initFields this)
# jsig CompleteMotionGestureInputToGameMotionGestureInput__new_0 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__new_0 ()
    returning i64
    (CompleteMotionGestureInputToGameMotionGestureInput__clinit)
    local this : i64 = (jnew (deref jcid_CompleteMotionGestureInputToGameMotionGestureInput) (deref jsize_CompleteMotionGestureInputToGameMotionGestureInput))
    (CompleteMotionGestureInputToGameMotionGestureInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0 ()
    returning i64
    (CompleteMotionGestureInputToGameMotionGestureInput__clinit)
    return (CompleteMotionGestureInputToGameMotionGestureInput__sget_instance)
# jsig CompleteMotionGestureInputToGameMotionGestureInput__m_init_0 i64 -> i64
fn CompleteMotionGestureInputToGameMotionGestureInput__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (PreLogUtil__s_put_3__hSOS (jr_str "Compound Motion Gestures") this (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        local l_motionGestureConfiguration : i64 = (MotionGestureConfigurationFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_DIAGONAL_DOWN_LEFT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (DiagonalDownLeftTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_DIAGONAL_DOWN_RIGHT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (DiagonalDownRightTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_DIAGONAL_UP_LEFT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (DiagonalUpLeftTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_DIAGONAL_UP_RIGHT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (DiagonalUpRightTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_LEFT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (LeftTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_RIGHT (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (RightTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_DOWN (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (DownTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_UP (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (UpTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_list) (jgetf_RELEASED (deref l_touchMotionGestureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addMotionGestureAction_2__hOU (deref l_motionGestureConfiguration) (deref l_list) (ReleaseTouchInputToGameKeyEventAction__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CompleteMotionGestureInputToGameMotionGestureInput__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


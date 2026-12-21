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
# jpackage org.allbinary.game.input
# jclass CompleteMotionGestureInputEvent extends AllBinaryEventObject implements CompleteMotionGestureInputInterface
# jfield CompleteMotionGestureInputEvent logUtil name motionGestureInput
global CompleteMotionGestureInputEvent__sinit = 0:i64
# jsig CompleteMotionGestureInputEvent__clinit -> i64
fn CompleteMotionGestureInputEvent__clinit ()
    returning i64
    if ((deref CompleteMotionGestureInputEvent__sinit) != 0:i64)
        return 0:i64
    CompleteMotionGestureInputEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig CompleteMotionGestureInputEvent__initFields i64 -> i64
fn CompleteMotionGestureInputEvent__initFields (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputEvent__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompleteMotionGestureInputEvent__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompleteMotionGestureInputEvent__uset_motionGestureInput this (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputEvent__init_2 i64 i64 i64 -> i64
fn CompleteMotionGestureInputEvent__init_2 (this p_name p_motionGestureInput)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_motionGestureInput = (jI p_motionGestureInput)
    local l_name : i64 = p_name
    local l_motionGestureInput : i64 = p_motionGestureInput
    (AllBinaryEventObject__init_1 this (deref l_motionGestureInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompleteMotionGestureInputEvent__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_setMotionGestureInput_1__hO__xMotionGestureInput this (deref l_motionGestureInput))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (CompleteMotionGestureInputEvent__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "InputToGameKeyEventAction") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputEvent__new_2 i64 i64 -> i64
fn CompleteMotionGestureInputEvent__new_2 (p_name p_motionGestureInput)
    returning i64
    let p_name = (jI p_name)
    let p_motionGestureInput = (jI p_motionGestureInput)
    (CompleteMotionGestureInputEvent__clinit)
    local this : i64 = (jnew (deref jcid_CompleteMotionGestureInputEvent) (deref jsize_CompleteMotionGestureInputEvent))
    (CompleteMotionGestureInputEvent__init_2 (deref this) p_name p_motionGestureInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompleteMotionGestureInputEvent__m_setName_1__pS i64 i64 -> i64
fn CompleteMotionGestureInputEvent__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (CompleteMotionGestureInputEvent__uset_name this (deref l_name))
    return 0:i64
# jsig CompleteMotionGestureInputEvent__m_getName_0 i64 -> i64
fn CompleteMotionGestureInputEvent__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (CompleteMotionGestureInputEvent__uget_name this)
# jsig CompleteMotionGestureInputEvent__m_setMotionGestureInput_1__pO__xMotionGestureInput i64 i64 -> i64
fn CompleteMotionGestureInputEvent__m_setMotionGestureInput_1__pO__xMotionGestureInput (this p_motionGestureInput)
    returning i64
    let this = (jI this)
    let p_motionGestureInput = (jI p_motionGestureInput)
    local l_motionGestureInput : i64 = p_motionGestureInput
    (CompleteMotionGestureInputEvent__uset_motionGestureInput this (deref l_motionGestureInput))
    return 0:i64
# jsig CompleteMotionGestureInputEvent__m_getMotionGestureInput_0 i64 -> i64
fn CompleteMotionGestureInputEvent__m_getMotionGestureInput_0 (this)
    returning i64
    let this = (jI this)
    return (CompleteMotionGestureInputEvent__uget_motionGestureInput this)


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
# jpackage org.allbinary.game.input.motion.action
# jclass GameKeyCompleteMotionGestureInputEvent extends CompleteMotionGestureInputEvent implements GameKeyEventSourceInterface
# jfield GameKeyCompleteMotionGestureInputEvent gameKeyEventFactory SOURCE_ID gameKey gameKeyEvent inputToGameKeyMapping
global GameKeyCompleteMotionGestureInputEvent__sinit = 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__clinit -> i64
fn GameKeyCompleteMotionGestureInputEvent__clinit ()
    returning i64
    if ((deref GameKeyCompleteMotionGestureInputEvent__sinit) != 0:i64)
        return 0:i64
    GameKeyCompleteMotionGestureInputEvent__sinit = 1:i64
    (CompleteMotionGestureInputEvent__clinit)
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__initFields i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyCompleteMotionGestureInputEvent__uset_SOURCE_ID this (jgetf_MOTION_GESTURE_SOURCE_ID (GameKeyCompleteMotionGestureInputEvent__uget_gameKeyEventFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyCompleteMotionGestureInputEvent__uset_gameKey this (GameKey__sget_NULL_GAME_KEY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyCompleteMotionGestureInputEvent__uset_gameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__init_3 i64 i64 i64 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__init_3 (this p_name p_motionGestureInput p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_motionGestureInput = (jI p_motionGestureInput)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_name : i64 = p_name
    local l_motionGestureInput : i64 = p_motionGestureInput
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    (CompleteMotionGestureInputEvent__init_2 this (deref l_name) (deref l_motionGestureInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyCompleteMotionGestureInputEvent__initFields this)
    (GameKeyCompleteMotionGestureInputEvent__uset_inputToGameKeyMapping this (deref l_inputToGameKeyMapping))
    (jm_add_1__hO (GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__new_3 i64 i64 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__new_3 (p_name p_motionGestureInput p_inputToGameKeyMapping)
    returning i64
    let p_name = (jI p_name)
    let p_motionGestureInput = (jI p_motionGestureInput)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyCompleteMotionGestureInputEvent) (deref jsize_GameKeyCompleteMotionGestureInputEvent))
    (GameKeyCompleteMotionGestureInputEvent__init_3 (deref this) p_name p_motionGestureInput p_inputToGameKeyMapping)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyCompleteMotionGestureInputEvent__m_getSourceId_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyCompleteMotionGestureInputEvent__uget_SOURCE_ID this)
# jsig GameKeyCompleteMotionGestureInputEvent__m_update_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setGameKey_1__hU this (jm_getInstance_1__hI (GameKeyCompleteMotionGestureInputEvent__uget_inputToGameKeyMapping this) (jm_getId_0 (jm_getMotionGestureInput_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameKeyEvent_1__hU this (jm_getInstanceForInput_2__hOO (GameKeyCompleteMotionGestureInputEvent__uget_gameKeyEventFactory this) this (jm_getGameKey_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameKeyCompleteMotionGestureInputEvent__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_UPDATE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__m_setGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_setGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (GameKeyCompleteMotionGestureInputEvent__uset_gameKeyEvent this (deref l_gameKeyEvent))
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__m_getGameKeyEvent_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_getGameKeyEvent_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyCompleteMotionGestureInputEvent__uget_gameKeyEvent this)
# jsig GameKeyCompleteMotionGestureInputEvent__m_setGameKey_1__pO__xGameKey i64 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_setGameKey_1__pO__xGameKey (this p_gameKey)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    local l_gameKey : i64 = p_gameKey
    (GameKeyCompleteMotionGestureInputEvent__uset_gameKey this (deref l_gameKey))
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__m_getGameKey_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_getGameKey_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyCompleteMotionGestureInputEvent__uget_gameKey this)


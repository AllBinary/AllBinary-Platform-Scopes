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
# jfield GameKeyCompleteMotionGestureInputEvent gameKey gameKeyEvent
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
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEvent__m_update_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEvent__m_update_0 (this)
    returning i64
    let this = (jI this)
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


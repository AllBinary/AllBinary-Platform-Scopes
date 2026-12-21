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
# jclass PlayerGameInput extends GameInput implements GameKeyEventListenerInterface
# jfield PlayerGameInput gameInputStrings playerInputId
global PlayerGameInput__sinit = 0:i64
# jsig PlayerGameInput__clinit -> i64
fn PlayerGameInput__clinit ()
    returning i64
    if ((deref PlayerGameInput__sinit) != 0:i64)
        return 0:i64
    PlayerGameInput__sinit = 1:i64
    (GameInput__clinit)
    return 0:i64
# jsig PlayerGameInput__initFields i64 -> i64
fn PlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerGameInput__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__init_3 i64 i64 i64 i64 -> i64
fn PlayerGameInput__init_3 (this p_gameKeyEventList p_removalGameKeyEventList p_playerInputId)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_removalGameKeyEventList = (jI p_removalGameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_removalGameKeyEventList : i64 = p_removalGameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    (GameInput__init_2 this (deref l_gameKeyEventList) (deref l_removalGameKeyEventList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameInput__initFields this)
    (PlayerGameInput__uset_playerInputId this (deref l_playerInputId))
    return 0:i64
# jsig PlayerGameInput__new_3 i64 i64 i64 -> i64
fn PlayerGameInput__new_3 (p_gameKeyEventList p_removalGameKeyEventList p_playerInputId)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_removalGameKeyEventList = (jI p_removalGameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    (PlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_PlayerGameInput) (deref jsize_PlayerGameInput))
    (PlayerGameInput__init_3 (deref this) p_gameKeyEventList p_removalGameKeyEventList p_playerInputId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerGameInput__m_onPressGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn PlayerGameInput__m_onPressGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_add_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addForRemoval_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_onDownGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn PlayerGameInput__m_onDownGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_add_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_onDownKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn PlayerGameInput__m_onDownKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_add_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addForRemoval_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_onDownKey_1__pO__xInteger i64 i64 -> i64
fn PlayerGameInput__m_onDownKey_1__pO__xInteger (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_0 (deref l_gameKeyEvent)))) this (jgetf_ON_DOWN_GAME_KEY (PlayerGameInput__uget_gameInputStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_onUpGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn PlayerGameInput__m_onUpGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_addForRemoval_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_onUpKeyEvent_1__pO__xInteger i64 i64 -> i64
fn PlayerGameInput__m_onUpKeyEvent_1__pO__xInteger (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig PlayerGameInput__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn PlayerGameInput__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInput__m_getPlayerInputId_0 i64 -> i64
fn PlayerGameInput__m_getPlayerInputId_0 (this)
    returning i64
    let this = (jI this)
    return (PlayerGameInput__uget_playerInputId this)


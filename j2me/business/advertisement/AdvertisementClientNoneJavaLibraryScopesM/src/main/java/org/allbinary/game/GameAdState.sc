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
# jpackage org.allbinary.game
# jclass GameAdState extends GameAdStateBase implements VirtualKeyboardEventListenerInterface
global GameAdState__sinit = 0:i64
# jsig GameAdState__clinit -> i64
fn GameAdState__clinit ()
    returning i64
    if ((deref GameAdState__sinit) != 0:i64)
        return 0:i64
    GameAdState__sinit = 1:i64
    (GameAdStateBase__clinit)
    return 0:i64
# jsig GameAdState__initFields i64 -> i64
fn GameAdState__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdState__init_1 i64 i64 -> i64
fn GameAdState__init_1 (this p_adConfiguration)
    returning i64
    let this = (jI this)
    let p_adConfiguration = (jI p_adConfiguration)
    local l_adConfiguration : i64 = p_adConfiguration
    (GameAdStateBase__init_1 this (deref l_adConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameAdState__initFields this)
    (jm_addListenerInterface_1__hO (VirtualKeyboardEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameAdState__new_1 i64 -> i64
fn GameAdState__new_1 (p_adConfiguration)
    returning i64
    let p_adConfiguration = (jI p_adConfiguration)
    (GameAdState__clinit)
    local this : i64 = (jnew (deref jcid_GameAdState) (deref jsize_GameAdState))
    (GameAdState__init_1 (deref this) p_adConfiguration)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameAdState__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent i64 i64 -> i64
fn GameAdState__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent (this p_virtualKeyboardEvent)
    returning i64
    let this = (jI this)
    let p_virtualKeyboardEvent = (jI p_virtualKeyboardEvent)
    local l_virtualKeyboardEvent : i64 = p_virtualKeyboardEvent
    return 0:i64
# jsig GameAdState__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameAdState__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (GameAdStateBase__m_onEvent_1__hO__xAllBinaryEventObject this (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


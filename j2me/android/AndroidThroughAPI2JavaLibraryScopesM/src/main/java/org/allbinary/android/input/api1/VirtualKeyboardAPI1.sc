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
# jpackage org.allbinary.android.input.api1
# jclass VirtualKeyboardAPI1 extends VirtualKeyboard implements VirtualKeyboardEventListenerInterface
global VirtualKeyboardAPI1__sinit = 0:i64
global VirtualKeyboardAPI1__sv_MIN_API = 0:i64
# jsig VirtualKeyboardAPI1__sget_MIN_API -> i64
fn VirtualKeyboardAPI1__sget_MIN_API ()
    returning i64
    (VirtualKeyboardAPI1__clinit)
    return (deref VirtualKeyboardAPI1__sv_MIN_API)
# jsig VirtualKeyboardAPI1__sset_MIN_API i64 -> i64
fn VirtualKeyboardAPI1__sset_MIN_API (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardAPI1__clinit)
    VirtualKeyboardAPI1__sv_MIN_API = v
    return v
global VirtualKeyboardAPI1__sv_MAX_API = 0:i64
# jsig VirtualKeyboardAPI1__sget_MAX_API -> i64
fn VirtualKeyboardAPI1__sget_MAX_API ()
    returning i64
    (VirtualKeyboardAPI1__clinit)
    return (deref VirtualKeyboardAPI1__sv_MAX_API)
# jsig VirtualKeyboardAPI1__sset_MAX_API i64 -> i64
fn VirtualKeyboardAPI1__sset_MAX_API (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardAPI1__clinit)
    VirtualKeyboardAPI1__sv_MAX_API = v
    return v
# jsig VirtualKeyboardAPI1__clinit -> i64
fn VirtualKeyboardAPI1__clinit ()
    returning i64
    if ((deref VirtualKeyboardAPI1__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboardAPI1__sinit = 1:i64
    (VirtualKeyboard__clinit)
    VirtualKeyboardAPI1__sv_MIN_API = 1:i64
    VirtualKeyboardAPI1__sv_MAX_API = 2:i64
    return 0:i64
# jsig VirtualKeyboardAPI1__initFields i64 -> i64
fn VirtualKeyboardAPI1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboardAPI1__init_1 i64 i64 -> i64
fn VirtualKeyboardAPI1__init_1 (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (VirtualKeyboard__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardAPI1__initFields this)
    return 0:i64
# jsig VirtualKeyboardAPI1__new_1 i64 -> i64
fn VirtualKeyboardAPI1__new_1 (p_activity)
    returning i64
    let p_activity = (jI p_activity)
    (VirtualKeyboardAPI1__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboardAPI1) (deref jsize_VirtualKeyboardAPI1))
    (VirtualKeyboardAPI1__init_1 (deref this) p_activity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VirtualKeyboardAPI1__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent i64 i64 -> i64
fn VirtualKeyboardAPI1__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent (this p_virtualKeyboardEvent)
    returning i64
    let this = (jI this)
    let p_virtualKeyboardEvent = (jI p_virtualKeyboardEvent)
    local l_virtualKeyboardEvent : i64 = p_virtualKeyboardEvent
    (VirtualKeyboard__m_onVirtualKeyboardEvent_1__hO__xVirtualKeyboardEvent this (deref l_virtualKeyboardEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardAPI1__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn VirtualKeyboardAPI1__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (VirtualKeyboard__m_onEvent_1__hO__xAllBinaryEventObject this (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


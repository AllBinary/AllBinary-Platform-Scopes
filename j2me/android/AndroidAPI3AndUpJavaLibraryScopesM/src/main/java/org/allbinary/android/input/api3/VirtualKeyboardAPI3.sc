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
# jpackage org.allbinary.android.input.api3
# jclass VirtualKeyboardAPI3 extends VirtualKeyboard implements VirtualKeyboardEventListenerInterface
# jfield VirtualKeyboardAPI3 virtualKeyboard activity showVirtualKeyboardRunnable hideVirtualKeyboardRunnable
global VirtualKeyboardAPI3__sinit = 0:i64
global VirtualKeyboardAPI3__sv_MAX_API = 0:i64
# jsig VirtualKeyboardAPI3__sget_MAX_API -> i64
fn VirtualKeyboardAPI3__sget_MAX_API ()
    returning i64
    (VirtualKeyboardAPI3__clinit)
    return (deref VirtualKeyboardAPI3__sv_MAX_API)
# jsig VirtualKeyboardAPI3__sset_MAX_API i64 -> i64
fn VirtualKeyboardAPI3__sset_MAX_API (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardAPI3__clinit)
    VirtualKeyboardAPI3__sv_MAX_API = v
    return v
global VirtualKeyboardAPI3__sv_MIN_API = 0:i64
# jsig VirtualKeyboardAPI3__sget_MIN_API -> i64
fn VirtualKeyboardAPI3__sget_MIN_API ()
    returning i64
    (VirtualKeyboardAPI3__clinit)
    return (deref VirtualKeyboardAPI3__sv_MIN_API)
# jsig VirtualKeyboardAPI3__sset_MIN_API i64 -> i64
fn VirtualKeyboardAPI3__sset_MIN_API (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardAPI3__clinit)
    VirtualKeyboardAPI3__sv_MIN_API = v
    return v
# jsig VirtualKeyboardAPI3__clinit -> i64
fn VirtualKeyboardAPI3__clinit ()
    returning i64
    if ((deref VirtualKeyboardAPI3__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboardAPI3__sinit = 1:i64
    (VirtualKeyboard__clinit)
    VirtualKeyboardAPI3__sv_MAX_API = (Integer__sget_MAX_VALUE)
    VirtualKeyboardAPI3__sv_MIN_API = 3:i64
    return 0:i64
# jsig VirtualKeyboardAPI3__initFields i64 -> i64
fn VirtualKeyboardAPI3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboardAPI3__init_1 i64 i64 -> i64
fn VirtualKeyboardAPI3__init_1 (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (VirtualKeyboard__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardAPI3__initFields this)
    (VirtualKeyboardAPI3__uset_activity this (deref l_activity))
    (VirtualKeyboardAPI3__uset_showVirtualKeyboardRunnable this (ShowVirtualKeyboardRunnable__new_1 (VirtualKeyboardAPI3__uget_activity this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardAPI3__uset_hideVirtualKeyboardRunnable this (HideVirtualKeyboardRunnable__new_1 (VirtualKeyboardAPI3__uget_activity this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_virtualKeyboardEventHandler : i64 = (VirtualKeyboardEventHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (deref l_virtualKeyboardEventHandler))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (deref l_virtualKeyboardEventHandler) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardAPI3__new_1 i64 -> i64
fn VirtualKeyboardAPI3__new_1 (p_activity)
    returning i64
    let p_activity = (jI p_activity)
    (VirtualKeyboardAPI3__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboardAPI3) (deref jsize_VirtualKeyboardAPI3))
    (VirtualKeyboardAPI3__init_1 (deref this) p_activity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VirtualKeyboardAPI3__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn VirtualKeyboardAPI3__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardAPI3__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent i64 i64 -> i64
fn VirtualKeyboardAPI3__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent (this p_virtualKeyboardEvent)
    returning i64
    let this = (jI this)
    let p_virtualKeyboardEvent = (jI p_virtualKeyboardEvent)
    local l_virtualKeyboardEvent : i64 = p_virtualKeyboardEvent
    local l_isShow : i64 = (jm_getSource_0 (deref l_virtualKeyboardEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_booleanValue_0 (deref l_isShow)))
        (jm_showVirtualKeyboard_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_hideVirtualKeyboard_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VirtualKeyboardAPI3__m_forceHide_0 i64 -> i64
fn VirtualKeyboardAPI3__m_forceHide_0 (this)
    returning i64
    let this = (jI this)
    (jm_hideVirtualKeyboard_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardAPI3__m_hide_0 i64 -> i64
fn VirtualKeyboardAPI3__m_hide_0 (this)
    returning i64
    let this = (jI this)
    if (jt (VirtualKeyboardAPI3__uget_virtualKeyboard this))
        (jm_forceHide_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VirtualKeyboardAPI3__m_showVirtualKeyboard_0 i64 -> i64
fn VirtualKeyboardAPI3__m_showVirtualKeyboard_0 (this)
    returning i64
    let this = (jI this)
    (jm_runOnUiThread_1__hO (VirtualKeyboardAPI3__uget_activity this) (VirtualKeyboardAPI3__uget_showVirtualKeyboardRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardAPI3__uset_virtualKeyboard this 1:i64)
    return 0:i64
# jsig VirtualKeyboardAPI3__m_hideVirtualKeyboard_0 i64 -> i64
fn VirtualKeyboardAPI3__m_hideVirtualKeyboard_0 (this)
    returning i64
    let this = (jI this)
    (jm_runOnUiThread_1__hO (VirtualKeyboardAPI3__uget_activity this) (VirtualKeyboardAPI3__uget_hideVirtualKeyboardRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardAPI3__uset_virtualKeyboard this 0:i64)
    return 0:i64


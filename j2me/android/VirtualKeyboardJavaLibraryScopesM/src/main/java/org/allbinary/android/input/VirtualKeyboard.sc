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
# jpackage org.allbinary.android.input
# jclass VirtualKeyboard extends Object
global VirtualKeyboard__sinit = 0:i64
global VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD = 0:i64
# jsig VirtualKeyboard__sget_NULL_VIRTUAL_KEYBOARD -> i64
fn VirtualKeyboard__sget_NULL_VIRTUAL_KEYBOARD ()
    returning i64
    (VirtualKeyboard__clinit)
    return (deref VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD)
# jsig VirtualKeyboard__sset_NULL_VIRTUAL_KEYBOARD i64 -> i64
fn VirtualKeyboard__sset_NULL_VIRTUAL_KEYBOARD (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboard__clinit)
    VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD = v
    return v
# jsig VirtualKeyboard__clinit -> i64
fn VirtualKeyboard__clinit ()
    returning i64
    if ((deref VirtualKeyboard__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboard__sinit = 1:i64
    (Object__clinit)
    VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD = (VirtualKeyboard__new_0)
    return 0:i64
# jsig VirtualKeyboard__initFields i64 -> i64
fn VirtualKeyboard__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboard__init_0 i64 -> i64
fn VirtualKeyboard__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VirtualKeyboard__initFields this)
# jsig VirtualKeyboard__new_0 -> i64
fn VirtualKeyboard__new_0 ()
    returning i64
    (VirtualKeyboard__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboard) (deref jsize_VirtualKeyboard))
    (VirtualKeyboard__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VirtualKeyboard__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn VirtualKeyboard__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboard__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent i64 i64 -> i64
fn VirtualKeyboard__m_onVirtualKeyboardEvent_1__pO__xVirtualKeyboardEvent (this p_virtualKeyboardEvent)
    returning i64
    let this = (jI this)
    let p_virtualKeyboardEvent = (jI p_virtualKeyboardEvent)
    local l_virtualKeyboardEvent : i64 = p_virtualKeyboardEvent
    return 0:i64
# jsig VirtualKeyboard__m_forceHide_0 i64 -> i64
fn VirtualKeyboard__m_forceHide_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboard__m_hide_0 i64 -> i64
fn VirtualKeyboard__m_hide_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


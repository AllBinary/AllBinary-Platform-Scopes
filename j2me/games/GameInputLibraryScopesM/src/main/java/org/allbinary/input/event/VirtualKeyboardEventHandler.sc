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
# jpackage org.allbinary.input.event
# jclass VirtualKeyboardEventHandler extends BasicEventHandler
# jfield VirtualKeyboardEventHandler SHOW_EVENT HIDE_EVENT
global VirtualKeyboardEventHandler__sinit = 0:i64
global VirtualKeyboardEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig VirtualKeyboardEventHandler__sget_gameKeyEventHandler -> i64
fn VirtualKeyboardEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (VirtualKeyboardEventHandler__clinit)
    return (deref VirtualKeyboardEventHandler__sv_gameKeyEventHandler)
# jsig VirtualKeyboardEventHandler__sset_gameKeyEventHandler i64 -> i64
fn VirtualKeyboardEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardEventHandler__clinit)
    VirtualKeyboardEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig VirtualKeyboardEventHandler__clinit -> i64
fn VirtualKeyboardEventHandler__clinit ()
    returning i64
    if ((deref VirtualKeyboardEventHandler__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboardEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    VirtualKeyboardEventHandler__sv_gameKeyEventHandler = (VirtualKeyboardEventHandler__new_0)
    return 0:i64
# jsig VirtualKeyboardEventHandler__initFields i64 -> i64
fn VirtualKeyboardEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (VirtualKeyboardEventHandler__uset_SHOW_EVENT this (VirtualKeyboardEvent__new_1 (jgetf_TRUE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardEventHandler__uset_HIDE_EVENT this (VirtualKeyboardEvent__new_1 (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardEventHandler__init_0 i64 -> i64
fn VirtualKeyboardEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardEventHandler__initFields this)
    return 0:i64
# jsig VirtualKeyboardEventHandler__new_0 -> i64
fn VirtualKeyboardEventHandler__new_0 ()
    returning i64
    (VirtualKeyboardEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboardEventHandler) (deref jsize_VirtualKeyboardEventHandler))
    (VirtualKeyboardEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VirtualKeyboardEventHandler__s_getInstance_0 -> i64
fn VirtualKeyboardEventHandler__s_getInstance_0 ()
    returning i64
    (VirtualKeyboardEventHandler__clinit)
    return (VirtualKeyboardEventHandler__sget_gameKeyEventHandler)
# jsig VirtualKeyboardEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn VirtualKeyboardEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_virtualKeyboardEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onVirtualKeyboardEvent_1__hO__xVirtualKeyboardEvent (deref l_virtualKeyboardEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardEventHandler__m_open_0 i64 -> i64
fn VirtualKeyboardEventHandler__m_open_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (Thread__s_sleep_1__hI 120:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO this (VirtualKeyboardEventHandler__uget_SHOW_EVENT this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (VirtualKeyboardEventHandler__uget_logUtil this) (jgetf_EXCEPTION (VirtualKeyboardEventHandler__uget_commonStrings this)) this (jr_str "open") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VirtualKeyboardEventHandler__m_close_0 i64 -> i64
fn VirtualKeyboardEventHandler__m_close_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (Thread__s_sleep_1__hI 120:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO this (VirtualKeyboardEventHandler__uget_HIDE_EVENT this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (VirtualKeyboardEventHandler__uget_logUtil this) (jgetf_EXCEPTION (VirtualKeyboardEventHandler__uget_commonStrings this)) this (jgetf_CLOSE (VirtualKeyboardEventHandler__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


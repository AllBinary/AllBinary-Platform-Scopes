#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer.capital.event
# jclass CapitalEventHandler extends BasicEventHandler
global CapitalEventHandler__sinit = 0:i64
# jsig CapitalEventHandler__clinit -> i64
fn CapitalEventHandler__clinit ()
    returning i64
    if ((deref CapitalEventHandler__sinit) != 0:i64)
        return 0:i64
    CapitalEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig CapitalEventHandler__initFields i64 -> i64
fn CapitalEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CapitalEventHandler__init_0 i64 -> i64
fn CapitalEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CapitalEventHandler__initFields this)
    return 0:i64
# jsig CapitalEventHandler__new_0 -> i64
fn CapitalEventHandler__new_0 ()
    returning i64
    (CapitalEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_CapitalEventHandler) (deref jsize_CapitalEventHandler))
    (CapitalEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CapitalEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn CapitalEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_capitalEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onCapitalChangeEvent_1__hO__xCapitalEvent (deref l_capitalEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


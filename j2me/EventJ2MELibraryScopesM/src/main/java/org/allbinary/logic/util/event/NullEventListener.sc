#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.logic.util.event
# jclass NullEventListener extends Object implements EventListenerInterface
global NullEventListener__sinit = 0:i64
global NullEventListener__sv_NULL_EVENT_LISTENER = 0:i64
# jsig NullEventListener__sget_NULL_EVENT_LISTENER -> i64
fn NullEventListener__sget_NULL_EVENT_LISTENER ()
    returning i64
    (NullEventListener__clinit)
    return (deref NullEventListener__sv_NULL_EVENT_LISTENER)
# jsig NullEventListener__sset_NULL_EVENT_LISTENER i64 -> i64
fn NullEventListener__sset_NULL_EVENT_LISTENER (v)
    returning i64
    let v = (jI v)
    (NullEventListener__clinit)
    NullEventListener__sv_NULL_EVENT_LISTENER = v
    return v
# jsig NullEventListener__clinit -> i64
fn NullEventListener__clinit ()
    returning i64
    if ((deref NullEventListener__sinit) != 0:i64)
        return 0:i64
    NullEventListener__sinit = 1:i64
    (Object__clinit)
    NullEventListener__sv_NULL_EVENT_LISTENER = (NullEventListener__new_0)
    return 0:i64
# jsig NullEventListener__initFields i64 -> i64
fn NullEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullEventListener__init_0 i64 -> i64
fn NullEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullEventListener__initFields this)
# jsig NullEventListener__new_0 -> i64
fn NullEventListener__new_0 ()
    returning i64
    (NullEventListener__clinit)
    local this : i64 = (jnew (deref jcid_NullEventListener) (deref jsize_NullEventListener))
    (NullEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn NullEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64


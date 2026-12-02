#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass EventStrings extends Object
# jfield EventStrings PERFORMANCE_MESSAGE TOTAL_LISTENERS LISTENER_LABEL FIRE_EVENT
global EventStrings__sinit = 0:i64
global EventStrings__sv_instance = 0:i64
# jsig EventStrings__sget_instance -> i64
fn EventStrings__sget_instance ()
    returning i64
    (EventStrings__clinit)
    return (deref EventStrings__sv_instance)
# jsig EventStrings__sset_instance i64 -> i64
fn EventStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (EventStrings__clinit)
    EventStrings__sv_instance = v
    return v
# jsig EventStrings__clinit -> i64
fn EventStrings__clinit ()
    returning i64
    if ((deref EventStrings__sinit) != 0:i64)
        return 0:i64
    EventStrings__sinit = 1:i64
    (Object__clinit)
    EventStrings__sv_instance = (EventStrings__new_0)
    return 0:i64
# jsig EventStrings__initFields i64 -> i64
fn EventStrings__initFields (this)
    returning i64
    let this = (jI this)
    (EventStrings__uset_PERFORMANCE_MESSAGE this (jr_str "Use Custom onEvent Methods for needed optimization"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EventStrings__uset_TOTAL_LISTENERS this (jr_str "Total Listeners: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EventStrings__uset_LISTENER_LABEL this (jr_str " Listener: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EventStrings__uset_FIRE_EVENT this (jr_str "fireEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EventStrings__init_0 i64 -> i64
fn EventStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EventStrings__initFields this)
# jsig EventStrings__new_0 -> i64
fn EventStrings__new_0 ()
    returning i64
    (EventStrings__clinit)
    local this : i64 = (jnew (deref jcid_EventStrings) (deref jsize_EventStrings))
    (EventStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EventStrings__s_getInstance_0 -> i64
fn EventStrings__s_getInstance_0 ()
    returning i64
    (EventStrings__clinit)
    return (EventStrings__sget_instance)


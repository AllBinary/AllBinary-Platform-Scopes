#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.building.event
# jclass BuildingEventHandler extends BasicEventHandler
global BuildingEventHandler__sinit = 0:i64
global BuildingEventHandler__sv_eventHandler = 0:i64
# jsig BuildingEventHandler__sget_eventHandler -> i64
fn BuildingEventHandler__sget_eventHandler ()
    returning i64
    (BuildingEventHandler__clinit)
    return (deref BuildingEventHandler__sv_eventHandler)
# jsig BuildingEventHandler__sset_eventHandler i64 -> i64
fn BuildingEventHandler__sset_eventHandler (v)
    returning i64
    let v = (jI v)
    (BuildingEventHandler__clinit)
    BuildingEventHandler__sv_eventHandler = v
    return v
# jsig BuildingEventHandler__clinit -> i64
fn BuildingEventHandler__clinit ()
    returning i64
    if ((deref BuildingEventHandler__sinit) != 0:i64)
        return 0:i64
    BuildingEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    BuildingEventHandler__sv_eventHandler = (BuildingEventHandler__new_0)
    return 0:i64
# jsig BuildingEventHandler__initFields i64 -> i64
fn BuildingEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BuildingEventHandler__init_0 i64 -> i64
fn BuildingEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingEventHandler__initFields this)
    return 0:i64
# jsig BuildingEventHandler__new_0 -> i64
fn BuildingEventHandler__new_0 ()
    returning i64
    (BuildingEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_BuildingEventHandler) (deref jsize_BuildingEventHandler))
    (BuildingEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingEventHandler__s_getInstance_0 -> i64
fn BuildingEventHandler__s_getInstance_0 ()
    returning i64
    (BuildingEventHandler__clinit)
    return (BuildingEventHandler__sget_eventHandler)
# jsig BuildingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn BuildingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_buildingEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onBuildingEvent_1__hO__xRTSLayerEvent (deref l_buildingEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


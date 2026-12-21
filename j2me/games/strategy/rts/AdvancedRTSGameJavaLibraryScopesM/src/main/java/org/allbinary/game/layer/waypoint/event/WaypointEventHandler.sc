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
# jpackage org.allbinary.game.layer.waypoint.event
# jclass WaypointEventHandler extends BasicEventHandler
global WaypointEventHandler__sinit = 0:i64
# jsig WaypointEventHandler__clinit -> i64
fn WaypointEventHandler__clinit ()
    returning i64
    if ((deref WaypointEventHandler__sinit) != 0:i64)
        return 0:i64
    WaypointEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig WaypointEventHandler__initFields i64 -> i64
fn WaypointEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointEventHandler__init_0 i64 -> i64
fn WaypointEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointEventHandler__initFields this)
    return 0:i64
# jsig WaypointEventHandler__new_0 -> i64
fn WaypointEventHandler__new_0 ()
    returning i64
    (WaypointEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_WaypointEventHandler) (deref jsize_WaypointEventHandler))
    (WaypointEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn WaypointEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_waypointEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onWaypointEvent_1__hO__xRTSLayerEvent (deref l_waypointEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


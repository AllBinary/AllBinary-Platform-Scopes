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
# jpackage org.allbinary.game.layer.waypoint.event
# jclass WaypointEventHandlerFactory extends Object
global WaypointEventHandlerFactory__sinit = 0:i64
global WaypointEventHandlerFactory__sv_eventHandlerArray = 0:i64
# jsig WaypointEventHandlerFactory__sget_eventHandlerArray -> i64
fn WaypointEventHandlerFactory__sget_eventHandlerArray ()
    returning i64
    (WaypointEventHandlerFactory__clinit)
    return (deref WaypointEventHandlerFactory__sv_eventHandlerArray)
# jsig WaypointEventHandlerFactory__sset_eventHandlerArray i64 -> i64
fn WaypointEventHandlerFactory__sset_eventHandlerArray (v)
    returning i64
    let v = (jI v)
    (WaypointEventHandlerFactory__clinit)
    WaypointEventHandlerFactory__sv_eventHandlerArray = v
    return v
# jsig WaypointEventHandlerFactory__clinit -> i64
fn WaypointEventHandlerFactory__clinit ()
    returning i64
    if ((deref WaypointEventHandlerFactory__sinit) != 0:i64)
        return 0:i64
    WaypointEventHandlerFactory__sinit = 1:i64
    (Object__clinit)
    WaypointEventHandlerFactory__sv_eventHandlerArray = (do (let ja1 = (jr_newArray 10:i64)) (jr_aput ja1 0:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 1:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 2:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 3:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 4:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 5:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 6:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 7:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 8:i64 (WaypointEventHandler__new_0)) (jr_aput ja1 9:i64 (WaypointEventHandler__new_0)) ja1)
    return 0:i64
# jsig WaypointEventHandlerFactory__initFields i64 -> i64
fn WaypointEventHandlerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointEventHandlerFactory__init_0 i64 -> i64
fn WaypointEventHandlerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointEventHandlerFactory__initFields this)
# jsig WaypointEventHandlerFactory__new_0 -> i64
fn WaypointEventHandlerFactory__new_0 ()
    returning i64
    (WaypointEventHandlerFactory__clinit)
    local this : i64 = (jnew (deref jcid_WaypointEventHandlerFactory) (deref jsize_WaypointEventHandlerFactory))
    (WaypointEventHandlerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointEventHandlerFactory__s_getInstance_1__pO i64 -> i64
fn WaypointEventHandlerFactory__s_getInstance_1__pO (p_groupInterface)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    (WaypointEventHandlerFactory__clinit)
    local l_groupInterface : i64 = p_groupInterface
    local l_groupId : i64 = (jm_getGroupId_0 (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (WaypointEventHandlerFactory__sget_eventHandlerArray) (deref l_groupId))
# jsig WaypointEventHandlerFactory__s_removeAll_0 -> i64
fn WaypointEventHandlerFactory__s_removeAll_0 ()
    returning i64
    (WaypointEventHandlerFactory__clinit)
    local l_index : i64 = (ji ((jr_alen (WaypointEventHandlerFactory__sget_eventHandlerArray)) - 1:i64))
    local jfirst_N69105 : bool = true
    loop ()
        if (not (deref jfirst_N69105))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69105 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_removeAllListeners_0 (jr_aget (WaypointEventHandlerFactory__sget_eventHandlerArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


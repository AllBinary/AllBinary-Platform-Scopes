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
# jpackage org.allbinary.game.layer.unit
# jclass UnitWaypointStrings extends Object
# jfield UnitWaypointStrings PATHING WANDERING THINKING THINKING_ABOUT_TARGET TARGET KILL STOP WAYPOINT_DESTROYED_SHORT WAYPOINT_DESTROYED ALL_VISITED_SHORT ALL_VISITED ALREADY_THERE_SHORT ALREADY_THERE NEXT_PATH_NODE _ALL_VISITED_SHORT _ALREADY_THERE_SHORT VISITED_MOST_OF_THE_PATH RETURNING_AS_WAYPOINT_PATH_LIST
global UnitWaypointStrings__sinit = 0:i64
global UnitWaypointStrings__sv_instance = 0:i64
# jsig UnitWaypointStrings__sget_instance -> i64
fn UnitWaypointStrings__sget_instance ()
    returning i64
    (UnitWaypointStrings__clinit)
    return (deref UnitWaypointStrings__sv_instance)
# jsig UnitWaypointStrings__sset_instance i64 -> i64
fn UnitWaypointStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (UnitWaypointStrings__clinit)
    UnitWaypointStrings__sv_instance = v
    return v
# jsig UnitWaypointStrings__clinit -> i64
fn UnitWaypointStrings__clinit ()
    returning i64
    if ((deref UnitWaypointStrings__sinit) != 0:i64)
        return 0:i64
    UnitWaypointStrings__sinit = 1:i64
    (Object__clinit)
    UnitWaypointStrings__sv_instance = (UnitWaypointStrings__new_0)
    return 0:i64
# jsig UnitWaypointStrings__initFields i64 -> i64
fn UnitWaypointStrings__initFields (this)
    returning i64
    let this = (jI this)
    (UnitWaypointStrings__uset_PATHING this (jr_str "Pathing"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_WANDERING this (jr_str "Order?"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_THINKING this (jr_str "Thinking"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_THINKING_ABOUT_TARGET this (jr_str "Hmmm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_TARGET this (jr_str "Target"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_KILL this (jr_str "Kill!"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_STOP this (jr_str "Stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_WAYPOINT_DESTROYED_SHORT this (jr_str "Uh Oh"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_WAYPOINT_DESTROYED this (jr_str "Waypoint Destroyed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_ALL_VISITED_SHORT this (jr_str "Arrived"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_ALL_VISITED this (jr_str "All Visited"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_ALREADY_THERE_SHORT this (jr_str "Again?"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_ALREADY_THERE this (jr_str "Already There"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_NEXT_PATH_NODE this (jr_concat (jgetf_NEXT (CommonLabels__s_getInstance_0)) (jr_str " Path Node")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset__ALL_VISITED_SHORT this (jr_str " Arrived"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset__ALREADY_THERE_SHORT this (jr_str " Again?"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_VISITED_MOST_OF_THE_PATH this (jr_str " visited most of the path"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointStrings__uset_RETURNING_AS_WAYPOINT_PATH_LIST this (jr_str " returning as waypointPathsList was runningWaypointPathList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointStrings__init_0 i64 -> i64
fn UnitWaypointStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UnitWaypointStrings__initFields this)
# jsig UnitWaypointStrings__new_0 -> i64
fn UnitWaypointStrings__new_0 ()
    returning i64
    (UnitWaypointStrings__clinit)
    local this : i64 = (jnew (deref jcid_UnitWaypointStrings) (deref jsize_UnitWaypointStrings))
    (UnitWaypointStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitWaypointStrings__s_getInstance_0 -> i64
fn UnitWaypointStrings__s_getInstance_0 ()
    returning i64
    (UnitWaypointStrings__clinit)
    return (UnitWaypointStrings__sget_instance)


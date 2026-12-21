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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointRunnableLogHelper extends Object
global WaypointRunnableLogHelper__sinit = 0:i64
global WaypointRunnableLogHelper__sv_instance = 0:i64
# jsig WaypointRunnableLogHelper__sget_instance -> i64
fn WaypointRunnableLogHelper__sget_instance ()
    returning i64
    (WaypointRunnableLogHelper__clinit)
    return (deref WaypointRunnableLogHelper__sv_instance)
# jsig WaypointRunnableLogHelper__sset_instance i64 -> i64
fn WaypointRunnableLogHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (WaypointRunnableLogHelper__clinit)
    WaypointRunnableLogHelper__sv_instance = v
    return v
# jsig WaypointRunnableLogHelper__clinit -> i64
fn WaypointRunnableLogHelper__clinit ()
    returning i64
    if ((deref WaypointRunnableLogHelper__sinit) != 0:i64)
        return 0:i64
    WaypointRunnableLogHelper__sinit = 1:i64
    (Object__clinit)
    WaypointRunnableLogHelper__sv_instance = (WaypointRunnableLogHelper__new_0)
    return 0:i64
# jsig WaypointRunnableLogHelper__initFields i64 -> i64
fn WaypointRunnableLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointRunnableLogHelper__init_0 i64 -> i64
fn WaypointRunnableLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointRunnableLogHelper__initFields this)
# jsig WaypointRunnableLogHelper__new_0 -> i64
fn WaypointRunnableLogHelper__new_0 ()
    returning i64
    (WaypointRunnableLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_WaypointRunnableLogHelper) (deref jsize_WaypointRunnableLogHelper))
    (WaypointRunnableLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointRunnableLogHelper__s_getInstance_0 -> i64
fn WaypointRunnableLogHelper__s_getInstance_0 ()
    returning i64
    (WaypointRunnableLogHelper__clinit)
    return (WaypointRunnableLogHelper__sget_instance)
# jsig WaypointRunnableLogHelper__m_start_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointRunnableLogHelper__m_start_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64
# jsig WaypointRunnableLogHelper__m_end_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointRunnableLogHelper__m_end_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64


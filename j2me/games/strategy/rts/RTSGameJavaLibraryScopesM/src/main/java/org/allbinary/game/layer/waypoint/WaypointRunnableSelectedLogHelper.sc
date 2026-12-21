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
# jclass WaypointRunnableSelectedLogHelper extends WaypointRunnableLogHelper
# jfield WaypointRunnableSelectedLogHelper logUtil commonStrings
global WaypointRunnableSelectedLogHelper__sinit = 0:i64
global WaypointRunnableSelectedLogHelper__sv_instanceC = 0:i64
# jsig WaypointRunnableSelectedLogHelper__sget_instanceC -> i64
fn WaypointRunnableSelectedLogHelper__sget_instanceC ()
    returning i64
    (WaypointRunnableSelectedLogHelper__clinit)
    return (deref WaypointRunnableSelectedLogHelper__sv_instanceC)
# jsig WaypointRunnableSelectedLogHelper__sset_instanceC i64 -> i64
fn WaypointRunnableSelectedLogHelper__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (WaypointRunnableSelectedLogHelper__clinit)
    WaypointRunnableSelectedLogHelper__sv_instanceC = v
    return v
# jsig WaypointRunnableSelectedLogHelper__clinit -> i64
fn WaypointRunnableSelectedLogHelper__clinit ()
    returning i64
    if ((deref WaypointRunnableSelectedLogHelper__sinit) != 0:i64)
        return 0:i64
    WaypointRunnableSelectedLogHelper__sinit = 1:i64
    (WaypointRunnableLogHelper__clinit)
    WaypointRunnableSelectedLogHelper__sv_instanceC = (WaypointRunnableSelectedLogHelper__new_0)
    return 0:i64
# jsig WaypointRunnableSelectedLogHelper__initFields i64 -> i64
fn WaypointRunnableSelectedLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointRunnableSelectedLogHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRunnableSelectedLogHelper__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRunnableSelectedLogHelper__init_0 i64 -> i64
fn WaypointRunnableSelectedLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (WaypointRunnableLogHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointRunnableSelectedLogHelper__initFields this)
# jsig WaypointRunnableSelectedLogHelper__new_0 -> i64
fn WaypointRunnableSelectedLogHelper__new_0 ()
    returning i64
    (WaypointRunnableSelectedLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_WaypointRunnableSelectedLogHelper) (deref jsize_WaypointRunnableSelectedLogHelper))
    (WaypointRunnableSelectedLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointRunnableSelectedLogHelper__s_getInstance_0 -> i64
fn WaypointRunnableSelectedLogHelper__s_getInstance_0 ()
    returning i64
    (WaypointRunnableSelectedLogHelper__clinit)
    return (WaypointRunnableSelectedLogHelper__sget_instanceC)
# jsig WaypointRunnableSelectedLogHelper__m_start_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointRunnableSelectedLogHelper__m_start_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (WaypointRunnableSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jgetf_START_RUNNABLE (WaypointRunnableSelectedLogHelper__uget_commonStrings this)))) this (jgetf_RUN (WaypointRunnableSelectedLogHelper__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRunnableSelectedLogHelper__m_end_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointRunnableSelectedLogHelper__m_end_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (WaypointRunnableSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jgetf_END_RUNNABLE (WaypointRunnableSelectedLogHelper__uget_commonStrings this)))) this (jgetf_RUN (WaypointRunnableSelectedLogHelper__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


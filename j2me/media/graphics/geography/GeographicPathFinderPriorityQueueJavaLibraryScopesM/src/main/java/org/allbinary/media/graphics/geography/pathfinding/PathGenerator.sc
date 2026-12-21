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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathGenerator extends Object implements PathGeneratorInterface
global PathGenerator__sinit = 0:i64
global PathGenerator__sv_SINGLETON = 0:i64
# jsig PathGenerator__sget_SINGLETON -> i64
fn PathGenerator__sget_SINGLETON ()
    returning i64
    (PathGenerator__clinit)
    return (deref PathGenerator__sv_SINGLETON)
# jsig PathGenerator__sset_SINGLETON i64 -> i64
fn PathGenerator__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PathGenerator__clinit)
    PathGenerator__sv_SINGLETON = v
    return v
# jsig PathGenerator__clinit -> i64
fn PathGenerator__clinit ()
    returning i64
    if ((deref PathGenerator__sinit) != 0:i64)
        return 0:i64
    PathGenerator__sinit = 1:i64
    (Object__clinit)
    PathGenerator__sv_SINGLETON = (PathGenerator__new_0)
    return 0:i64
# jsig PathGenerator__initFields i64 -> i64
fn PathGenerator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathGenerator__s_getInstance_0 -> i64
fn PathGenerator__s_getInstance_0 ()
    returning i64
    (PathGenerator__clinit)
    return (PathGenerator__sget_SINGLETON)
# jsig PathGenerator__init_0 i64 -> i64
fn PathGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathGenerator__initFields this)
    return 0:i64
# jsig PathGenerator__new_0 -> i64
fn PathGenerator__new_0 ()
    returning i64
    (PathGenerator__clinit)
    local this : i64 = (jnew (deref jcid_PathGenerator) (deref jsize_PathGenerator))
    (PathGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathGenerator__m_init_2__pOI__xAny_int i64 i64 i64 -> i64
fn PathGenerator__m_init_2__pOI__xAny_int (this p_geographicMapInterface p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_totalPaths : i64 = p_totalPaths
    return 0:i64
# jsig PathGenerator__m_getInstanceNoCache_3__pOOI__xBasicGeographicMap_PathFindingInfo_int i64 i64 i64 i64 -> i64
fn PathGenerator__m_getInstanceNoCache_3__pOOI__xBasicGeographicMap_PathFindingInfo_int (this p_geographicMapInterface p_pathFindingInfo p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_totalPaths : i64 = p_totalPaths
    local l_geographicMapCellPositionBasicArrayList : i64 = (jm_create_3__hOOI__xBasicGeographicMap_PathFindingInfo_int this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_totalPaths))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_geographicMapCellPositionBasicArrayList)
# jsig PathGenerator__m_createList_4__pOOOI__xBasicGeographicMap_GeographicMapCellHistory_PathFindingInfo_int i64 i64 i64 i64 i64 -> i64
fn PathGenerator__m_createList_4__pOOOI__xBasicGeographicMap_GeographicMapCellHistory_PathFindingInfo_int (this p_geographicMapInterface p_geographicMapCellHistory p_pathFindingInfo p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_totalPaths : i64 = p_totalPaths
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathGenerator__m_create_3__pOOI__xBasicGeographicMap_PathFindingInfo_int i64 i64 i64 i64 -> i64
fn PathGenerator__m_create_3__pOOI__xBasicGeographicMap_PathFindingInfo_int (this p_geographicMapInterface p_pathFindingInfo p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_totalPaths : i64 = p_totalPaths
    local l_startPathFindingNodeList : i64 = (jm_getStartPathFindingNodeList_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endPathFindingNodeList : i64 = (jm_getEndPathFindingNodeList_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicPathFinderInterface : i64 = (jm_getPathFinder_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionBasicArrayList : i64 = (jm_searchTotalPath_3__hOOI__xBasicArrayList_BasicArrayList_int (deref l_geographicPathFinderInterface) (deref l_startPathFindingNodeList) (deref l_endPathFindingNodeList) (deref l_totalPaths))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_geographicMapCellPositionBasicArrayList)
# jsig PathGenerator__m_createN_4__pOOIO__xBasicGeographicMap_PathFindingInfo_int_MultipassState i64 i64 i64 i64 i64 -> i64
fn PathGenerator__m_createN_4__pOOIO__xBasicGeographicMap_PathFindingInfo_int_MultipassState (this p_geographicMapInterface p_pathFindingInfo p_totalPaths p_multipassState)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_totalPaths = (jI p_totalPaths)
    let p_multipassState = (jI p_multipassState)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_totalPaths : i64 = p_totalPaths
    local l_multipassState : i64 = p_multipassState
    local l_startPathFindingNodeList : i64 = (jm_getStartPathFindingNodeList_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endPathFindingNodeList : i64 = (jm_getEndPathFindingNodeList_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicPathFinderInterface : i64 = (jm_getPathFinder_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionBasicArrayList : i64 = (jm_searchTotalPathN_4__hOOIO__xBasicArrayList_BasicArrayList_int_MultipassState (deref l_geographicPathFinderInterface) (deref l_startPathFindingNodeList) (deref l_endPathFindingNodeList) (deref l_totalPaths) (deref l_multipassState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_geographicMapCellPositionBasicArrayList)
# jsig PathGenerator__m_isValid_2__pOO__xBasicArrayList_GeographicMapCellHistory i64 i64 i64 -> i64
fn PathGenerator__m_isValid_2__pOO__xBasicArrayList_GeographicMapCellHistory (this p_pathList p_geographicMapCellHistory)
    returning i64
    let this = (jI this)
    let p_pathList = (jI p_pathList)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    local l_pathList : i64 = p_pathList
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


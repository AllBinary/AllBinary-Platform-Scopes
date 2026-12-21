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
# jpackage org.allbinary.game.media.graphics.geography.map.racetrack
# jclass PathFindingInfoFactory extends BasePathFindingInfoFactory
# jfield PathFindingInfoFactory pathFindingInfo pathFinder
global PathFindingInfoFactory__sinit = 0:i64
global PathFindingInfoFactory__sv_instance = 0:i64
# jsig PathFindingInfoFactory__sget_instance -> i64
fn PathFindingInfoFactory__sget_instance ()
    returning i64
    (PathFindingInfoFactory__clinit)
    return (deref PathFindingInfoFactory__sv_instance)
# jsig PathFindingInfoFactory__sset_instance i64 -> i64
fn PathFindingInfoFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathFindingInfoFactory__clinit)
    PathFindingInfoFactory__sv_instance = v
    return v
global PathFindingInfoFactory__sv_MAX = 0:i64
# jsig PathFindingInfoFactory__sget_MAX -> i64
fn PathFindingInfoFactory__sget_MAX ()
    returning i64
    (PathFindingInfoFactory__clinit)
    return (deref PathFindingInfoFactory__sv_MAX)
# jsig PathFindingInfoFactory__sset_MAX i64 -> i64
fn PathFindingInfoFactory__sset_MAX (v)
    returning i64
    let v = (jI v)
    (PathFindingInfoFactory__clinit)
    PathFindingInfoFactory__sv_MAX = v
    return v
# jsig PathFindingInfoFactory__clinit -> i64
fn PathFindingInfoFactory__clinit ()
    returning i64
    if ((deref PathFindingInfoFactory__sinit) != 0:i64)
        return 0:i64
    PathFindingInfoFactory__sinit = 1:i64
    (BasePathFindingInfoFactory__clinit)
    PathFindingInfoFactory__sv_instance = (PathFindingInfoFactory__new_0)
    PathFindingInfoFactory__sv_MAX = 32768:i64
    return 0:i64
# jsig PathFindingInfoFactory__initFields i64 -> i64
fn PathFindingInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFindingInfoFactory__s_getInstance_0 -> i64
fn PathFindingInfoFactory__s_getInstance_0 ()
    returning i64
    (PathFindingInfoFactory__clinit)
    return (PathFindingInfoFactory__sget_instance)
# jsig PathFindingInfoFactory__s_initMax_1__pI i64 -> i64
fn PathFindingInfoFactory__s_initMax_1__pI (p_max)
    returning i64
    let p_max = (jI p_max)
    (PathFindingInfoFactory__clinit)
    local l_max : i64 = p_max
    (PathFindingInfoFactory__sset_MAX (deref l_max))
    return 0:i64
# jsig PathFindingInfoFactory__init_0 i64 -> i64
fn PathFindingInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BasePathFindingInfoFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__initFields this)
    (PathFindingInfoFactory__uset_pathFindingInfo this (PathFindingInfo__new_3 (PathFindingNodeCostInfoFactory__new_1 (PathFindingInfoFactory__sget_MAX)) (BasicArrayListS__new_1 1:i64) (BasicArrayListS__new_1 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__uset_pathFinder this (PathFinder__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfoFactory__new_0 -> i64
fn PathFindingInfoFactory__new_0 ()
    returning i64
    (PathFindingInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingInfoFactory) (deref jsize_PathFindingInfoFactory))
    (PathFindingInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA i64 i64 i64 -> i64
fn PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA (this p_geographicMapInterface p_mapArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_mapArray = (jI p_mapArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_mapArray : i64 = p_mapArray
    local l_pathFindingInfo : i64 = (PathFindingInfo__new_3 (jm_getPathFindingNodeCostInfoFactoryInterface_0 (PathFindingInfoFactory__uget_pathFindingInfo this)) (BasicArrayListS__new_1 1:i64) (BasicArrayListS__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_3__hOOA__xBasicGeographicMap_PathFindingInfo_intAA this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_mapArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xBasicGeographicMap (PathFindingInfoFactory__uget_pathFinder this) (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPathFinder_1__hO (deref l_pathFindingInfo) (PathFindingInfoFactory__uget_pathFinder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pathFindingInfo)
# jsig PathFindingInfoFactory__m_init_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA i64 i64 i64 i64 -> i64
fn PathFindingInfoFactory__m_init_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA (this p_geographicMapInterface p_pathFindingInfo p_mapArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_mapArray : i64 = p_mapArray
    (BasePathFindingInfoFactory__m_init_3__hOOA__xBasicGeographicMap_PathFindingInfo_intAA this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_mapArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_buildPathFindingNodes_3__hOOA__xBasicGeographicMap_PathFindingInfo_intAA this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_mapArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfoFactory__m_buildPathFindingNodesForCellPosition_4__pOOAO__xBasicGeographicMap_PathFindingInfo_intAA_GeographicMapCellPosition i64 i64 i64 i64 i64 -> i64
fn PathFindingInfoFactory__m_buildPathFindingNodesForCellPosition_4__pOOAO__xBasicGeographicMap_PathFindingInfo_intAA_GeographicMapCellPosition (this p_geographicMapInterface p_pathFindingInfo p_mapArray p_cellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    let p_cellPosition = (jI p_cellPosition)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_mapArray : i64 = p_mapArray
    local l_cellPosition : i64 = p_cellPosition
    return 0:i64
# jsig PathFindingInfoFactory__m_buildPathFindingNodes_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA i64 i64 i64 i64 -> i64
fn PathFindingInfoFactory__m_buildPathFindingNodes_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA (this p_geographicMapInterface p_pathFindingInfo p_mapArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_mapArray : i64 = p_mapArray
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalColumns : i64 = (jm_getColumns_0 (deref l_allBinaryTiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalRows : i64 = (jm_getRows_0 (deref l_allBinaryTiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = 0:i64
    local jfirst_N71926 : bool = true
    loop ()
        if (not (deref jfirst_N71926))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N71926 = false
        if (not (jt (jb ((deref l_column) < (deref l_totalColumns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N71934 : bool = true
        loop ()
            if (not (deref jfirst_N71934))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N71934 = false
            if (not (jt (jb ((deref l_row) < (deref l_totalRows)))))
                break;
            (jm_buildPathFindingNodesForCellPosition_4__hOOAU this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_mapArray) (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_row)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


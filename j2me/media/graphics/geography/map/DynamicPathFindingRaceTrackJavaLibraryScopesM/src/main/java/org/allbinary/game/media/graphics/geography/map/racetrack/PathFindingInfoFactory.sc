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
# jfield PathFindingInfoFactory MAX_DIRECTIONS pathFindingInfo basicGeographicMapGraph basicGeographicMapPathFinder pathFinderGraphVisitorFactoryInterface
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
# jsig PathFindingInfoFactory__clinit -> i64
fn PathFindingInfoFactory__clinit ()
    returning i64
    if ((deref PathFindingInfoFactory__sinit) != 0:i64)
        return 0:i64
    PathFindingInfoFactory__sinit = 1:i64
    (BasePathFindingInfoFactory__clinit)
    return 0:i64
# jsig PathFindingInfoFactory__initFields i64 -> i64
fn PathFindingInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingInfoFactory__uset_MAX_DIRECTIONS this 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    (PathFindingInfoFactory__sset_instance (PathFindingInfoFactory__new_2 (SimplePathFinderGraphVisitorFactory__new_3 1:i64 1:i64 (Integer__sget_MAX_VALUE)) (deref l_max)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfoFactory__init_2 i64 i64 i64 -> i64
fn PathFindingInfoFactory__init_2 (this p_pathFinderGraphVisitorFactoryInterface p_max)
    returning i64
    let this = (jI this)
    let p_pathFinderGraphVisitorFactoryInterface = (jI p_pathFinderGraphVisitorFactoryInterface)
    let p_max = (jI p_max)
    local l_pathFinderGraphVisitorFactoryInterface : i64 = p_pathFinderGraphVisitorFactoryInterface
    local l_max : i64 = p_max
    (BasePathFindingInfoFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jr_str "Using Dynamic Path Finding") this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__uset_basicGeographicMapPathFinder this (BasicGeographicMapPathFinder__new_1 (deref l_max)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__uset_pathFindingInfo this (PathFindingInfo__new_3 (PathFindingNodeCostInfoFactory__new_1 (deref l_max)) (BasicArrayListS__new_1 1:i64) (BasicArrayListS__new_1 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__uset_basicGeographicMapGraph this (BasicGeographicMapGraph__new_1 (jm_getPathFindingNodeCostInfoFactoryInterface_0 (PathFindingInfoFactory__uget_pathFindingInfo this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__uset_pathFinderGraphVisitorFactoryInterface this (deref l_pathFinderGraphVisitorFactoryInterface))
    return 0:i64
# jsig PathFindingInfoFactory__new_2 i64 i64 -> i64
fn PathFindingInfoFactory__new_2 (p_pathFinderGraphVisitorFactoryInterface p_max)
    returning i64
    let p_pathFinderGraphVisitorFactoryInterface = (jI p_pathFinderGraphVisitorFactoryInterface)
    let p_max = (jI p_max)
    (PathFindingInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingInfoFactory) (deref jsize_PathFindingInfoFactory))
    (PathFindingInfoFactory__init_2 (deref this) p_pathFinderGraphVisitorFactoryInterface p_max)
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
    (jm_init_3__hOOU (PathFindingInfoFactory__uget_basicGeographicMapPathFinder this) (deref l_geographicMapInterface) (PathFindingInfoFactory__uget_basicGeographicMapGraph this) (jm_getInstance_1__hO__xBasicGeographicMap (PathFindingInfoFactory__uget_pathFinderGraphVisitorFactoryInterface this) (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPathFinder_1__hO (deref l_pathFindingInfo) (PathFindingInfoFactory__uget_basicGeographicMapPathFinder this))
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
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellTypeId : i64 = (jr_aget (jr_aget (deref l_mapArray) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellType : i64 = (jm_get_1__hI (GeographicMapCellTypeFactory__s_getInstance_0) (jm_getCellTypeFromMapCellTypeInt_1__hI (deref l_geographicMapInterface) (deref l_cellTypeId)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMapCellType : i64 = (deref l_geographicMapCellType)
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathFindingNodeCostInfoFactoryInterface : i64 = (jm_getPathFindingNodeCostInfoFactoryInterface_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicGeographicMapUtil : i64 = (BasicGeographicMapUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_row : i64 = 0:i64
    local l_column : i64 = 0:i64
    local l_goingToGeographicMapCellPosition : i64 = 0:i64
    local l_costFromStart : i64 = 0:i64
    local l_costToEnd : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72838 : bool = true
    loop ()
        if (not (deref jfirst_N72838))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72838 = false
        if (not (jt (jb ((deref l_index) < (PathFindingInfoFactory__uget_MAX_DIRECTIONS this)))))
            break;
        l_row = (jm_getBorderingRow_2__hIO__xint_GeographicMapCellPosition (deref l_basicGeographicMapUtil) (deref l_index) (deref l_cellPosition))
        if ((deref jexc) != 0:i64)
            break;
        l_column = (jm_getBorderingColumn_2__hIO__xint_GeographicMapCellPosition (deref l_basicGeographicMapUtil) (deref l_index) (deref l_cellPosition))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_row) < (jm_getRows_0 (deref l_allBinaryTiledLayer))))) and (jt (jb ((deref l_column) < (jm_getColumns_0 (deref l_allBinaryTiledLayer)))))))) and (jt (jb ((deref l_row) >= 0:i64)))))) and (jt (jb ((deref l_column) >= 0:i64))))))
            l_goingToGeographicMapCellPosition = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_row))
            if ((deref jexc) != 0:i64)
                break;
            l_costFromStart = (jm_getTravelCost_0 (deref l_raceTrackGeographicMapCellType))
            if ((deref jexc) != 0:i64)
                break;
            l_costToEnd = (deref l_costFromStart)
            (jm_create_5__hOOOII__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition_int_int (deref l_pathFindingNodeCostInfoFactoryInterface) (deref l_geographicMapInterface) (deref l_goingToGeographicMapCellPosition) (deref l_cellPosition) (deref l_costFromStart) (deref l_costToEnd))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    local jfirst_N73667 : bool = true
    loop ()
        if (not (deref jfirst_N73667))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N73667 = false
        if (not (jt (jb ((deref l_column) < (deref l_totalColumns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N73675 : bool = true
        loop ()
            if (not (deref jfirst_N73675))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N73675 = false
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


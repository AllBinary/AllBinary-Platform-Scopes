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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass BasePathFindingInfoFactory extends Object
# jfield BasePathFindingInfoFactory logUtil
global BasePathFindingInfoFactory__sinit = 0:i64
# jsig BasePathFindingInfoFactory__clinit -> i64
fn BasePathFindingInfoFactory__clinit ()
    returning i64
    if ((deref BasePathFindingInfoFactory__sinit) != 0:i64)
        return 0:i64
    BasePathFindingInfoFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasePathFindingInfoFactory__initFields i64 -> i64
fn BasePathFindingInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasePathFindingInfoFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePathFindingInfoFactory__init_0 i64 -> i64
fn BasePathFindingInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasePathFindingInfoFactory__initFields this)
# jsig BasePathFindingInfoFactory__new_0 -> i64
fn BasePathFindingInfoFactory__new_0 ()
    returning i64
    (BasePathFindingInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasePathFindingInfoFactory) (deref jsize_BasePathFindingInfoFactory))
    (BasePathFindingInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasePathFindingInfoFactory__m_init_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA i64 i64 i64 i64 -> i64
fn BasePathFindingInfoFactory__m_init_3__pOOA__xBasicGeographicMap_PathFindingInfo_intAA (this p_geographicMapInterface p_pathFindingInfo p_mapArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_mapArray : i64 = p_mapArray
    (jm_visit_1__hO__xRaceTrackGeographicMapCellPositionFactoryInitVisitor (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface)) (RaceTrackGeographicMapCellPositionFactoryInitVisitor__new_4 this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_mapArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePathFindingInfoFactory__m_addStartPathFindingNode_2__pOO__xPathFindingInfo_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasePathFindingInfoFactory__m_addStartPathFindingNode_2__pOO__xPathFindingInfo_GeographicMapCellPosition (this p_pathFindingInfo p_startGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_startGeographicMapCellPosition = (jI p_startGeographicMapCellPosition)
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_startGeographicMapCellPosition : i64 = p_startGeographicMapCellPosition
    (jm_addStartPathFindingNode_1__hO__xPathFindingNode (deref l_pathFindingInfo) (PathFindingNode__new_2 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)) (deref l_startGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePathFindingInfoFactory__m_addEndPathFindingNode_2__pOO__xPathFindingInfo_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasePathFindingInfoFactory__m_addEndPathFindingNode_2__pOO__xPathFindingInfo_GeographicMapCellPosition (this p_pathFindingInfo p_endGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_endGeographicMapCellPosition = (jI p_endGeographicMapCellPosition)
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_endGeographicMapCellPosition : i64 = p_endGeographicMapCellPosition
    (jm_addEndPathFindingNode_1__hO__xPathFindingNode (deref l_pathFindingInfo) (PathFindingNode__new_2 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)) (deref l_endGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA i64 i64 i64 -> i64
fn BasePathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA (this p_geographicMapInterface p_graphArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_graphArray = (jI p_graphArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_graphArray : i64 = p_graphArray
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RaceTrackGeographicMapCellPositionFactoryInitVisitor extends Object implements GeographicMapCellPositionFactoryInitVisitorInterface
# jfield RaceTrackGeographicMapCellPositionFactoryInitVisitor startLineId finishLineId pathFindingInfoFactory geographicMapInterface pathFindingInfo mapArray
# jouter RaceTrackGeographicMapCellPositionFactoryInitVisitor BasePathFindingInfoFactory
global RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit = 0:i64
# jsig RaceTrackGeographicMapCellPositionFactoryInitVisitor__clinit -> i64
fn RaceTrackGeographicMapCellPositionFactoryInitVisitor__clinit ()
    returning i64
    if ((deref RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit) != 0:i64)
        return 0:i64
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackGeographicMapCellPositionFactoryInitVisitor__initFields i64 -> i64
fn RaceTrackGeographicMapCellPositionFactoryInitVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackGeographicMapCellPositionFactoryInitVisitor__init_4 i64 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMapCellPositionFactoryInitVisitor__init_4 (this p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray)
    returning i64
    let this = (jI this)
    let p_pathFindingInfoFactory = (jI p_pathFindingInfoFactory)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    local l_pathFindingInfoFactory : i64 = p_pathFindingInfoFactory
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_mapArray : i64 = p_mapArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__initFields this)
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_pathFindingInfoFactory this (deref l_pathFindingInfoFactory))
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_geographicMapInterface this (deref l_geographicMapInterface))
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_pathFindingInfo this (deref l_pathFindingInfo))
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_mapArray this (deref l_mapArray))
    local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_startLineId this (jm_getStartType_0 (deref l_raceTrackGeographicMapCellTypeFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_finishLineId this (jm_getEndType_0 (deref l_raceTrackGeographicMapCellTypeFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackGeographicMapCellPositionFactoryInitVisitor__new_4 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMapCellPositionFactoryInitVisitor__new_4 (p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray)
    returning i64
    let p_pathFindingInfoFactory = (jI p_pathFindingInfoFactory)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_mapArray = (jI p_mapArray)
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGeographicMapCellPositionFactoryInitVisitor) (deref jsize_RaceTrackGeographicMapCellPositionFactoryInitVisitor))
    (RaceTrackGeographicMapCellPositionFactoryInitVisitor__init_4 (deref this) p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO__xAllBinaryTiledLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn RaceTrackGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO__xAllBinaryTiledLayer_GeographicMapCellPosition (this p_tiledLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_tiledLayer : i64 = p_tiledLayer
    local l_cellPosition : i64 = p_cellPosition
    local l_row : i64 = (jm_getRow_0 (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = (jm_getColumn_0 (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_cellTypeId : i64 = (jr_aget (jr_aget (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray this) (deref l_row)) (deref l_column))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicCellType : i64 = (jm_getCellTypeFromMapCellTypeInt_1__hI (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface this) (deref l_cellTypeId))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_geographicCellType) == (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_startLineId this))))
            (jm_addStartPathFindingNode_2__hOO (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory this) (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo this) (deref l_cellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_geographicCellType) == (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_finishLineId this))))
            if (jt (jb ((deref l_geographicCellType) == (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_startLineId this))))
                (jm_addEndPathFindingNode_2__hOU (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory this) (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo this) (jm_getInstance_7__hOIIIIII (jm_getGeographicMapCellPositionFactoryInterface_0 (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface this)) (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface this) (jm_getColumn_0 (deref l_cellPosition)) (jm_getRow_0 (deref l_cellPosition)) (jm_getColumns_0 (deref l_tiledLayer)) (jm_getRows_0 (deref l_tiledLayer)) (jm_getCellWidth_0 (deref l_tiledLayer)) (jm_getCellHeight_0 (deref l_tiledLayer))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_addEndPathFindingNode_2__hOO (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory this) (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo this) (deref l_cellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface this))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellTypeFactory : i64 = (GeographicMapCellTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isPath_1__hU (deref l_raceTrackGeographicMapCellTypeFactory) (jm_get_1__hI (deref l_geographicMapCellTypeFactory) (deref l_geographicCellType))))
            (jm_track_1__hO__xGeographicMapCellPosition (RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0) (deref l_cellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (jgetf_logUtil (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory this)) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_BRACKET_OPEN (deref l_commonSeps))) (deref l_row)) (jgetf_BRACKET_CLOSE (deref l_commonSeps))) (jgetf_BRACKET_OPEN (deref l_commonSeps))) (deref l_column)) (jr_str "] in [")) (jr_alen (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray this))) (jgetf_BRACKET_CLOSE (deref l_commonSeps))) (jgetf_BRACKET_OPEN (deref l_commonSeps))) (jr_alen (jr_aget (RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray this) 0:i64))) (jgetf_BRACKET_CLOSE (deref l_commonSeps)))) this (jr_str "visit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


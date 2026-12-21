#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input.form
# jclass BuildingRTSFormInput extends RTSFormInput
# jfield BuildingRTSFormInput isUnitProducer buildOnPathGameNotificationEvent spotTakenGameNotificationEvent selectBuildSpotGameNotificationEvent roadCollisionGameNotificationEvent noMoneyGameNotificationEvent buildingCollisionGameNotificationEvent structureToCloseCollisionGameNotificationEvent buildingGameNotificationEvent mapEdgeGameNotificationEvent dropCellPositionHistory
global BuildingRTSFormInput__sinit = 0:i64
# jsig BuildingRTSFormInput__clinit -> i64
fn BuildingRTSFormInput__clinit ()
    returning i64
    if ((deref BuildingRTSFormInput__sinit) != 0:i64)
        return 0:i64
    BuildingRTSFormInput__sinit = 1:i64
    (RTSFormInput__clinit)
    return 0:i64
# jsig BuildingRTSFormInput__initFields i64 -> i64
fn BuildingRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingRTSFormInput__uset_dropCellPositionHistory this (DropCellPositionHistory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingRTSFormInput__init_2 i64 i64 i64 -> i64
fn BuildingRTSFormInput__init_2 (this p_groupInterface p_isUnitProducer)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    let p_isUnitProducer = (jI p_isUnitProducer)
    local l_groupInterface : i64 = p_groupInterface
    local l_isUnitProducer : i64 = p_isUnitProducer
    (RTSFormInput__init_1 this (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__initFields this)
    (BuildingRTSFormInput__uset_isUnitProducer this (deref l_isUnitProducer))
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_buildOnPathGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_BUILD_ON_PATH (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_spotTakenGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_SPOT_TAKEN (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_selectBuildSpotGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_SELECT_BUILD_SPOT (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_roadCollisionGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_ROAD_COLLISION (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_noMoneyGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NO_MONEY (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_buildingCollisionGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_BUILDING_COLLISION (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_structureToCloseCollisionGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_STRUCTURE_TO_CLOSE (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_buildingGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_BUILDING (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingRTSFormInput__uset_mapEdgeGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_MAP_EDGE (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingRTSFormInput__new_2 i64 i64 -> i64
fn BuildingRTSFormInput__new_2 (p_groupInterface p_isUnitProducer)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    let p_isUnitProducer = (jI p_isUnitProducer)
    (BuildingRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_BuildingRTSFormInput) (deref jsize_BuildingRTSFormInput))
    (BuildingRTSFormInput__init_2 (deref this) p_groupInterface p_isUnitProducer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn BuildingRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (RTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (deref l_allBinaryGameLayerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_buildOnPathGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_spotTakenGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_selectBuildSpotGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_roadCollisionGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_noMoneyGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_buildingCollisionGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_structureToCloseCollisionGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_buildingGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingRTSFormInput__uget_mapEdgeGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn BuildingRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_itemIndex = (jI p_itemIndex)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_itemIndex : i64 = p_itemIndex
    (RTSFormInput__m_process_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_buildFromMotionInput_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_itemIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingRTSFormInput__m_isPositionBlocked_0 i64 -> i64
fn BuildingRTSFormInput__m_isPositionBlocked_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isCellPositionWithDrop_1__hU (BuildingRTSFormInput__uget_dropCellPositionHistory this) (jm_getSelectedGeographicCellPosition_0 this))
# jsig BuildingRTSFormInput__m_isDemoLocked_1__pO__xABCustomItem i64 i64 -> i64
fn BuildingRTSFormInput__m_isDemoLocked_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    local l_factoryItem : i64 = (deref l_item)
    local l_layerInterfaceFactoryInterface : i64 = (jm_getLayerInterfaceFactoryInterface_0 (deref l_factoryItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isLocked_0 (LockedUtil__s_getInstance_0))) and (jt (jm_isDemoLocked_0 (deref l_layerInterfaceFactoryInterface))))))
        return 1:i64
    else
        return 0:i64
# jsig BuildingRTSFormInput__m_buildFromMotionInput_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 -> i64
fn BuildingRTSFormInput__m_buildFromMotionInput_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_itemIndex = (jI p_itemIndex)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_itemIndex : i64 = p_itemIndex
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BuildingRTSFormInput__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jr_str "buildFromMotionInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerManager) == 0:i64)))
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_geographicMapCompositeInterface : i64 = (deref l_layerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDemoLocked_1__hO__xABCustomItem this (deref l_item)))
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireWithColor_1__hU (LockedFeatureNotificationUtil__s_getInstance_0) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_geographicMapCellPosition : i64 = (jm_getSelectedGeographicCellPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        if (jt (jnot (jm_isPositionBlocked_0 this)))
            local l_geographicMapCellType : i64 = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMapInterface) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_geographicMapInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jnot (jm_isPath_1__hO__xGeographicMapCellType (deref l_raceTrackGeographicMapCellTypeFactory) (deref l_geographicMapCellType))))
                if (jt (jb ((jr_aget (BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex)) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
                    (jr_aset (BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (jm_getInstance_3__hOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition this (deref l_layerManager) (deref l_item) (deref l_geographicMapCellPosition)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    local l_positionedLayer : i64 = (jr_aget (BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    local l_cellPoint : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setPosition_3__hIII (deref l_positionedLayer) (jm_getX_0 (deref l_cellPoint)) (jm_getY_0 (deref l_cellPoint)) (jm_getZ_0 (deref l_cellPoint)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_update_1__hO__xBasicGeographicMap (jgetf_geographicMapCellPositionAreaBase (deref l_positionedLayer)) (deref l_geographicMapInterface))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                local l_rtsLayer : i64 = (jr_aget (BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_attemptBuild_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_rtsLayer) (deref l_itemIndex))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                    (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_buildOnPathGameNotificationEvent this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        else
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_spotTakenGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_selectBuildSpotGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig BuildingRTSFormInput__m_attemptBuild_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int i64 i64 i64 i64 i64 -> i64
fn BuildingRTSFormInput__m_attemptBuild_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int (this p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_itemIndex = (jI p_itemIndex)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_itemIndex : i64 = p_itemIndex
    (jm_putF_3__hSOS (BuildingRTSFormInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Layer: ")) (jm_toString_1__hO__xRTSLayer (StringUtil__s_getInstance_0) (deref l_layerInterface)))) this (jr_str "attemptBuild"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_layerInterface))
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isBuildAttemptValid_2__hOO__xRTSPlayerLayerInterface_RTSLayer this (deref l_rtsPlayerLayerInterface) (deref l_layerInterface))))
        return 0:i64
    local l_geographicMapCellType : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_occupyList)) - 1:i64))
    local jfirst_N93328 : bool = true
    loop ()
        if (not (deref jfirst_N93328))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N93328 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_geographicMapCompositeInterface : i64 = (deref l_layerManager)
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_geographicMapCellType = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMapInterface) (jm_get_1__hI (deref l_occupyList) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isPath_1__hO__xGeographicMapCellType (deref l_raceTrackGeographicMapCellTypeFactory) (deref l_geographicMapCellType)))
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_roadCollisionGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cost : i64 = (jm_getCost_0 (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_capital : i64 = (jm_getCapital_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Trying to Build: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " for: $"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_cost))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " with "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getTotalMoney_0 (deref l_capital)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BuildingRTSFormInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "attemptBuild"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cost) <= (jm_getTotalMoney_0 (deref l_capital)))))
        (jm_construct_1__hO__xRTSPlayerLayerInterface (deref l_layerInterface) (deref l_rtsPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeMoney_1__hI (deref l_capital) (deref l_cost))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    else
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_noMoneyGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
# jsig BuildingRTSFormInput__m_isBuildAttemptValid_2__pOO__xRTSPlayerLayerInterface_RTSLayer i64 i64 i64 -> i64
fn BuildingRTSFormInput__m_isBuildAttemptValid_2__pOO__xRTSPlayerLayerInterface_RTSLayer (this p_rtsPlayerLayerInterface p_layerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerInterface = (jI p_layerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerInterface : i64 = p_layerInterface
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_layerInterface))
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (BuildingRTSFormInput__uget_dropCellPositionHistory this) (deref l_occupyList)))
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_buildingCollisionGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if (jt (jb ((jt (BuildingRTSFormInput__uget_isUnitProducer this)) and (jt (jm_anyCellPositionWithDrop_1__hU (BuildingRTSFormInput__uget_dropCellPositionHistory this) (jm_getSurroundingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea)))))))
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_structureToCloseCollisionGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    else
        if (jt (jm_isSurroundingCellsOffMap_1__hO__xRTSLayer this (deref l_layerInterface)))
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_mapEdgeGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    return 1:i64
# jsig BuildingRTSFormInput__m_add_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer i64 i64 i64 i64 -> i64
fn BuildingRTSFormInput__m_add_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer (this p_rtsPlayerLayerInterface p_layerManager p_layerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_layerInterface))
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAll_2__hOO__xBasicArrayList_RTSLayer (BuildingRTSFormInput__uget_dropCellPositionHistory this) (deref l_occupyList) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsPlayerGameInput : i64 = (jm_getPlayerGameInput_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedRTSLayer_2__hOU (deref l_rtsPlayerGameInput) (deref l_layerInterface) (jm_getSelectedGeographicCellPosition_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_layerManager) (jr_strOf (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (BuildingSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
        (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingRTSFormInput__uget_buildingGameNotificationEvent this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BuildingRTSFormInput__m_isSurroundingCellsOffMap_1__pO__xRTSLayer i64 i64 -> i64
fn BuildingRTSFormInput__m_isSurroundingCellsOffMap_1__pO__xRTSLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_layerInterface))
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_surroundList : i64 = (jm_getSurroundingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_occupySize : i64 = (jm_size_0 (deref l_occupyList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_surroundSize : i64 = (jm_size_0 (deref l_surroundList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "occupySize: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_occupySize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " surroundSize: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_surroundSize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " surroundList: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (StringUtil__s_getInstance_0) (deref l_surroundList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BuildingRTSFormInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isSurroundingCellsOffMap"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isSurroundOffMap : i64 = 0:i64
    if (jt (jb ((jt (jb ((deref l_occupySize) == 1:i64))) and (jt (jb ((deref l_surroundSize) != 8:i64))))))
        l_isSurroundOffMap = 1:i64
        _;
    else
        if (jt (jb ((jt (jb ((deref l_occupySize) == 4:i64))) and (jt (jb ((deref l_surroundSize) != 12:i64))))))
            l_isSurroundOffMap = 1:i64
            _;
        _;
    if (jt (jb ((jt (jb ((deref l_occupySize) == 0:i64))) or (jt (deref l_isSurroundOffMap)))))
        return 1:i64
    else
        return 0:i64


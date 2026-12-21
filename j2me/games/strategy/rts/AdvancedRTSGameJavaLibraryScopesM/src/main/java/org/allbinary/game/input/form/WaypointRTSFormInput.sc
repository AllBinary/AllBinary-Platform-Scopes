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
# jpackage org.allbinary.game.input.form
# jclass WaypointRTSFormInput extends RTSFormInput
# jfield WaypointRTSFormInput WAYPOINT_EVENT dragToSpotGameNotificationEvent spotTakenGameNotificationEvent buildingCollisionGameNotificationEvent roadCollisionGameNotificationEvent newWaypointGameNotificationEvent noMoneyGameNotificationEvent isPrimaryWaypointCreator stickyAssociatedRtsLayer
global WaypointRTSFormInput__sinit = 0:i64
# jsig WaypointRTSFormInput__clinit -> i64
fn WaypointRTSFormInput__clinit ()
    returning i64
    if ((deref WaypointRTSFormInput__sinit) != 0:i64)
        return 0:i64
    WaypointRTSFormInput__sinit = 1:i64
    (RTSFormInput__clinit)
    return 0:i64
# jsig WaypointRTSFormInput__initFields i64 -> i64
fn WaypointRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointRTSFormInput__uset_WAYPOINT_EVENT this (RTSLayerEvent__new_1 (NullRTSLayer__sget_NULL_RTS_LAYER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_stickyAssociatedRtsLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRTSFormInput__init_2 i64 i64 i64 -> i64
fn WaypointRTSFormInput__init_2 (this p_groupInterface p_isPrimaryWaypointCreator)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    let p_isPrimaryWaypointCreator = (jI p_isPrimaryWaypointCreator)
    local l_groupInterface : i64 = p_groupInterface
    local l_isPrimaryWaypointCreator : i64 = p_isPrimaryWaypointCreator
    (RTSFormInput__init_1 this (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__initFields this)
    (WaypointRTSFormInput__uset_isPrimaryWaypointCreator this (deref l_isPrimaryWaypointCreator))
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_dragToSpotGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_DRAG_TO_SPOT (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_spotTakenGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_SPOT_TAKEN (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_buildingCollisionGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_BUILDING_COLLISION (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_roadCollisionGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_ROAD_COLLISION (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_newWaypointGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NEW_WAYPOINT (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_noMoneyGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NO_MONEY (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRTSFormInput__new_2 i64 i64 -> i64
fn WaypointRTSFormInput__new_2 (p_groupInterface p_isPrimaryWaypointCreator)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    let p_isPrimaryWaypointCreator = (jI p_isPrimaryWaypointCreator)
    (WaypointRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_WaypointRTSFormInput) (deref jsize_WaypointRTSFormInput))
    (WaypointRTSFormInput__init_2 (deref this) p_groupInterface p_isPrimaryWaypointCreator)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn WaypointRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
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
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_dragToSpotGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_spotTakenGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_buildingCollisionGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_roadCollisionGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_newWaypointGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (WaypointRTSFormInput__uget_noMoneyGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint i64 i64 i64 i64 i64 -> i64
fn WaypointRTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_point = (jI p_point)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_point : i64 = p_point
    (RTSFormInput__m_process_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isStickyItemSelected_0 this)) or (jt (jb ((deref l_associatedRtsLayer) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))))))
        if (jt (jb ((jt (jm_isStickyItemSelected_0 this)) and (jt (jb ((deref l_associatedRtsLayer) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))))))
            local l_geographicMapCompositeInterface : i64 = (deref l_layerManager)
            local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_x : i64 = (ji ((jm_getX_0 (deref l_point)) + (jm_getXP_0 (deref l_allBinaryTiledLayer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (ji ((jm_getY_0 (deref l_point)) + (jm_getYP_0 (deref l_allBinaryTiledLayer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_geographicMapCellPosition : i64 = (jm_getCellPositionAtXY_2__hII (deref l_geographicMapInterface) (deref l_x) (deref l_y))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_processCellPosition_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_GeographicMapCellPosition this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_dragToSpotGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_spotTakenGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WaypointRTSFormInput__m_processCellPosition_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn WaypointRTSFormInput__m_processCellPosition_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_GeographicMapCellPosition (this p_rtsPlayerLayerInterface p_layerManager p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_itemIndex : i64 = (jm_getSelectedStickyItemIndex_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_aget (WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex)) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jr_aset (WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (jm_getInstance_3__hOUO this (deref l_layerManager) (jm_getSelectedStickyItem_0 this) (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_cellPoint : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rtsLayer : i64 = (jr_aget (WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPosition_3__hIII (deref l_rtsLayer) (jm_getX_0 (deref l_cellPoint)) (jm_getY_0 (deref l_cellPoint)) (jm_getZP_0 (deref l_rtsLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCompositeInterface : i64 = (jgetf_allBinaryGameLayerManagerP (deref l_rtsLayer))
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_1__hO__xBasicGeographicMap (jgetf_geographicMapCellPositionAreaBase (deref l_rtsLayer)) (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_attemptBuild_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (jr_aget (WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex)) (deref l_itemIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn WaypointRTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_index = (jI p_index)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_index : i64 = p_index
    (jm_putF_3__hSOS (WaypointRTSFormInput__uget_logUtil this) (jr_concat (jr_str "Set Sticking Item: ") (jr_strOf (deref l_item))) this (jr_str "processSticky"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedStickyItem_1__hO__xABCustomItem this (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedStickyItemIndex_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStickyItemSelected_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointRTSFormInput__uset_stickyAssociatedRtsLayer this (deref l_associatedRtsLayer))
    (jm_put_2__hUO (jm_getHashtable_0 this) (Layer__sget_ID) (deref l_associatedRtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointRTSFormInput__m_attemptBuild_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int i64 i64 i64 i64 i64 -> i64
fn WaypointRTSFormInput__m_attemptBuild_4__pOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int (this p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex)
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
    (jm_putF_3__hSOS (WaypointRTSFormInput__uget_logUtil this) (jr_concat (jr_str "Layer: ") (jr_strOf (deref l_layerInterface))) this (jr_str "attemptBuild"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerInterface) == 0:i64)))
        (jm_put_4__hSOSO (WaypointRTSFormInput__uget_logUtil this) (jr_str "Layer was null") this (jr_str "attemptBuild") (Exception__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_layerInterface))
    local l_list : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (DropCellPositionHistory__s_getInstance_0) (deref l_list))) or (jt (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (WaypointCellPositionHistory__s_getInstance_0) (deref l_list))))))
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_buildingCollisionGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (deref l_layerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellType : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N93664 : bool = true
    loop ()
        jfirst_N93664 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_geographicMapCellType = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMapInterface) (jm_get_1__hI (deref l_list) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isPath_1__hO__xGeographicMapCellType (deref l_raceTrackGeographicMapCellTypeFactory) (deref l_geographicMapCellType)))
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_roadCollisionGameNotificationEvent this))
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
    (jm_putF_3__hSOS (WaypointRTSFormInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "attemptBuild"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cost) <= (jm_getTotalMoney_0 (deref l_capital)))))
        (jm_construct_1__hO__xRTSPlayerLayerInterface (deref l_layerInterface) (deref l_rtsPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeMoney_1__hI (deref l_capital) (deref l_cost))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addList_2__hOO__xBasicArrayList_RTSLayer (WaypointCellPositionHistory__s_getInstance_0) (deref l_list) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCellPosition : i64 = (jm_getCellPositionAtXY_2__hII (deref l_geographicMapInterface) (jm_getXP_0 (deref l_layerInterface)) (jm_getYP_0 (deref l_layerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_waypointLayer : i64 = (deref l_layerInterface)
        (jm_addWayPoint_1__hO__xWaypointLayer this (deref l_waypointLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rtsPlayerGameInput : i64 = (jm_getPlayerGameInput_0 (deref l_rtsPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRTSLayer_2__hOO__xRTSLayer_GeographicMapCellPosition (deref l_rtsPlayerGameInput) (deref l_layerInterface) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_advancedRTSPlayerLayerInterface : i64 = (deref l_rtsPlayerLayerInterface)
        (jm_addWaypoint_1__hO__xRTSLayer (jm_getAdvancedPlayerOwnedRTSLayers_0 (deref l_advancedRTSPlayerLayerInterface)) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1 (deref l_layerManager) (jr_strOf (deref l_layerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_waypointAvancedRTSGameLayer : i64 = (deref l_waypointLayer)
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (jm_getSound_0 (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (deref l_waypointAvancedRTSGameLayer)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_newWaypointGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 1:i64
    else
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (WaypointRTSFormInput__uget_noMoneyGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
# jsig WaypointRTSFormInput__m_addWayPoint_1__pO__xWaypointLayer i64 i64 -> i64
fn WaypointRTSFormInput__m_addWayPoint_1__pO__xWaypointLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_stickyAssociatedAdvandedRtsLayer : i64 = (WaypointRTSFormInput__uget_stickyAssociatedRtsLayer this)
    local l_list : i64 = (jm_getOwnedWaypointList_0 (jm_getWaypointBehavior_0 (deref l_stickyAssociatedAdvandedRtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_destroyAndClear_1__hO__xBasicArrayList (RTSLayerUtil__s_getInstance_0) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xWaypointLayer (deref l_list) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (WaypointRTSFormInput__uget_isPrimaryWaypointCreator this))
        (jm_setWaypointLayer_1__hO__xWaypointLayer (PrimaryWaypointHelper__s_getInstance_0) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setRtsLayer_1__hO__xWaypointLayer (WaypointRTSFormInput__uget_WAYPOINT_EVENT this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (WaypointEventHandlerFactory__s_getInstance_1__hU (jr_aget (jm_getGroupInterface_0 (deref l_layerInterface)) 0:i64)) (WaypointRTSFormInput__uget_WAYPOINT_EVENT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


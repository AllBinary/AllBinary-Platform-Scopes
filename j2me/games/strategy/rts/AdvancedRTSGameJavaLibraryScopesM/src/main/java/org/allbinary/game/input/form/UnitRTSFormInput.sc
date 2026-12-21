#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.input.form
# jclass UnitRTSFormInput extends RTSFormInput
# jfield UnitRTSFormInput noMoneyGameNotificationEvent newUnitGameNotificationEvent
global UnitRTSFormInput__sinit = 0:i64
global UnitRTSFormInput__sv_DECAL_ID = 0:i64
# jsig UnitRTSFormInput__sget_DECAL_ID -> i64
fn UnitRTSFormInput__sget_DECAL_ID ()
    returning i64
    (UnitRTSFormInput__clinit)
    return (deref UnitRTSFormInput__sv_DECAL_ID)
# jsig UnitRTSFormInput__sset_DECAL_ID i64 -> i64
fn UnitRTSFormInput__sset_DECAL_ID (v)
    returning i64
    let v = (jI v)
    (UnitRTSFormInput__clinit)
    UnitRTSFormInput__sv_DECAL_ID = v
    return v
# jsig UnitRTSFormInput__clinit -> i64
fn UnitRTSFormInput__clinit ()
    returning i64
    if ((deref UnitRTSFormInput__sinit) != 0:i64)
        return 0:i64
    UnitRTSFormInput__sinit = 1:i64
    (RTSFormInput__clinit)
    UnitRTSFormInput__sv_DECAL_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 23:i64)
    return 0:i64
# jsig UnitRTSFormInput__initFields i64 -> i64
fn UnitRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnitRTSFormInput__init_1 i64 i64 -> i64
fn UnitRTSFormInput__init_1 (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    (RTSFormInput__init_1 this (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitRTSFormInput__initFields this)
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitRTSFormInput__uset_noMoneyGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NO_MONEY (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitRTSFormInput__uset_newUnitGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NEW_UNIT (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (jm_getHashtable_0 this) (WorkWaypoint__sget_ID) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 50:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitRTSFormInput__new_1 i64 -> i64
fn UnitRTSFormInput__new_1 (p_groupInterface)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    (UnitRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_UnitRTSFormInput) (deref jsize_UnitRTSFormInput))
    (UnitRTSFormInput__init_1 (deref this) p_groupInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn UnitRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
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
    (jm_setBasicColorP_1__hU (UnitRTSFormInput__uget_noMoneyGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (UnitRTSFormInput__uget_newUnitGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn UnitRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex)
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
    local l_associatedRtsLayer2 : i64 = (deref l_associatedRtsLayer)
    local l_geographicMapCellPositionArea : i64 = (jgetf_geographicMapCellPositionAreaBase (deref l_associatedRtsLayer2))
    local l_geographicMapCellPosition : i64 = (jm_getNextSurroundingGeographicMapCellPosition_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUO (jm_getHashtable_0 this) (Layer__sget_ID) (deref l_associatedRtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hOU (jm_getHashtable_0 this) (UnitRTSFormInput__sget_DECAL_ID) (jm_getDecalBasicColor_0 (deref l_rtsPlayerLayerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_aget (UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex)) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jr_aset (UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (jm_getInstance_3__hOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition this (deref l_layerManager) (deref l_item) (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_selectedCellPoint : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_positionedLayer : i64 = (jr_aget (UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPosition_3__hIII (deref l_positionedLayer) (jm_getX_0 (deref l_selectedCellPoint)) (jm_getY_0 (deref l_selectedCellPoint)) (jm_getZP_0 (deref l_positionedLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCompositeInterface : i64 = (jgetf_allBinaryGameLayerManagerP (deref l_positionedLayer))
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_1__hO__xBasicGeographicMap (jgetf_geographicMapCellPositionAreaBase (deref l_positionedLayer)) (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_cellPoint : i64 = (jm_getMidPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsLayer : i64 = (jr_aget (UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_3__hIII (deref l_rtsLayer) (ji ((jm_getX_0 (deref l_cellPoint)) - (jm_getHalfWidth_0 (deref l_rtsLayer)))) (ji ((jm_getY_0 (deref l_cellPoint)) - (jm_getHalfHeight_0 (deref l_rtsLayer)))) (jm_getZP_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_attemptBuild_5__hOOOOI__xRTSLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int this (deref l_associatedRtsLayer2) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_rtsLayer) (deref l_itemIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitRTSFormInput__m_attemptBuild_5__pOOOOI__xRTSLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int i64 i64 i64 i64 i64 i64 -> i64
fn UnitRTSFormInput__m_attemptBuild_5__pOOOOI__xRTSLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_itemIndex = (jI p_itemIndex)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_itemIndex : i64 = p_itemIndex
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
    (jm_putF_3__hSOS (UnitRTSFormInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "attemptBuild"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cost) <= (jm_getTotalMoney_0 (deref l_capital)))))
        (jm_construct_1__hO__xRTSPlayerLayerInterface (deref l_layerInterface) (deref l_rtsPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_itemIndex) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (BuildingSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeMoney_1__hI (deref l_capital) (deref l_cost))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_set_2__hOO__xUnitLayer_AdvancedRTSGameLayer (AssignWaypointsUtil__s_getInstance_0) (deref l_layerInterface) (deref l_associatedRtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendAt_2__hOI__xRTSLayer_int (deref l_layerManager) (deref l_layerInterface) (PlayersSingletonFactory__sget_total))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_advancedRTSPlayerLayerInterface : i64 = (deref l_rtsPlayerLayerInterface)
        local l_advancedPlayerOwnedRTSLayers : i64 = (jm_getAdvancedPlayerOwnedRTSLayers_0 (deref l_advancedRTSPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addUnit_1__hO__xRTSLayer (deref l_advancedPlayerOwnedRTSLayers) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (UnitRTSFormInput__uget_newUnitGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (UnitRTSFormInput__uget_noMoneyGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64


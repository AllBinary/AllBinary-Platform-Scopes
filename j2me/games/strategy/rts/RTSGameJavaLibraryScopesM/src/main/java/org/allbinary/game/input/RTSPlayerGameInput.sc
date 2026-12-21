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
# jpackage org.allbinary.game.input
# jclass RTSPlayerGameInput extends PlayerGameInput
# jfield RTSPlayerGameInput inputProcessorArray removeInputProcessorArray inputList isSingleKeyProcessing gameCanvas motionGestureInputList scrollPlayerGameInput selectedRTSLayerPlayerGameInput towerInfoPaintable rtsPlayerLayerInterface layerPositionFinderInterface selectedRtsFormInput
global RTSPlayerGameInput__sinit = 0:i64
# jsig RTSPlayerGameInput__clinit -> i64
fn RTSPlayerGameInput__clinit ()
    returning i64
    if ((deref RTSPlayerGameInput__sinit) != 0:i64)
        return 0:i64
    RTSPlayerGameInput__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig RTSPlayerGameInput__initFields i64 -> i64
fn RTSPlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    (RTSPlayerGameInput__uset_inputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_removeInputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_isSingleKeyProcessing this (jb ((jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0)))) or (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_PRESS (InputFeatureFactory__s_getInstance_0)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_motionGestureInputList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_selectedRtsFormInput this (NullRTSFormInputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSPlayerGameInput__init_7 (this p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_inputList = (jI p_inputList)
    let p_playerInputId = (jI p_playerInputId)
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerPositionFinderInterface = (jI p_layerPositionFinderInterface)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    local l_gameCanvas : i64 = p_gameCanvas
    local l_inputList : i64 = p_inputList
    local l_playerInputId : i64 = p_playerInputId
    local l_towerInfoPaintable : i64 = p_towerInfoPaintable
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerPositionFinderInterface : i64 = p_layerPositionFinderInterface
    local l_selectRTSLayerVisitorFactoryInterface : i64 = p_selectRTSLayerVisitorFactoryInterface
    (PlayerGameInput__init_3 this (deref l_inputList) (BasicArrayListD__new_0) (deref l_playerInputId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__initFields this)
    (jm_initInputProcessors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_gameCanvas this (deref l_gameCanvas))
    (RTSPlayerGameInput__uset_inputList this (deref l_inputList))
    (RTSPlayerGameInput__uset_towerInfoPaintable this (deref l_towerInfoPaintable))
    (RTSPlayerGameInput__uset_rtsPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    (RTSPlayerGameInput__uset_selectedRTSLayerPlayerGameInput this (SelectedRTSLayersPlayerGameInput__new_5 (jm_getRTSLayerInfoPaintable_0 this) (jm_getRtsPlayerLayerInterface_0 this) (RTSPlayerGameInput__uget_inputList this) (deref l_playerInputId) (deref l_selectRTSLayerVisitorFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((RTSPlayerGameInput__uget_rtsPlayerLayerInterface this) != (NullRTSLayer__sget_NULL_RTS_LAYER))))
        (jm_setSelectedRtsFormInput_1__hU this (jm_getRTSFormInput_0 (RTSPlayerGameInput__uget_rtsPlayerLayerInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (RTSPlayerGameInput__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_scrollPlayerGameInput this (ScrollMapPlayerGameInput__new_3 (deref l_geographicMapInterface) (RTSPlayerGameInput__uget_inputList this) (deref l_playerInputId)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_layerPositionFinderInterface this (deref l_layerPositionFinderInterface))
    return 0:i64
# jsig RTSPlayerGameInput__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSPlayerGameInput__new_7 (p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    let p_inputList = (jI p_inputList)
    let p_playerInputId = (jI p_playerInputId)
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerPositionFinderInterface = (jI p_layerPositionFinderInterface)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    (RTSPlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_RTSPlayerGameInput) (deref jsize_RTSPlayerGameInput))
    (RTSPlayerGameInput__init_7 (deref this) p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn RTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager (RTSPlayerGameInput__uget_selectedRTSLayerPlayerGameInput this) (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((RTSPlayerGameInput__uget_selectedRtsFormInput this) != (NullRTSFormInputFactory__s_getInstance_0))))
        (jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager (RTSPlayerGameInput__uget_selectedRtsFormInput this) (deref l_allBinaryGameLayerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RTSPlayerGameInput__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn RTSPlayerGameInput__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    loop ()
        (jm_putF_3__hSOS (RTSPlayerGameInput__uget_logUtil this) (jgetf_START (RTSPlayerGameInput__uget_commonStrings this)) this (jr_str "onDisplayChangeEvent"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_0 (jm_getRTSLayerInfoPaintable_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RTSPlayerGameInput__uget_logUtil this) (jgetf_EXCEPTION (RTSPlayerGameInput__uget_commonStrings this)) this (jr_str "onDisplayChangeEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_left_0 i64 -> i64
fn RTSPlayerGameInput__m_left_0 (this)
    returning i64
    let this = (jI this)
    (jm_processInputKey_1__hU (jm_getCurrentScrollSelectionForm_0 (RTSPlayerGameInput__uget_rtsPlayerLayerInterface this)) (Canvas__sget_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_right_0 i64 -> i64
fn RTSPlayerGameInput__m_right_0 (this)
    returning i64
    let this = (jI this)
    (jm_processInputKey_1__hU (jm_getCurrentScrollSelectionForm_0 (RTSPlayerGameInput__uget_rtsPlayerLayerInterface this)) (Canvas__sget_RIGHT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_initInputProcessors_0 i64 -> i64
fn RTSPlayerGameInput__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (jr_aset (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_LEFT) (RTSPlayerLeftGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM0) (jr_aget (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_LEFT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_RIGHT) (RTSPlayerRightGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_POUND) (jr_aget (RTSPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_RIGHT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1) (RTSPlayerFireGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM3) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM3) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_LEFT) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_RIGHT) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM0) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_POUND) (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (Canvas__sget_KEY_NUM1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorUtil__s_init_1__hA (RTSPlayerGameInput__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorUtil__s_init_1__hA (RTSPlayerGameInput__uget_removeInputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    loop ()
        (jm_processMotionInput_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (RTSPlayerGameInput__uget_inputList this))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N97815 : bool = true
        loop ()
            if (not (deref jfirst_N97815))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N97815 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_gameKeyEvent : i64 = (jm_get_1__hI (RTSPlayerGameInput__uget_inputList this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_key = (jm_getKey_0 (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processInputKey_1__hI (jm_getScrollPlayerGameInput_0 this) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processInputKey_1__hI (jm_getSelectedBuildingPlayerGameInput_0 this) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processEvent_2__hOO__xAllBinaryLayerManager_GameKeyEvent (jr_aget (RTSPlayerGameInput__uget_inputProcessorArray this) (deref l_key)) (deref l_layerManager) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processEvent_2__hOO__xAllBinaryLayerManager_GameKeyEvent (jr_aget (RTSPlayerGameInput__uget_removeInputProcessorArray this) (deref l_key)) (deref l_layerManager) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isIsSingleKeyProcessing_0 this))
            (jm_clear_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_update_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RTSPlayerGameInput__uget_logUtil this) (jgetf_EXCEPTION (RTSPlayerGameInput__uget_commonStrings this)) this (jgetf_PROCESS_INPUT (RTSPlayerGameInput__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_processMotionInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSPlayerGameInput__m_processMotionInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig RTSPlayerGameInput__m_select_1__pO__xMotionGestureEvent i64 i64 -> i64
fn RTSPlayerGameInput__m_select_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    local l_point : i64 = (jm_getCurrentPoint_0 (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (RTSPlayerGameInput__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    local l_geographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_layer : i64 = (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (RTSPlayerGameInput__uget_layerPositionFinderInterface this) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_layer) == (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))))
            l_layer = (CollidableDestroyableDamageableLayer__s_getNullInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_geographicMapCellPosition = (jm_getCellPositionAtXY_2__hII (deref l_geographicMapInterface) (jm_getXP_0 (deref l_layer)) (jm_getYP_0 (deref l_layer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_foundRTSLayer : i64 = (deref l_layer)
        (jm_setSelectedRTSLayer_2__hOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition this (deref l_foundRTSLayer) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (RTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Off Of Map -")) (jgetf_WIDTH_LABEL (deref l_commonLabels))) (jm_getWidth_0 (deref l_allBinaryTiledLayer))) (jgetf_HEIGHT_LABEL (deref l_commonLabels))) (jm_getHeight_0 (deref l_allBinaryTiledLayer)))) this (jr_str "select"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn RTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition (this p_rtsLayer p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_rtsLayer : i64 = p_rtsLayer
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jm_setSelectedRTSLayer_1__hO__xCollidableDestroyableDamageableLayer (jm_getSelectedBuildingPlayerGameInput_0 this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSPlayerGameInput__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RTSPlayerGameInput__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_geographicMapCellPosition : i64 = (jm_getSelectedGeographicCellPosition_0 (jm_getSelectedRtsFormInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (RTSPlayerGameInput__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jgetf_GREEN (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getPaintSelectedRTSLayersList_0 (jm_getSelectedBuildingPlayerGameInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = 0:i64
    local l_height : i64 = 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
        local jfirst_N100344 : bool = true
        loop ()
            if (not (deref jfirst_N100344))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N100344 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            local l_rtsLayer : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_width = (jm_getWidth_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            l_height = (jm_getHeight_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawRect_4__hIIII (deref l_graphics) (ji ((jm_getXP_0 (deref l_rtsLayer)) - (jm_getXP_0 (deref l_allBinaryTiledLayer)))) (ji ((jm_getYP_0 (deref l_rtsLayer)) - (jm_getYP_0 (deref l_allBinaryTiledLayer)))) (deref l_width) (deref l_height))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
            local l_point : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_width = (jm_getCellWidth_0 (deref l_allBinaryTiledLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_height = (jm_getCellHeight_0 (deref l_allBinaryTiledLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_drawRect_4__hIIII (deref l_graphics) (ji ((jm_getX_0 (deref l_point)) - (jm_getXP_0 (deref l_allBinaryTiledLayer)))) (ji ((jm_getY_0 (deref l_point)) - (jm_getYP_0 (deref l_allBinaryTiledLayer)))) (deref l_width) (deref l_height))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig RTSPlayerGameInput__m_updatePaintable_0 i64 -> i64
fn RTSPlayerGameInput__m_updatePaintable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSPlayerGameInput__m_getSelectedBuildingPlayerGameInput_0 i64 -> i64
fn RTSPlayerGameInput__m_getSelectedBuildingPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_selectedRTSLayerPlayerGameInput this)
# jsig RTSPlayerGameInput__m_getSelectedRtsFormInput_0 i64 -> i64
fn RTSPlayerGameInput__m_getSelectedRtsFormInput_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_selectedRtsFormInput this)
# jsig RTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO__xRTSFormInput i64 i64 -> i64
fn RTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO__xRTSFormInput (this p_selectedRtsFormInput)
    returning i64
    let this = (jI this)
    let p_selectedRtsFormInput = (jI p_selectedRtsFormInput)
    local l_selectedRtsFormInput : i64 = p_selectedRtsFormInput
    (jm_putF_3__hSOS (RTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "RTSFormInput: ")) (jm_toString_1__hO__xRTSFormInput (StringUtil__s_getInstance_0) (deref l_selectedRtsFormInput)))) this (jr_str "setSelectedRtsFormInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__uset_selectedRtsFormInput this (deref l_selectedRtsFormInput))
    return 0:i64
# jsig RTSPlayerGameInput__m_getRtsPlayerLayerInterface_0 i64 -> i64
fn RTSPlayerGameInput__m_getRtsPlayerLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_rtsPlayerLayerInterface this)
# jsig RTSPlayerGameInput__m_getRTSLayerInfoPaintable_0 i64 -> i64
fn RTSPlayerGameInput__m_getRTSLayerInfoPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_towerInfoPaintable this)
# jsig RTSPlayerGameInput__m_getMotionGestureInputList_0 i64 -> i64
fn RTSPlayerGameInput__m_getMotionGestureInputList_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_motionGestureInputList this)
# jsig RTSPlayerGameInput__m_getGameCanvas_0 i64 -> i64
fn RTSPlayerGameInput__m_getGameCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_gameCanvas this)
# jsig RTSPlayerGameInput__m_isIsSingleKeyProcessing_0 i64 -> i64
fn RTSPlayerGameInput__m_isIsSingleKeyProcessing_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_isSingleKeyProcessing this)
# jsig RTSPlayerGameInput__m_getScrollPlayerGameInput_0 i64 -> i64
fn RTSPlayerGameInput__m_getScrollPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (RTSPlayerGameInput__uget_scrollPlayerGameInput this)


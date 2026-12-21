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
# jclass HumanRTSPlayerGameInput extends RTSPlayerGameInput implements BaseMotionGestureEventListener
# jfield HumanRTSPlayerGameInput isDragging gameStateFactory rectangleCollisionUtil touchMotionGestureFactory PRESSED RELEASED touchButtonsBuilderFactory notYoursGameNotificationEvent selectedRtsLayer startPoint endPoint POSSIBLE AT METHOD ADDING SPACE multiSelectPaintable
global HumanRTSPlayerGameInput__sinit = 0:i64
# jsig HumanRTSPlayerGameInput__clinit -> i64
fn HumanRTSPlayerGameInput__clinit ()
    returning i64
    if ((deref HumanRTSPlayerGameInput__sinit) != 0:i64)
        return 0:i64
    HumanRTSPlayerGameInput__sinit = 1:i64
    (RTSPlayerGameInput__clinit)
    return 0:i64
# jsig HumanRTSPlayerGameInput__initFields i64 -> i64
fn HumanRTSPlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    (HumanRTSPlayerGameInput__uset_isDragging this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_rectangleCollisionUtil this (RectangleCollisionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_touchMotionGestureFactory this (TouchMotionGestureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_PRESSED this (jgetf_PRESSED (HumanRTSPlayerGameInput__uget_touchMotionGestureFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_RELEASED this (jgetf_RELEASED (HumanRTSPlayerGameInput__uget_touchMotionGestureFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_selectedRtsLayer this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_startPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_endPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_POSSIBLE this (jr_str "Possible: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_AT this (jr_str "At: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_METHOD this (jr_str "makeSelection"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_ADDING this (jr_str "Adding: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_SPACE this (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_multiSelectPaintable this (MultiSelectPaintable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HumanRTSPlayerGameInput__init_8 (this p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_inputList = (jI p_inputList)
    let p_playerInputId = (jI p_playerInputId)
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerPositionFinderInterface = (jI p_layerPositionFinderInterface)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    let p_touchButtonsBuilderFactory = (jI p_touchButtonsBuilderFactory)
    local l_gameCanvas : i64 = p_gameCanvas
    local l_inputList : i64 = p_inputList
    local l_playerInputId : i64 = p_playerInputId
    local l_towerInfoPaintable : i64 = p_towerInfoPaintable
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerPositionFinderInterface : i64 = p_layerPositionFinderInterface
    local l_selectRTSLayerVisitorFactoryInterface : i64 = p_selectRTSLayerVisitorFactoryInterface
    local l_touchButtonsBuilderFactory : i64 = p_touchButtonsBuilderFactory
    (RTSPlayerGameInput__init_7 this (deref l_gameCanvas) (deref l_inputList) (deref l_playerInputId) (deref l_towerInfoPaintable) (deref l_rtsPlayerLayerInterface) (deref l_layerPositionFinderInterface) (deref l_selectRTSLayerVisitorFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__initFields this)
    (HumanRTSPlayerGameInput__uset_touchButtonsBuilderFactory this (deref l_touchButtonsBuilderFactory))
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HumanRTSPlayerGameInput__uset_notYoursGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NOT_YOURS (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (BasicMotionGesturesHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HumanRTSPlayerGameInput__new_8 (p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    let p_inputList = (jI p_inputList)
    let p_playerInputId = (jI p_playerInputId)
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerPositionFinderInterface = (jI p_layerPositionFinderInterface)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    let p_touchButtonsBuilderFactory = (jI p_touchButtonsBuilderFactory)
    (HumanRTSPlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_HumanRTSPlayerGameInput) (deref jsize_HumanRTSPlayerGameInput))
    (HumanRTSPlayerGameInput__init_8 (deref this) p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HumanRTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapCompositeInterface : i64 = (deref l_allBinaryGameLayerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (HumanRTSPlayerGameInput__uget_notYoursGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_processDraggingMotionInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_processDraggingMotionInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    local l_motionGestureEvent : i64 = (jm_get_1__hI (jm_getMotionGestureInputList_0 this) (ji ((jm_size_0 (jm_getMotionGestureInputList_0 this)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_motionGestureInput : i64 = (jm_getMotionGesture_0 (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsFormInput : i64 = (jm_getSelectedRtsFormInput_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_motionGestureInput) == (HumanRTSPlayerGameInput__uget_PRESSED this))))
        local l_point : i64 = (jm_getCurrentPoint_0 (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isInForm_1__hO__xGPoint (jm_getCurrentScrollSelectionForm_0 (jm_getRtsPlayerLayerInterface_0 this)) (deref l_point)))
            (HumanRTSPlayerGameInput__uset_isDragging this (jm_processSticky_4__hOUOO (deref l_rtsFormInput) (jm_getSelectedRtsLayer_0 this) (jm_getRtsPlayerLayerInterface_0 this) (deref l_layerManager) (deref l_point)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((deref l_motionGestureInput) == (HumanRTSPlayerGameInput__uget_RELEASED this))))
            local l_point : i64 = (jm_getCurrentPoint_0 (deref l_motionGestureEvent))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isInForm_1__hO__xGPoint (jm_getCurrentScrollSelectionForm_0 (jm_getRtsPlayerLayerInterface_0 this)) (deref l_point)))
                (jm_processAtPoint_4__hOUOO (deref l_rtsFormInput) (jm_getSelectedRtsLayer_0 this) (jm_getRtsPlayerLayerInterface_0 this) (deref l_layerManager) (deref l_point))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jm_isStickyItemSelected_0 (deref l_rtsFormInput)))
                    local l_previousRtsFormInput : i64 = (deref l_rtsFormInput)
                    (jm_select_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_selectAllPreselected_0 (jm_getSelectedBuildingPlayerGameInput_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_processAtPoint_4__hOUOO (deref l_previousRtsFormInput) (jm_getSelectedRtsLayer_0 this) (jm_getRtsPlayerLayerInterface_0 this) (deref l_layerManager) (deref l_point))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_deselectAllPreselected_0 (jm_getSelectedBuildingPlayerGameInput_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    (jm_select_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            (jm_setStickyItemSelected_1__hZ (deref l_rtsFormInput) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setSelectedStickyItem_1__hU (deref l_rtsFormInput) (ABCustomItem__s_getNullInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setSelectedStickyItemIndex_1__hI (deref l_rtsFormInput) -1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 1:i64
        _;
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_makeSelection_0 i64 -> i64
fn HumanRTSPlayerGameInput__m_makeSelection_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayerList : i64 = (jgetf_rtsLayerList (jm_getPlayerOwnedRTSLayers_0 (jm_getRtsPlayerLayerInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectX1 : i64 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_startPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectY1 : i64 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_startPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectX2 : i64 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_endPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectY2 : i64 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_endPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_rectX1) > (deref l_rectX2))))
        l_rectX2 = (deref l_rectX1)
        l_rectX1 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_rectY1) > (deref l_rectY2))))
        l_rectY2 = (deref l_rectY1)
        l_rectY1 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_AT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_rectX1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_SPACE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_rectY1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_SPACE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_rectX2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_SPACE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_rectY2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (HumanRTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (HumanRTSPlayerGameInput__uget_METHOD this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsLayer : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_rtsLayerList)) - 1:i64))
    local jfirst_N101023 : bool = true
    loop ()
        if (not (deref jfirst_N101023))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N101023 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_rtsLayer = (jm_get_1__hI (deref l_rtsLayerList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewPosition : i64 = (jm_getViewPosition_0 (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_POSSIBLE this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_rtsLayer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_SPACE this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_AT this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (ji ((jm_getX_0 (deref l_viewPosition)) + (jm_getHalfWidth_0 (deref l_rtsLayer)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (HumanRTSPlayerGameInput__uget_SPACE this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (ji ((jm_getY_0 (deref l_viewPosition)) + (jm_getHalfHeight_0 (deref l_rtsLayer)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (HumanRTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (HumanRTSPlayerGameInput__uget_METHOD this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isInside_6__hIIIIII (HumanRTSPlayerGameInput__uget_rectangleCollisionUtil this) (deref l_rectX1) (deref l_rectY1) (deref l_rectX2) (deref l_rectY2) (ji ((jm_getX_0 (deref l_viewPosition)) + (jm_getHalfWidth_0 (deref l_rtsLayer)))) (ji ((jm_getY_0 (deref l_viewPosition)) + (jm_getHalfHeight_0 (deref l_rtsLayer))))))
            (jm_putF_3__hSOS (HumanRTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (HumanRTSPlayerGameInput__uget_ADDING this)) (jm_getName_0 (deref l_rtsLayer)))) this (HumanRTSPlayerGameInput__uget_METHOD this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_select_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addSelectedRTSLayer_1__hO__xRTSLayer (jm_getSelectedBuildingPlayerGameInput_0 this) (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameLayer : i64 = (jm_getLastSelectedRtsLayer_0 (jm_getSelectedBuildingPlayerGameInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_gameLayer) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        local l_lastRTSLayer : i64 = (deref l_gameLayer)
        if (jt (jb ((jm_getScrollSelectionForm_0 (deref l_lastRTSLayer)) != (ScrollSelectionForm__s_getNullScrollSelectionForm_0))))
            (jm_updateForm_2__hUU this (jm_getScrollSelectionForm_0 (deref l_lastRTSLayer)) (jm_getRTSFormInput_0 (deref l_lastRTSLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setSelectedRtsLayer_1__hO__xRTSLayer this (deref l_lastRTSLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_updatePaintable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_processSelectionBoxMotionInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_processSelectionBoxMotionInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    local l_index : i64 = (ji ((jm_size_0 (jm_getMotionGestureInputList_0 this)) - 1:i64))
    local jfirst_N102239 : bool = true
    loop ()
        if (not (deref jfirst_N102239))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N102239 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_motionGestureEvent : i64 = (jm_get_1__hI (jm_getMotionGestureInputList_0 this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_motionGestureInput : i64 = (jm_getMotionGesture_0 (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            break;
        local l_point : i64 = (jm_getCurrentPoint_0 (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_motionGestureInput) == (jgetf_PRESSED (HumanRTSPlayerGameInput__uget_touchMotionGestureFactory this)))))
            (HumanRTSPlayerGameInput__uset_startPoint this (deref l_point))
            (HumanRTSPlayerGameInput__uset_endPoint this (deref l_point))
            _;
        else
            if (jt (jb ((deref l_motionGestureInput) == (jgetf_RELEASED (HumanRTSPlayerGameInput__uget_touchMotionGestureFactory this)))))
                (HumanRTSPlayerGameInput__uset_endPoint this (deref l_point))
                (jm_makeSelection_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                (HumanRTSPlayerGameInput__uset_startPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (HumanRTSPlayerGameInput__uset_endPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (HumanRTSPlayerGameInput__uset_endPoint this (deref l_point))
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_processMotionInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_processMotionInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    if (jt (jb ((jm_size_0 (jm_getMotionGestureInputList_0 this)) > 0:i64)))
        local l_endDrag : i64 = (jm_processDraggingMotionInput_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (HumanRTSPlayerGameInput__uget_isDragging this)))
            (jm_processSelectionBoxMotionInput_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (deref l_endDrag))
            (HumanRTSPlayerGameInput__uset_isDragging this 0:i64)
            _;
        _;
    (jm_clear_0 (jm_getMotionGestureInputList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO__xRTSFormInput i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO__xRTSFormInput (this p_selectedRtsFormInput)
    returning i64
    let this = (jI this)
    let p_selectedRtsFormInput = (jI p_selectedRtsFormInput)
    local l_selectedRtsFormInput : i64 = p_selectedRtsFormInput
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (HumanRTSPlayerGameInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (CommonLabels__s_getInstance_0))) (jm_toString_1__hO__xRTSFormInput (StringUtil__s_getInstance_0) (deref l_selectedRtsFormInput)))) this (jr_str "setSelectedRtsFormInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInput__m_setSelectedRtsFormInput_1__hO__xRTSFormInput this (deref l_selectedRtsFormInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedRtsLayer_1__hU this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_updateFormForLayer_1__pO__xRTSLayer i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_updateFormForLayer_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    local l_scrollSelectionForm : i64 = (jm_getScrollSelectionForm_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_scrollSelectionForm) != (ScrollSelectionForm__s_getNullScrollSelectionForm_0)))) and (jt (jb ((jr_aget (jm_getGroupInterface_0 (jm_getRtsPlayerLayerInterface_0 this)) 0:i64) == (jr_aget (jm_getGroupInterface_0 (deref l_rtsLayer)) 0:i64)))))))
        (jm_updateForm_2__hOU this (deref l_scrollSelectionForm) (jm_getRTSFormInput_0 (deref l_rtsLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRTSLayer_1__hU (jm_getSelectedBuildingPlayerGameInput_0 this) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRtsLayer_1__hO__xRTSLayer this (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setCurrentScrollSelectionForm_1__hU (jm_getRtsPlayerLayerInterface_0 this) (jm_getBuildingScrollSelectionForm_0 (jm_getRtsPlayerLayerInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRtsFormInput_1__hU this (jm_getRTSFormInput_0 (jm_getRtsPlayerLayerInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRTSLayer_1__hU (jm_getSelectedBuildingPlayerGameInput_0 this) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_updateForm_2__pOO__xScrollSelectionForm_RTSFormInput i64 i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_updateForm_2__pOO__xScrollSelectionForm_RTSFormInput (this p_scrollSelectionForm p_rtfFormInput)
    returning i64
    let this = (jI this)
    let p_scrollSelectionForm = (jI p_scrollSelectionForm)
    let p_rtfFormInput = (jI p_rtfFormInput)
    local l_scrollSelectionForm : i64 = p_scrollSelectionForm
    local l_rtfFormInput : i64 = p_rtfFormInput
    (jm_setCurrentScrollSelectionForm_1__hO__xScrollSelectionForm (jm_getRtsPlayerLayerInterface_0 this) (deref l_scrollSelectionForm))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedRtsFormInput_1__hO__xRTSFormInput this (deref l_rtfFormInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition (this p_rtSLayer p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_rtSLayer = (jI p_rtSLayer)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_rtSLayer : i64 = p_rtSLayer
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    if (jt (jb ((jt (jb ((deref l_rtSLayer) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))) and (jt (jb ((jr_aget (jm_getGroupInterface_0 (jm_getRtsPlayerLayerInterface_0 this)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (deref l_rtSLayer)) 0:i64)))))))
        (jm_add_1__hU (jm_getRtsPlayerLayerInterface_0 this) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (HumanRTSPlayerGameInput__uget_notYoursGameNotificationEvent this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_gameCanvas : i64 = (jm_getGameCanvas_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_rtSLayer) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jm_add_1__hU (jm_getRtsPlayerLayerInterface_0 this) (SelectBuildingSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rtsLayer : i64 = (deref l_rtSLayer)
        (jm_select_0 (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateFormForLayer_1__hO__xRTSLayer this (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getGameState_0 (deref l_gameCanvas)) == (jgetf_PLAYING_GAME_STATE (HumanRTSPlayerGameInput__uget_gameStateFactory this)))))
            if (jt (jm_isSelfUpgradeable_0 (deref l_rtsLayer)))
                (jm_updateCurrentTouchInputFactory_1__hO__xRTSTouchButtonsBuilder (deref l_gameCanvas) (RTSTouchButtonsBuilder__new_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_updateCurrentTouchInputFactory_1__hO__xNoBuildingSelectedTouchButtonsBuilder (deref l_gameCanvas) (NoBuildingSelectedTouchButtonsBuilder__new_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_endLevelTouchButtonsBuilder : i64 = (EndLevelTouchButtonsBuilder__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory this) != 0:i64)))
                (jm_add_1__hU (deref l_endLevelTouchButtonsBuilder) (jm_getInstance_0 (HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_updateCurrentTouchInputFactory_1__hO__xEndLevelTouchButtonsBuilder (deref l_gameCanvas) (deref l_endLevelTouchButtonsBuilder))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (HumanRTSPlayerGameInput__uget_logUtil this) (jr_str "Set Player Default Form") this (jr_str "setSelectedRTSLayer"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setCurrentScrollSelectionForm_1__hU (jm_getRtsPlayerLayerInterface_0 this) (jm_getBuildingScrollSelectionForm_0 (jm_getRtsPlayerLayerInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRtsFormInput_1__hU this (jm_getRTSFormInput_0 (jm_getRtsPlayerLayerInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedRTSLayer_1__hU (jm_getSelectedBuildingPlayerGameInput_0 this) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getGameState_0 (deref l_gameCanvas)) == (jgetf_PLAYING_GAME_STATE (HumanRTSPlayerGameInput__uget_gameStateFactory this)))))
            (jm_updateCurrentTouchInputFactory_1__hO__xNoBuildingSelectedTouchButtonsBuilder (deref l_gameCanvas) (NoBuildingSelectedTouchButtonsBuilder__new_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_endLevelNoBuildingSelectedTouchButtonsBuilder : i64 = (EndLevelNoBuildingSelectedTouchButtonsBuilder__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory this) != 0:i64)))
                (jm_add_1__hU (deref l_endLevelNoBuildingSelectedTouchButtonsBuilder) (jm_getInstance_0 (HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_updateCurrentTouchInputFactory_1__hO__xEndLevelNoBuildingSelectedTouchButtonsBuilder (deref l_gameCanvas) (deref l_endLevelNoBuildingSelectedTouchButtonsBuilder))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_setSelectedGeographicCellPosition_1__hO__xGeographicMapCellPosition (jm_getSelectedRtsFormInput_0 this) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedRTSLayer_1__hO__xCollidableDestroyableDamageableLayer (jm_getSelectedBuildingPlayerGameInput_0 this) (deref l_rtSLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updatePaintable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_updatePaintable_0 i64 -> i64
fn HumanRTSPlayerGameInput__m_updatePaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (jm_getSelectedBasicArrayList_0 (jm_getSelectedBuildingPlayerGameInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 1:i64)))
        local l_geographicMapCompositeInterface : i64 = (jm_getGameCanvas_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setBasicColorP_1__hU (HumanRTSPlayerGameInput__uget_multiSelectPaintable this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_1__hO__xBasicArrayList (HumanRTSPlayerGameInput__uget_multiSelectPaintable this) (deref l_list))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateRTSLayerInfoSelection_1__hO (jm_getRTSLayerInfoPaintable_0 this) (HumanRTSPlayerGameInput__uget_multiSelectPaintable this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_size_0 (deref l_list)) == 1:i64)))
            local l_rtsLayer : i64 = (jm_get_1__hI (deref l_list) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_updateRTSLayerInfoSelection_1__hU (jm_getRTSLayerInfoPaintable_0 this) (jm_createHudPaintable_0 (deref l_rtsLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_updateRTSLayerInfoInit_1__hU (jm_getRTSLayerInfoPaintable_0 this) (NullInitUpdatePaintable__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (RTSPlayerGameInput__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((HumanRTSPlayerGameInput__uget_startPoint this) != (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0))))) and (jt (jb ((HumanRTSPlayerGameInput__uget_endPoint this) != (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0))))))))
        (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectX1 : i64 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_startPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectY1 : i64 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_startPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectX2 : i64 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectY2 : i64 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_rectX1) > (deref l_rectX2))))
            l_rectX2 = (deref l_rectX1)
            l_rectX1 = (jm_getX_0 (HumanRTSPlayerGameInput__uget_endPoint this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((deref l_rectY1) > (deref l_rectY2))))
            l_rectY2 = (deref l_rectY1)
            l_rectY1 = (jm_getY_0 (HumanRTSPlayerGameInput__uget_endPoint this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_drawRect_4__hIIII (deref l_graphics) (deref l_rectX1) (deref l_rectY1) (ji ((deref l_rectX2) - (deref l_rectX1))) (ji ((deref l_rectY2) - (deref l_rectY1))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    (jm_add_1__hO__xMotionGestureEvent (jm_getMotionGestureInputList_0 this) (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    return 0:i64
# jsig HumanRTSPlayerGameInput__m_getSelectedRtsLayer_0 i64 -> i64
fn HumanRTSPlayerGameInput__m_getSelectedRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    return (HumanRTSPlayerGameInput__uget_selectedRtsLayer this)
# jsig HumanRTSPlayerGameInput__m_setSelectedRtsLayer_1__pO__xCollidableDestroyableDamageableLayer i64 i64 -> i64
fn HumanRTSPlayerGameInput__m_setSelectedRtsLayer_1__pO__xCollidableDestroyableDamageableLayer (this p_selectedRtsLayer)
    returning i64
    let this = (jI this)
    let p_selectedRtsLayer = (jI p_selectedRtsLayer)
    local l_selectedRtsLayer : i64 = p_selectedRtsLayer
    (HumanRTSPlayerGameInput__uset_selectedRtsLayer this (deref l_selectedRtsLayer))
    return 0:i64


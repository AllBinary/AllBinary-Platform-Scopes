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
# jpackage org.allbinary.game.layer.geographic.map
# jclass MiniMapLayer extends AllBinaryLayer implements GeographicMapCellPositionEventListenerInterface
# jfield MiniMapLayer allBinaryTiledLayer geographicMapCellPositionFactory list basicColorList positionList animationInterface
global MiniMapLayer__sinit = 0:i64
# jsig MiniMapLayer__clinit -> i64
fn MiniMapLayer__clinit ()
    returning i64
    if ((deref MiniMapLayer__sinit) != 0:i64)
        return 0:i64
    MiniMapLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    return 0:i64
# jsig MiniMapLayer__initFields i64 -> i64
fn MiniMapLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MiniMapLayer__init_2 i64 i64 i64 -> i64
fn MiniMapLayer__init_2 (this p_geographicMapInterface p_viewPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_viewPosition = (jI p_viewPosition)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_viewPosition : i64 = p_viewPosition
    (AllBinaryLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jm_createXY_2__hII (PointFactory__s_getInstance_0) 0:i64 (jm_getY_0 (deref l_viewPosition))) (jm_getWidth_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))) (jm_getHeight_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)))) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__initFields this)
    (MiniMapLayer__uset_allBinaryTiledLayer this (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__uset_geographicMapCellPositionFactory this (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__uset_animationInterface this (CircleFilledAnimation__new_3 (jm_getCellWidth_0 (MiniMapLayer__uget_allBinaryTiledLayer this)) (jm_getCellHeight_0 (MiniMapLayer__uget_allBinaryTiledLayer this)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__uset_basicColorList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniMapLayer__uset_positionList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO (GeographicMapCellPositionEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniMapLayer__new_2 i64 i64 -> i64
fn MiniMapLayer__new_2 (p_geographicMapInterface p_viewPosition)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_viewPosition = (jI p_viewPosition)
    (MiniMapLayer__clinit)
    local this : i64 = (jnew (deref jcid_MiniMapLayer) (deref jsize_MiniMapLayer))
    (MiniMapLayer__init_2 (deref this) p_geographicMapInterface p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MiniMapLayer__m_init_0 i64 -> i64
fn MiniMapLayer__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPosition_3__hUUU (MiniMapLayer__uget_allBinaryTiledLayer this) (MiniMapLayer__uget_x this) (MiniMapLayer__uget_y this) (MiniMapLayer__uget_z this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniMapLayer__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn MiniMapLayer__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniMapLayer__m_onRemoveGeographicMapCellPositionEvent_1__pO__xGeographicMapCellPositionEvent i64 i64 -> i64
fn MiniMapLayer__m_onRemoveGeographicMapCellPositionEvent_1__pO__xGeographicMapCellPositionEvent (this p_geographicMapCellPositionEvent)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionEvent = (jI p_geographicMapCellPositionEvent)
    local l_geographicMapCellPositionEvent : i64 = p_geographicMapCellPositionEvent
    local l_colorCompositeInterface : i64 = (jm_getSource_0 (deref l_geographicMapCellPositionEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_indexOf_1__hO__xColorCompositeInterface (MiniMapLayer__uget_list this) (deref l_colorCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        (jm_removeAt_1__hI (MiniMapLayer__uget_list this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeAt_1__hI (MiniMapLayer__uget_basicColorList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeAt_1__hI (MiniMapLayer__uget_positionList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MiniMapLayer__m_onGeographicMapCellPositionEvent_1__pO__xGeographicMapCellPositionEvent i64 i64 -> i64
fn MiniMapLayer__m_onGeographicMapCellPositionEvent_1__pO__xGeographicMapCellPositionEvent (this p_geographicMapCellPositionEvent)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionEvent = (jI p_geographicMapCellPositionEvent)
    local l_geographicMapCellPositionEvent : i64 = p_geographicMapCellPositionEvent
    local l_colorCompositeInterface : i64 = (jm_getSource_0 (deref l_geographicMapCellPositionEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerIndex : i64 = -1:i64
    local l_size : i64 = (jm_size_0 (MiniMapLayer__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextColorCompositeInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73872 : bool = true
    loop ()
        if (not (deref jfirst_N73872))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73872 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextColorCompositeInterface = (jm_get_1__hI (MiniMapLayer__uget_list this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nextColorCompositeInterface) == (deref l_colorCompositeInterface))))
            l_layerIndex = (deref l_index)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = (jm_getInstance_1__hU (MiniMapLayer__uget_geographicMapCellPositionFactory this) (jm_getGeographicMapCellPosition_0 (deref l_geographicMapCellPositionEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerIndex) == -1:i64)))
        (jm_add_1__hO__xColorCompositeInterface (MiniMapLayer__uget_list this) (deref l_colorCompositeInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_basicColor : i64 = (jm_getBasicColorP_0 (deref l_colorCompositeInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xBasicColor (MiniMapLayer__uget_basicColorList this) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xGPoint (MiniMapLayer__uget_positionList this) (deref l_point))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_layerIndex = (ji ((jm_size_0 (MiniMapLayer__uget_basicColorList this)) - 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_set_2__hIO__xint_GPoint (MiniMapLayer__uget_positionList this) (deref l_layerIndex) (deref l_point))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MiniMapLayer__m_paintDots_1__pO__xGraphics i64 i64 -> i64
fn MiniMapLayer__m_paintDots_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_localPositionList : i64 = (MiniMapLayer__uget_positionList this)
    local l_localBasicColorList : i64 = (MiniMapLayer__uget_basicColorList this)
    local l_length : i64 = (jm_size_0 (deref l_localPositionList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = 0:i64
    local l_basicColor : i64 = 0:i64
    local l_index : i64 = (deref l_length)
    local jfirst_N74728 : bool = true
    loop ()
        jfirst_N74728 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_point = (jm_get_1__hI (deref l_localPositionList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_basicColor = (jm_get_1__hI (deref l_localBasicColorList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (deref l_basicColor)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setBasicColorP_1__hO__xBasicColor (MiniMapLayer__uget_animationInterface this) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            break;
        (jm_paintXY_3__hOUU (MiniMapLayer__uget_animationInterface this) (deref l_graphics) (ji ((jm_getX_0 (deref l_point)) + (MiniMapLayer__uget_x this))) (ji ((jm_getY_0 (deref l_point)) + (MiniMapLayer__uget_y this))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniMapLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MiniMapLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (MiniMapLayer__uget_allBinaryTiledLayer this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintDots_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass VisibleCellPositionsSingleton extends Object implements BuildingEventListenerInterface ScrollMapEventListenerInterface
# jfield VisibleCellPositionsSingleton stationaryVisibleCellPositions visibleCellPositions currentlyVisibleCellPositions ALL_VISIBLE_TILEDLAYER simpleTiledLayer paintSimpleTiledLayer currentIndex
global VisibleCellPositionsSingleton__sinit = 0:i64
global VisibleCellPositionsSingleton__sv_instance = 0:i64
# jsig VisibleCellPositionsSingleton__sget_instance -> i64
fn VisibleCellPositionsSingleton__sget_instance ()
    returning i64
    (VisibleCellPositionsSingleton__clinit)
    return (deref VisibleCellPositionsSingleton__sv_instance)
# jsig VisibleCellPositionsSingleton__sset_instance i64 -> i64
fn VisibleCellPositionsSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (VisibleCellPositionsSingleton__clinit)
    VisibleCellPositionsSingleton__sv_instance = v
    return v
# jsig VisibleCellPositionsSingleton__clinit -> i64
fn VisibleCellPositionsSingleton__clinit ()
    returning i64
    if ((deref VisibleCellPositionsSingleton__sinit) != 0:i64)
        return 0:i64
    VisibleCellPositionsSingleton__sinit = 1:i64
    (Object__clinit)
    VisibleCellPositionsSingleton__sv_instance = (VisibleCellPositionsSingleton__new_0)
    return 0:i64
# jsig VisibleCellPositionsSingleton__initFields i64 -> i64
fn VisibleCellPositionsSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (VisibleCellPositionsSingleton__uset_stationaryVisibleCellPositions this (jgetf_NULL_SHORT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_visibleCellPositions this (jgetf_NULL_SHORT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions this (jgetf_NULL_SHORT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_ALL_VISIBLE_TILEDLAYER this (SimpleTiledLayer__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_simpleTiledLayer this (VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer this (VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__s_getInstance_0 -> i64
fn VisibleCellPositionsSingleton__s_getInstance_0 ()
    returning i64
    (VisibleCellPositionsSingleton__clinit)
    return (VisibleCellPositionsSingleton__sget_instance)
# jsig VisibleCellPositionsSingleton__init_0 i64 -> i64
fn VisibleCellPositionsSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__initFields this)
    (jm_addListenerInterface_1__hO (LocalPlayerBuildingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (ScrollMapEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__new_0 -> i64
fn VisibleCellPositionsSingleton__new_0 ()
    returning i64
    (VisibleCellPositionsSingleton__clinit)
    local this : i64 = (jnew (deref jcid_VisibleCellPositionsSingleton) (deref jsize_VisibleCellPositionsSingleton))
    (VisibleCellPositionsSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VisibleCellPositionsSingleton__m_init_1__pO__xSimpleTiledLayer i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_init_1__pO__xSimpleTiledLayer (this p_simpleTiledLayer)
    returning i64
    let this = (jI this)
    let p_simpleTiledLayer = (jI p_simpleTiledLayer)
    local l_simpleTiledLayer : i64 = p_simpleTiledLayer
    (VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer this (VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER this))
    (VisibleCellPositionsSingleton__uset_currentIndex this 0:i64)
    local l_rows : i64 = (jm_getRows_0 (deref l_simpleTiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columns : i64 = (jm_getColumns_0 (deref l_simpleTiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_stationaryVisibleCellPositions this (jr_newArray2 (deref l_rows) (deref l_columns)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_visibleCellPositions this (jr_newArray2 (deref l_rows) (deref l_columns)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions this (jr_newArray2 (deref l_rows) (deref l_columns)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSimpleTiledLayer_1__hO__xSimpleTiledLayer this (deref l_simpleTiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_onBuildingEvent_1__pO__xRTSLayerEvent i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_onBuildingEvent_1__pO__xRTSLayerEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    (VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer this (VisibleCellPositionsSingleton__uget_simpleTiledLayer this))
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_onMoveEvent_1__pO__xScrollMapEvent i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_onMoveEvent_1__pO__xScrollMapEvent (this p_scrollMapEvent)
    returning i64
    let this = (jI this)
    let p_scrollMapEvent = (jI p_scrollMapEvent)
    local l_scrollMapEvent : i64 = p_scrollMapEvent
    (jm_move_2__hII this (jm_getDx_0 (deref l_scrollMapEvent)) (jm_getDy_0 (deref l_scrollMapEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_addStationaryCellPositions_1__pO__xBasicArrayList i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_addStationaryCellPositions_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N71092 : bool = true
    loop ()
        if (not (deref jfirst_N71092))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N71092 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_cellPosition : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition)) (ji ((jr_aget (jr_aget (VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition))) + 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_removeStationaryCellPositions_1__pO__xBasicArrayList i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_removeStationaryCellPositions_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N71354 : bool = true
    loop ()
        if (not (deref jfirst_N71354))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N71354 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_cellPosition : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition)) (ji ((jr_aget (jr_aget (VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition))) - 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_update_0 i64 -> i64
fn VisibleCellPositionsSingleton__m_update_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((VisibleCellPositionsSingleton__uget_currentIndex this) == 0:i64)))
        local l_temp : i64 = (VisibleCellPositionsSingleton__uget_currentlyVisibleCellPositions this)
        (VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions this (VisibleCellPositionsSingleton__uget_visibleCellPositions this))
        (VisibleCellPositionsSingleton__uset_visibleCellPositions this (deref l_temp))
        local l_index : i64 = (ji ((jr_alen (VisibleCellPositionsSingleton__uget_visibleCellPositions this)) - 1:i64))
        local jfirst_N71754 : bool = true
        loop ()
            if (not (deref jfirst_N71754))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N71754 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            local l_index2 : i64 = (ji ((jr_alen (jr_aget (VisibleCellPositionsSingleton__uget_visibleCellPositions this) 0:i64)) - 1:i64))
            local jfirst_N71762 : bool = true
            loop ()
                if (not (deref jfirst_N71762))
                    l_index2 = (ji ((deref l_index2) - 1:i64))
                    _;
                jfirst_N71762 = false
                if (not (jt (jb ((deref l_index2) >= 0:i64))))
                    break;
                (jr_aset (jr_aget (VisibleCellPositionsSingleton__uget_visibleCellPositions this) (deref l_index)) (deref l_index2) (jr_aget (jr_aget (VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions this) (deref l_index)) (deref l_index2)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (VisibleCellPositionsSingleton__uset_currentIndex this (ji ((VisibleCellPositionsSingleton__uget_currentIndex this) + 1:i64)))
    if (jt (jb ((VisibleCellPositionsSingleton__uget_currentIndex this) > 10:i64)))
        (VisibleCellPositionsSingleton__uset_currentIndex this 0:i64)
        _;
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_shouldProcess_0 i64 -> i64
fn VisibleCellPositionsSingleton__m_shouldProcess_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((VisibleCellPositionsSingleton__uget_currentIndex this) == 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig VisibleCellPositionsSingleton__m_addCellPositions_1__pO__xBasicArrayList i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_addCellPositions_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N72216 : bool = true
    loop ()
        if (not (deref jfirst_N72216))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N72216 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_cellPosition : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (VisibleCellPositionsSingleton__uget_visibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition)) (ji ((jr_aget (jr_aget (VisibleCellPositionsSingleton__uget_visibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition))) + 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_isVisible_1__pO__xCellPosition i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_isVisible_1__pO__xCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    if (jt (jb ((jr_aget (jr_aget (VisibleCellPositionsSingleton__uget_visibleCellPositions this) (jm_getRow_0 (deref l_cellPosition))) (jm_getColumn_0 (deref l_cellPosition))) > 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig VisibleCellPositionsSingleton__m_move_2__pII i64 i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_move_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_moveDXY_2__hII (jm_getSimpleTiledLayer_0 this) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_paint_1__pO__xGraphics i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_2__hOA (VisibleCellPositionsSingleton__uget_paintSimpleTiledLayer this) (deref l_graphics) (VisibleCellPositionsSingleton__uget_currentlyVisibleCellPositions this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_setSimpleTiledLayer_1__pO__xSimpleTiledLayer i64 i64 -> i64
fn VisibleCellPositionsSingleton__m_setSimpleTiledLayer_1__pO__xSimpleTiledLayer (this p_simpleTiledLayer)
    returning i64
    let this = (jI this)
    let p_simpleTiledLayer = (jI p_simpleTiledLayer)
    local l_simpleTiledLayer : i64 = p_simpleTiledLayer
    (VisibleCellPositionsSingleton__uset_simpleTiledLayer this (deref l_simpleTiledLayer))
    return 0:i64
# jsig VisibleCellPositionsSingleton__m_getSimpleTiledLayer_0 i64 -> i64
fn VisibleCellPositionsSingleton__m_getSimpleTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    return (VisibleCellPositionsSingleton__uget_simpleTiledLayer this)


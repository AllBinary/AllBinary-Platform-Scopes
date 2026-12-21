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
# jpackage org.allbinary.game.layer
# jclass AllBinaryGameLayer extends AllBinaryLayer implements ViewPositionEventListenerInterface OpenGLSurfaceChangedInterface
# jfield AllBinaryGameLayer commonStrings basicSetColorUtil RED paintable gameKeyEventList
global AllBinaryGameLayer__sinit = 0:i64
# jsig AllBinaryGameLayer__clinit -> i64
fn AllBinaryGameLayer__clinit ()
    returning i64
    if ((deref AllBinaryGameLayer__sinit) != 0:i64)
        return 0:i64
    AllBinaryGameLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    return 0:i64
# jsig AllBinaryGameLayer__initFields i64 -> i64
fn AllBinaryGameLayer__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameLayer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__uset_RED this (jgetf_RED (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__uset_paintable this (AllBinaryGameLayer__s_createPaintable_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__uset_gameKeyEventList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__s_createPaintable_0 -> i64
fn AllBinaryGameLayer__s_createPaintable_0 ()
    returning i64
    (AllBinaryGameLayer__clinit)
    if (jt (SWTUtil__sget_isSWT))
        return (SWTBlackPaintable__new_0)
    return (NullPaintable__s_getInstance_0)
# jsig AllBinaryGameLayer__init_3 i64 i64 i64 i64 -> i64
fn AllBinaryGameLayer__init_3 (this p_name p_layerInfo p_viewPosition)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    local l_name : i64 = p_name
    local l_layerInfo : i64 = p_layerInfo
    local l_viewPosition : i64 = p_viewPosition
    (AllBinaryLayer__init_3 this (deref l_name) (deref l_layerInfo) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__initFields this)
    return 0:i64
# jsig AllBinaryGameLayer__new_3 i64 i64 i64 -> i64
fn AllBinaryGameLayer__new_3 (p_name p_layerInfo p_viewPosition)
    returning i64
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    (AllBinaryGameLayer__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryGameLayer) (deref jsize_AllBinaryGameLayer))
    (AllBinaryGameLayer__init_3 (deref this) p_name p_layerInfo p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryGameLayer__m_set_1__pO__xGL i64 i64 -> i64
fn AllBinaryGameLayer__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AllBinaryGameLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_move_0 i64 -> i64
fn AllBinaryGameLayer__m_move_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryGameLayer__m_getGameKeyEventList_0 i64 -> i64
fn AllBinaryGameLayer__m_getGameKeyEventList_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameLayer__uget_gameKeyEventList this)
# jsig AllBinaryGameLayer__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn AllBinaryGameLayer__m_processInput_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AllBinaryGameLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn AllBinaryGameLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AllBinaryGameLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn AllBinaryGameLayer__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_onViewPositionChangeEvent_0 i64 -> i64
fn AllBinaryGameLayer__m_onViewPositionChangeEvent_0 (this)
    returning i64
    let this = (jI this)
    (jm_onChangeEvent_1__hU this (AllBinaryGameLayer__uget_viewPositionEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_onChangeEvent_1__pO__xViewPositionEvent i64 i64 -> i64
fn AllBinaryGameLayer__m_onChangeEvent_1__pO__xViewPositionEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    if (jt (GameLayerUtil__s_isOnScreen_1__hO this))
        (jm_setVisible_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setVisible_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameLayer__m_paintFirst_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameLayer__m_paintFirst_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (AllBinaryGameLayer__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_paintDebug_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameLayer__m_paintDebug_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewX : i64 = (jm_getX_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewY : i64 = (jm_getY_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (AllBinaryGameLayer__uget_basicSetColorUtil this) (deref l_graphics) (AllBinaryGameLayer__uget_RED this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (deref l_viewX) (deref l_viewY) (jm_getWidth_0 this) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_setWidth_1__pI i64 i64 -> i64
fn AllBinaryGameLayer__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (AllBinaryLayer__m_setLayerWidth_1__hI this (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHalfWidth_1__hI this (jishr (deref l_width) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayer__m_setHeight_1__pI i64 i64 -> i64
fn AllBinaryGameLayer__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (AllBinaryLayer__m_setLayerHeight_1__hI this (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHalfHeight_1__hI this (jishr (deref l_height) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


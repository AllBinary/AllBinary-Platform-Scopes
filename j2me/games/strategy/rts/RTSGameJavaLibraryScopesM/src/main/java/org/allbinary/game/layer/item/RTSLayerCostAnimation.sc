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
# jpackage org.allbinary.game.layer.item
# jclass RTSLayerCostAnimation extends Animation implements TechEventListenerInterface UpdateMyFontInterface
# jfield RTSLayerCostAnimation logUtil primitiveLongUtil DOLLAR image layerInterfaceFactoryInterface myFontProcessor costString len adjustedCostX fontHeight
global RTSLayerCostAnimation__sinit = 0:i64
# jsig RTSLayerCostAnimation__clinit -> i64
fn RTSLayerCostAnimation__clinit ()
    returning i64
    if ((deref RTSLayerCostAnimation__sinit) != 0:i64)
        return 0:i64
    RTSLayerCostAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig RTSLayerCostAnimation__initFields i64 -> i64
fn RTSLayerCostAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerCostAnimation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_DOLLAR this (jr_str "$"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_costString this (jgetf_NULL_CHAR_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__init_2 i64 i64 i64 -> i64
fn RTSLayerCostAnimation__init_2 (this p_image p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_image : i64 = p_image
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__initFields this)
    (RTSLayerCostAnimation__uset_image this (deref l_image))
    (RTSLayerCostAnimation__uset_layerInterfaceFactoryInterface this (deref l_layerInterfaceFactoryInterface))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__new_2 i64 i64 -> i64
fn RTSLayerCostAnimation__new_2 (p_image p_layerInterfaceFactoryInterface)
    returning i64
    let p_image = (jI p_image)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    (RTSLayerCostAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerCostAnimation) (deref jsize_RTSLayerCostAnimation))
    (RTSLayerCostAnimation__init_2 (deref this) p_image p_layerInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerCostAnimation__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerCostAnimation__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_adjustedCostX this (jm_stringWidth_1__hS (deref l_font) (RTSLayerCostAnimation__uget_DOLLAR this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn RTSLayerCostAnimation__m_onEvent_1__pO__xAllBinaryEventObject (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__m_onTechEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn RTSLayerCostAnimation__m_onTechEvent_1__pO__xAllBinaryEventObject (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    loop ()
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (RTSLayerCostAnimation__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "onTechEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__m_update_0 i64 -> i64
fn RTSLayerCostAnimation__m_update_0 (this)
    returning i64
    let this = (jI this)
    (RTSLayerCostAnimation__uset_len this 0:i64)
    (RTSLayerCostAnimation__uset_costString this (jm_getCharArray_1__hI (RTSLayerCostAnimation__uget_primitiveLongUtil this) (jm_getCost_0 (RTSLayerCostAnimation__uget_layerInterfaceFactoryInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCostAnimation__uset_len this (jm_getCurrentTotalDigits_0 (RTSLayerCostAnimation__uget_primitiveLongUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCostAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn RTSLayerCostAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (RTSLayerCostAnimation__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Animation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedCostY : i64 = (ji ((jm_getHeight_0 (RTSLayerCostAnimation__uget_image this)) - (RTSLayerCostAnimation__uget_fontHeight this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xa : i64 = (ji ((deref l_x) + 2:i64))
    (jm_drawString_4__hSIII (deref l_graphics) (RTSLayerCostAnimation__uget_DOLLAR this) (deref l_xa) (ji ((deref l_y) + (deref l_adjustedCostY))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII (deref l_graphics) (RTSLayerCostAnimation__uget_costString this) 0:i64 (RTSLayerCostAnimation__uget_len this) (ji ((deref l_x) + (RTSLayerCostAnimation__uget_adjustedCostX this))) (ji ((deref l_y) + (deref l_adjustedCostY))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


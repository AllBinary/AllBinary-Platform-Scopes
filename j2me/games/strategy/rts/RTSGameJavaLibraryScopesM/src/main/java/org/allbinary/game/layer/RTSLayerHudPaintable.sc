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
# jpackage org.allbinary.game.layer
# jclass RTSLayerHudPaintable extends SelectionHudPaintable implements UpdateMyFontInterface
# jfield RTSLayerHudPaintable weaponProperties rtsLayer costY costY1 fontHeight
global RTSLayerHudPaintable__sinit = 0:i64
global RTSLayerHudPaintable__sv_instance = 0:i64
# jsig RTSLayerHudPaintable__sget_instance -> i64
fn RTSLayerHudPaintable__sget_instance ()
    returning i64
    (RTSLayerHudPaintable__clinit)
    return (deref RTSLayerHudPaintable__sv_instance)
# jsig RTSLayerHudPaintable__sset_instance i64 -> i64
fn RTSLayerHudPaintable__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSLayerHudPaintable__clinit)
    RTSLayerHudPaintable__sv_instance = v
    return v
# jsig RTSLayerHudPaintable__clinit -> i64
fn RTSLayerHudPaintable__clinit ()
    returning i64
    if ((deref RTSLayerHudPaintable__sinit) != 0:i64)
        return 0:i64
    RTSLayerHudPaintable__sinit = 1:i64
    (SelectionHudPaintable__clinit)
    RTSLayerHudPaintable__sv_instance = (RTSLayerHudPaintable__new_0)
    return 0:i64
# jsig RTSLayerHudPaintable__initFields i64 -> i64
fn RTSLayerHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerHudPaintable__uset_weaponProperties this (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__uset_rtsLayer this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerHudPaintable__s_getInstance_0 -> i64
fn RTSLayerHudPaintable__s_getInstance_0 ()
    returning i64
    (RTSLayerHudPaintable__clinit)
    return (RTSLayerHudPaintable__sget_instance)
# jsig RTSLayerHudPaintable__init_0 i64 -> i64
fn RTSLayerHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__initFields this)
    return 0:i64
# jsig RTSLayerHudPaintable__new_0 -> i64
fn RTSLayerHudPaintable__new_0 ()
    returning i64
    (RTSLayerHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerHudPaintable) (deref jsize_RTSLayerHudPaintable))
    (RTSLayerHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__uset_costY1 this (ji ((RTSLayerHudPaintable__uget_y this) + (ji ((ji ((jr_alen (RTSLayerHudPaintable__uget_weaponProperties this)) + 1:i64)) * (RTSLayerHudPaintable__uget_fontHeight this))))))
    if (jt (jnot (AndroidUtil__s_isAndroid_0)))
        (RTSLayerHudPaintable__uset_costY this (RTSLayerHudPaintable__uget_costY1 this))
        _;
    else
        (RTSLayerHudPaintable__uset_costY this (ji ((RTSLayerHudPaintable__uget_y this) + (ji ((ji ((jr_alen (RTSLayerHudPaintable__uget_weaponProperties this)) + 2:i64)) * (RTSLayerHudPaintable__uget_fontHeight this))))))
        _;
    return 0:i64
# jsig RTSLayerHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn RTSLayerHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    (jm_setName_1__hS this (jm_getName_0 (jm_getRtsLayer_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_partInterface : i64 = (jr_aget (jm_getPartInterfaceArray_0 (jm_getRtsLayer_0 this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__uset_weaponProperties this (jm_toStringArray_0 (jm_getWeaponProperties_0 (deref l_partInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerHudPaintable__uset_myFontProcessor this (RTSLayerHudPaintable__uget_updateMyFontProcessor this))
    return 0:i64
# jsig RTSLayerHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (RTSLayerHudPaintable__uget_weaponProperties this))
    local l_index : i64 = 0:i64
    local jfirst_N77879 : bool = true
    loop ()
        if (not (deref jfirst_N77879))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77879 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_drawString_4__hSUUI (deref l_graphics) (jr_aget (RTSLayerHudPaintable__uget_weaponProperties this) (deref l_index)) (RTSLayerHudPaintable__uget_textX this) (ji ((RTSLayerHudPaintable__uget_y this) + (ji ((ji ((deref l_index) + 1:i64)) * (RTSLayerHudPaintable__uget_fontHeight this))))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerHudPaintable__m_setRtsLayer_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerHudPaintable__m_setRtsLayer_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (RTSLayerHudPaintable__uset_rtsLayer this (deref l_rtsLayer))
    return 0:i64
# jsig RTSLayerHudPaintable__m_getRtsLayer_0 i64 -> i64
fn RTSLayerHudPaintable__m_getRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayerHudPaintable__uget_rtsLayer this)


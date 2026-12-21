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
# jpackage org.allbinary.game.health
# jclass HealthBarTwodAnimation extends HealthBarAnimation
global HealthBarTwodAnimation__sinit = 0:i64
# jsig HealthBarTwodAnimation__clinit -> i64
fn HealthBarTwodAnimation__clinit ()
    returning i64
    if ((deref HealthBarTwodAnimation__sinit) != 0:i64)
        return 0:i64
    HealthBarTwodAnimation__sinit = 1:i64
    (HealthBarAnimation__clinit)
    return 0:i64
# jsig HealthBarTwodAnimation__initFields i64 -> i64
fn HealthBarTwodAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthBarTwodAnimation__init_2 i64 i64 i64 -> i64
fn HealthBarTwodAnimation__init_2 (this p_layerInterface p_location)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    local l_layerInterface : i64 = p_layerInterface
    local l_location : i64 = p_location
    (HealthBarAnimation__init_2 this (deref l_layerInterface) (deref l_location))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarTwodAnimation__initFields this)
    return 0:i64
# jsig HealthBarTwodAnimation__new_2 i64 i64 -> i64
fn HealthBarTwodAnimation__new_2 (p_layerInterface p_location)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    (HealthBarTwodAnimation__clinit)
    local this : i64 = (jnew (deref jcid_HealthBarTwodAnimation) (deref jsize_HealthBarTwodAnimation))
    (HealthBarTwodAnimation__init_2 (deref this) p_layerInterface p_location)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBarTwodAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn HealthBarTwodAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_ax : i64 = (jm_getX_0 (jm_getViewPosition_0 (HealthBarTwodAnimation__uget_allbinaryLayer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP3_3__hOUU (HealthBarTwodAnimation__uget_basicSetColorUtil this) (deref l_graphics) (HealthBarTwodAnimation__uget_basicColor this) (HealthBarTwodAnimation__uget_colorP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIUU (deref l_graphics) (deref l_ax) (ji ((jm_getY_0 this) - 1:i64)) (HealthBarTwodAnimation__uget_x2 this) (HealthBarTwodAnimation__uget_thickness this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


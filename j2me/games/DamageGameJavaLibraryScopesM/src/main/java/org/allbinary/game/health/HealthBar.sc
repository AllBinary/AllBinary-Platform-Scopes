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
# jclass HealthBar extends Paintable implements HealthListenerInterface
# jfield HealthBar animationInterface healthInterface allbinaryLayer
global HealthBar__sinit = 0:i64
# jsig HealthBar__clinit -> i64
fn HealthBar__clinit ()
    returning i64
    if ((deref HealthBar__sinit) != 0:i64)
        return 0:i64
    HealthBar__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig HealthBar__initFields i64 -> i64
fn HealthBar__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthBar__init_4 i64 i64 i64 i64 i64 -> i64
fn HealthBar__init_4 (this p_layerInterface p_healthInterface p_animationInterface p_direction)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_direction = (jI p_direction)
    local l_layerInterface : i64 = p_layerInterface
    local l_healthInterface : i64 = p_healthInterface
    local l_animationInterface : i64 = p_animationInterface
    local l_direction : i64 = p_direction
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBar__initFields this)
    (HealthBar__uset_allbinaryLayer this (deref l_layerInterface))
    (HealthBar__uset_animationInterface this (deref l_animationInterface))
    (HealthBar__uset_healthInterface this (deref l_healthInterface))
    (jm_addListener_1__hO (HealthBar__uget_healthInterface this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onHealthChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBar__new_4 i64 i64 i64 i64 -> i64
fn HealthBar__new_4 (p_layerInterface p_healthInterface p_animationInterface p_direction)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_direction = (jI p_direction)
    (HealthBar__clinit)
    local this : i64 = (jnew (deref jcid_HealthBar) (deref jsize_HealthBar))
    (HealthBar__init_4 (deref this) p_layerInterface p_healthInterface p_animationInterface p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBar__m_onHealthChange_0 i64 -> i64
fn HealthBar__m_onHealthChange_0 (this)
    returning i64
    let this = (jI this)
    (jm_onHealthChange_1__hI (HealthBar__uget_animationInterface this) (jidiv (ji ((jm_getHealth_0 (HealthBar__uget_healthInterface this)) * (jm_getWidth_0 (HealthBar__uget_allbinaryLayer this)))) (jm_getMaxHealth_0 (HealthBar__uget_healthInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBar__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HealthBar__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOII__xGraphics_int_int (HealthBar__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBar__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn HealthBar__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (HealthBar__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


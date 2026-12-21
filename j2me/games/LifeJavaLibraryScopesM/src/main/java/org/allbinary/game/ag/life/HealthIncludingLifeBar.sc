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
# jpackage org.allbinary.game.ag.life
# jclass HealthIncludingLifeBar extends Paintable implements HealthListenerInterface
# jfield HealthIncludingLifeBar animationInterface life healthInterface allbinaryLayer
global HealthIncludingLifeBar__sinit = 0:i64
# jsig HealthIncludingLifeBar__clinit -> i64
fn HealthIncludingLifeBar__clinit ()
    returning i64
    if ((deref HealthIncludingLifeBar__sinit) != 0:i64)
        return 0:i64
    HealthIncludingLifeBar__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig HealthIncludingLifeBar__initFields i64 -> i64
fn HealthIncludingLifeBar__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthIncludingLifeBar__s_createHealthIncludingLifeBar_5__pOOOII i64 i64 i64 i64 i64 -> i64
fn HealthIncludingLifeBar__s_createHealthIncludingLifeBar_5__pOOOII (p_layerInterface p_life p_healthInterface p_location p_direction)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_life = (jI p_life)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (HealthIncludingLifeBar__clinit)
    local l_layerInterface : i64 = p_layerInterface
    local l_life : i64 = p_life
    local l_healthInterface : i64 = p_healthInterface
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    return (HealthIncludingLifeBar__new_5 (deref l_layerInterface) (deref l_life) (deref l_healthInterface) (HealthBarTwodAnimation__new_2 (deref l_layerInterface) (deref l_location)) (deref l_direction))
# jsig HealthIncludingLifeBar__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn HealthIncludingLifeBar__init_5 (this p_layerInterface p_life p_healthInterface p_animationInterface p_direction)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_life = (jI p_life)
    let p_healthInterface = (jI p_healthInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_direction = (jI p_direction)
    local l_layerInterface : i64 = p_layerInterface
    local l_life : i64 = p_life
    local l_healthInterface : i64 = p_healthInterface
    local l_animationInterface : i64 = p_animationInterface
    local l_direction : i64 = p_direction
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthIncludingLifeBar__initFields this)
    (HealthIncludingLifeBar__uset_allbinaryLayer this (deref l_layerInterface))
    (HealthIncludingLifeBar__uset_animationInterface this (deref l_animationInterface))
    (HealthIncludingLifeBar__uset_life this (deref l_life))
    (HealthIncludingLifeBar__uset_healthInterface this (deref l_healthInterface))
    (jm_addListener_1__hO (HealthIncludingLifeBar__uget_healthInterface this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onHealthChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthIncludingLifeBar__new_5 i64 i64 i64 i64 i64 -> i64
fn HealthIncludingLifeBar__new_5 (p_layerInterface p_life p_healthInterface p_animationInterface p_direction)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_life = (jI p_life)
    let p_healthInterface = (jI p_healthInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_direction = (jI p_direction)
    (HealthIncludingLifeBar__clinit)
    local this : i64 = (jnew (deref jcid_HealthIncludingLifeBar) (deref jsize_HealthIncludingLifeBar))
    (HealthIncludingLifeBar__init_5 (deref this) p_layerInterface p_life p_healthInterface p_animationInterface p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthIncludingLifeBar__m_onHealthChange_0 i64 -> i64
fn HealthIncludingLifeBar__m_onHealthChange_0 (this)
    returning i64
    let this = (jI this)
    (jm_onHealthChange_1__hI (HealthIncludingLifeBar__uget_animationInterface this) (jidiv (ji ((ji ((jm_getHealth_0 (HealthIncludingLifeBar__uget_healthInterface this)) + (ji ((jm_getMaxHealth_0 (HealthIncludingLifeBar__uget_healthInterface this)) * (jm_get_0 (HealthIncludingLifeBar__uget_life this)))))) * (jm_getWidth_0 (HealthIncludingLifeBar__uget_allbinaryLayer this)))) (ji ((jm_getMaxHealth_0 (HealthIncludingLifeBar__uget_healthInterface this)) + (ji ((jm_getMaxHealth_0 (HealthIncludingLifeBar__uget_healthInterface this)) * (jm_getStartLives_0 (HealthIncludingLifeBar__uget_life this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthIncludingLifeBar__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HealthIncludingLifeBar__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOII__xGraphics_int_int (HealthIncludingLifeBar__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthIncludingLifeBar__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn HealthIncludingLifeBar__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (HealthIncludingLifeBar__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.ag.layer.hud.basic.life
# jclass LivesHudWidget extends BasicHud implements PaintableInterface
# jfield LivesHudWidget lifeInterface xArray animationInterface
global LivesHudWidget__sinit = 0:i64
# jsig LivesHudWidget__clinit -> i64
fn LivesHudWidget__clinit ()
    returning i64
    if ((deref LivesHudWidget__sinit) != 0:i64)
        return 0:i64
    LivesHudWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig LivesHudWidget__initFields i64 -> i64
fn LivesHudWidget__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LivesHudWidget__init_4 i64 i64 i64 i64 i64 -> i64
fn LivesHudWidget__init_4 (this p_animationInterface p_lifeInterface p_location p_direction)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_lifeInterface = (jI p_lifeInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    local l_animationInterface : i64 = p_animationInterface
    local l_lifeInterface : i64 = p_lifeInterface
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__initFields this)
    (LivesHudWidget__uset_lifeInterface this (deref l_lifeInterface))
    local l_size : i64 = (jm_getMaxlives_0 (jm_getLifeInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__uset_xArray this (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__uset_animationInterface this (deref l_animationInterface))
    (LivesHudWidget__uset_updateMaxWidth this (ji ((jm_getMaxlives_0 (LivesHudWidget__uget_lifeInterface this)) * 16:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__uset_updateMaxHeight this 16:i64)
    return 0:i64
# jsig LivesHudWidget__new_4 i64 i64 i64 i64 -> i64
fn LivesHudWidget__new_4 (p_animationInterface p_lifeInterface p_location p_direction)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_lifeInterface = (jI p_lifeInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (LivesHudWidget__clinit)
    local this : i64 = (jnew (deref jcid_LivesHudWidget) (deref jsize_LivesHudWidget))
    (LivesHudWidget__init_4 (deref this) p_animationInterface p_lifeInterface p_location p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LivesHudWidget__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn LivesHudWidget__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_maxLives : i64 = (jm_getMaxlives_0 (jm_getLifeInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69809 : bool = true
    loop ()
        if (not (deref jfirst_N69809))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69809 = false
        if (not (jt (jb ((deref l_index) < (deref l_maxLives)))))
            break;
        (jr_aset (LivesHudWidget__uget_xArray this) (deref l_index) (ji ((jm_getX_0 this) + (ji ((deref l_index) * 16:i64)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LivesHudWidget__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn LivesHudWidget__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    (BasicHud__m_onDisplayChangeEvent_1__hO__xDisplayChangeEvent this (deref l_displayChangeEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__uset_myFontProcessor this (LivesHudWidget__uget_updateMyFontProcessor this))
    return 0:i64
# jsig LivesHudWidget__m_setX_1__pI i64 i64 -> i64
fn LivesHudWidget__m_setX_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    (BasicHud__m_setX_1__hI this (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LivesHudWidget__uset_myFontProcessor this (LivesHudWidget__uget_updateMyFontProcessor this))
    return 0:i64
# jsig LivesHudWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn LivesHudWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (LivesHudWidget__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_get_0 (jm_getLifeInterface_0 this))
    local jfirst_N70275 : bool = true
    loop ()
        jfirst_N70275 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_paintXY_3__hOII__xGraphics_int_int (LivesHudWidget__uget_animationInterface this) (deref l_graphics) (jr_aget (LivesHudWidget__uget_xArray this) (deref l_index)) (jm_getY_0 this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LivesHudWidget__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn LivesHudWidget__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig LivesHudWidget__m_getLifeInterface_0 i64 -> i64
fn LivesHudWidget__m_getLifeInterface_0 (this)
    returning i64
    let this = (jI this)
    return (LivesHudWidget__uget_lifeInterface this)


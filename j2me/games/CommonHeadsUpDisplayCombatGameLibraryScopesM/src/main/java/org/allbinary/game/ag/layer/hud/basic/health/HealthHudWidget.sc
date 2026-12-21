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
# jpackage org.allbinary.game.ag.layer.hud.basic.health
# jclass HealthHudWidget extends BasicHud implements PaintableInterface HealthListenerInterface
# jfield HealthHudWidget healthScale animationInterface healthInterface max xArray gameTickTimeDelayHelper timeDelayHelper slowBeatTimeDelayHelper mediumBeatTimeDelayHelper fastBeatTimeDelayHelper
global HealthHudWidget__sinit = 0:i64
# jsig HealthHudWidget__clinit -> i64
fn HealthHudWidget__clinit ()
    returning i64
    if ((deref HealthHudWidget__sinit) != 0:i64)
        return 0:i64
    HealthHudWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig HealthHudWidget__initFields i64 -> i64
fn HealthHudWidget__initFields (this)
    returning i64
    let this = (jI this)
    (HealthHudWidget__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_timeDelayHelper this (NoTimeDelayHelper__sget_SINGLETON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_slowBeatTimeDelayHelper this (TimeDelayHelper__new_1 1280:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_mediumBeatTimeDelayHelper this (TimeDelayHelper__new_1 640:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_fastBeatTimeDelayHelper this (TimeDelayHelper__new_1 320:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthHudWidget__init_4 i64 i64 i64 i64 i64 -> i64
fn HealthHudWidget__init_4 (this p_animationInterface p_healthInterface p_location p_direction)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    local l_animationInterface : i64 = p_animationInterface
    local l_healthInterface : i64 = p_healthInterface
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__initFields this)
    (HealthHudWidget__uset_animationInterface this (deref l_animationInterface))
    (HealthHudWidget__uset_healthInterface this (deref l_healthInterface))
    (jm_addListener_1__hO (HealthHudWidget__uget_healthInterface this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_healthScale this (ji ((jidiv (jm_getMaxHealth_0 (HealthHudWidget__uget_healthInterface this)) 6:i64) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onHealthChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_updateMaxWidth this (ji ((jm_getMaxHealth_0 (deref l_healthInterface)) * 16:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_updateMaxHeight this 16:i64)
    (HealthHudWidget__uset_xArray this (jr_newArray 30:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthHudWidget__new_4 i64 i64 i64 i64 -> i64
fn HealthHudWidget__new_4 (p_animationInterface p_healthInterface p_location p_direction)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (HealthHudWidget__clinit)
    local this : i64 = (jnew (deref jcid_HealthHudWidget) (deref jsize_HealthHudWidget))
    (HealthHudWidget__init_4 (deref this) p_animationInterface p_healthInterface p_location p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthHudWidget__m_update_0 i64 -> i64
fn HealthHudWidget__m_update_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((HealthHudWidget__uget_xArray this) != 0:i64)))
        local l_index : i64 = 0:i64
        local jfirst_N70183 : bool = true
        loop ()
            if (not (deref jfirst_N70183))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70183 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (HealthHudWidget__uget_xArray this))))))
                break;
            (jr_aset (HealthHudWidget__uget_xArray this) (deref l_index) (ji ((jm_getX_0 this) + (ji ((deref l_index) * 16:i64)))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HealthHudWidget__m_setX_1__pI i64 i64 -> i64
fn HealthHudWidget__m_setX_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    (BasicHud__m_setX_1__hI this (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthHudWidget__m_onHealthChange_0 i64 -> i64
fn HealthHudWidget__m_onHealthChange_0 (this)
    returning i64
    let this = (jI this)
    (HealthHudWidget__uset_max this (jidiv (jm_getHealth_0 (HealthHudWidget__uget_healthInterface this)) (HealthHudWidget__uget_healthScale this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthHudWidget__uset_timeDelayHelper this (NoTimeDelayHelper__sget_SINGLETON))
    if (jt (jb ((jt (jb ((HealthHudWidget__uget_max this) <= 1:i64))) and (jt (jm_isAlive_0 (HealthHudWidget__uget_healthInterface this))))))
        (HealthHudWidget__uset_max this 1:i64)
        if (jt (jb ((ji ((HealthHudWidget__uget_healthScale this) - (jm_getHealth_0 (HealthHudWidget__uget_healthInterface this)))) > (jidiv (ji ((HealthHudWidget__uget_healthScale this) * 2:i64)) 3:i64))))
            (HealthHudWidget__uset_timeDelayHelper this (HealthHudWidget__uget_slowBeatTimeDelayHelper this))
            _;
        else
            if (jt (jb ((ji ((HealthHudWidget__uget_healthScale this) - (jm_getHealth_0 (HealthHudWidget__uget_healthInterface this)))) > (jidiv (HealthHudWidget__uget_healthScale this) 3:i64))))
                (HealthHudWidget__uset_timeDelayHelper this (HealthHudWidget__uget_mediumBeatTimeDelayHelper this))
                _;
            else
                (HealthHudWidget__uset_timeDelayHelper this (HealthHudWidget__uget_fastBeatTimeDelayHelper this))
                _;
            _;
        _;
    return 0:i64
# jsig HealthHudWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HealthHudWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (HealthHudWidget__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71174 : bool = true
    loop ()
        if (not (deref jfirst_N71174))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71174 = false
        if (not (jt (jb ((deref l_index) < (HealthHudWidget__uget_max this)))))
            break;
        if (jt (jm_isTime_1__hL (HealthHudWidget__uget_timeDelayHelper this) (jgetf_startTime (HealthHudWidget__uget_gameTickTimeDelayHelper this))))
            (jm_paintXY_3__hOII__xGraphics_int_int (HealthHudWidget__uget_animationInterface this) (deref l_graphics) (jr_aget (HealthHudWidget__uget_xArray this) (deref l_index)) (jm_getY_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthHudWidget__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn HealthHudWidget__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64


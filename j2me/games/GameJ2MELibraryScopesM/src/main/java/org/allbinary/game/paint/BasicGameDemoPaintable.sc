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
# jpackage org.allbinary.game.paint
# jclass BasicGameDemoPaintable extends StatePaintable
# jfield BasicGameDemoPaintable mainDemoStatePaintable ownershipPaintable helpPaintableInterface currentStatePaintable
global BasicGameDemoPaintable__sinit = 0:i64
# jsig BasicGameDemoPaintable__clinit -> i64
fn BasicGameDemoPaintable__clinit ()
    returning i64
    if ((deref BasicGameDemoPaintable__sinit) != 0:i64)
        return 0:i64
    BasicGameDemoPaintable__sinit = 1:i64
    (StatePaintable__clinit)
    return 0:i64
# jsig BasicGameDemoPaintable__initFields i64 -> i64
fn BasicGameDemoPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGameDemoPaintable__uset_currentStatePaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGameDemoPaintable__init_3 i64 i64 i64 i64 -> i64
fn BasicGameDemoPaintable__init_3 (this p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface)
    returning i64
    let this = (jI this)
    let p_mainDemoStatePaintable = (jI p_mainDemoStatePaintable)
    let p_ownershipPaintable = (jI p_ownershipPaintable)
    let p_helpPaintableInterface = (jI p_helpPaintableInterface)
    local l_mainDemoStatePaintable : i64 = p_mainDemoStatePaintable
    local l_ownershipPaintable : i64 = p_ownershipPaintable
    local l_helpPaintableInterface : i64 = p_helpPaintableInterface
    (StatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameDemoPaintable__initFields this)
    (BasicGameDemoPaintable__uset_mainDemoStatePaintable this (deref l_mainDemoStatePaintable))
    (jm_setCurrentStatePaintable_1__hU this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameDemoPaintable__uset_ownershipPaintable this (deref l_ownershipPaintable))
    (BasicGameDemoPaintable__uset_helpPaintableInterface this (deref l_helpPaintableInterface))
    return 0:i64
# jsig BasicGameDemoPaintable__new_3 i64 i64 i64 -> i64
fn BasicGameDemoPaintable__new_3 (p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface)
    returning i64
    let p_mainDemoStatePaintable = (jI p_mainDemoStatePaintable)
    let p_ownershipPaintable = (jI p_ownershipPaintable)
    let p_helpPaintableInterface = (jI p_helpPaintableInterface)
    (BasicGameDemoPaintable__clinit)
    local this : i64 = (jnew (deref jcid_BasicGameDemoPaintable) (deref jsize_BasicGameDemoPaintable))
    (BasicGameDemoPaintable__init_3 (deref this) p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGameDemoPaintable__m_setState_1__pI i64 i64 -> i64
fn BasicGameDemoPaintable__m_setState_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    if (jt (jb ((deref l_state) == 0:i64)))
        (jm_setCurrentStatePaintable_1__hO this (jm_getMainDemoStatePaintable_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_state) == 1:i64)))
            (jm_setCurrentStatePaintable_1__hO this (BasicGameDemoPaintable__uget_helpPaintableInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_setCurrentStatePaintable_1__hO this (BasicGameDemoPaintable__uget_ownershipPaintable this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig BasicGameDemoPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BasicGameDemoPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (jm_getCurrentStatePaintable_0 this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGameDemoPaintable__m_getHelpPaintableInterface_0 i64 -> i64
fn BasicGameDemoPaintable__m_getHelpPaintableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGameDemoPaintable__uget_helpPaintableInterface this)
# jsig BasicGameDemoPaintable__m_setCurrentStatePaintable_1__pO__xPaintable i64 i64 -> i64
fn BasicGameDemoPaintable__m_setCurrentStatePaintable_1__pO__xPaintable (this p_currentStatePaintable)
    returning i64
    let this = (jI this)
    let p_currentStatePaintable = (jI p_currentStatePaintable)
    local l_currentStatePaintable : i64 = p_currentStatePaintable
    (BasicGameDemoPaintable__uset_currentStatePaintable this (deref l_currentStatePaintable))
    return 0:i64
# jsig BasicGameDemoPaintable__m_getCurrentStatePaintable_0 i64 -> i64
fn BasicGameDemoPaintable__m_getCurrentStatePaintable_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGameDemoPaintable__uget_currentStatePaintable this)
# jsig BasicGameDemoPaintable__m_getMainDemoStatePaintable_0 i64 -> i64
fn BasicGameDemoPaintable__m_getMainDemoStatePaintable_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGameDemoPaintable__uget_mainDemoStatePaintable this)


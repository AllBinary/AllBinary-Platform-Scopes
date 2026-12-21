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
# jpackage org.allbinary.graphics.form
# jclass LockablePaintable extends ItemPaintable
# jfield LockablePaintable animation lockedIndex
global LockablePaintable__sinit = 0:i64
# jsig LockablePaintable__clinit -> i64
fn LockablePaintable__clinit ()
    returning i64
    if ((deref LockablePaintable__sinit) != 0:i64)
        return 0:i64
    LockablePaintable__sinit = 1:i64
    (ItemPaintable__clinit)
    return 0:i64
# jsig LockablePaintable__initFields i64 -> i64
fn LockablePaintable__initFields (this)
    returning i64
    let this = (jI this)
    (LockablePaintable__uset_animation this (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_LOCKED_DEMO_GAME_FEATURE_RESOURCE (LockedResources__s_getInstance_0))) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LockablePaintable__init_1 i64 i64 -> i64
fn LockablePaintable__init_1 (this p_lockedIndex)
    returning i64
    let this = (jI this)
    let p_lockedIndex = (jI p_lockedIndex)
    local l_lockedIndex : i64 = p_lockedIndex
    (ItemPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LockablePaintable__initFields this)
    (LockablePaintable__uset_lockedIndex this (deref l_lockedIndex))
    return 0:i64
# jsig LockablePaintable__new_1 i64 -> i64
fn LockablePaintable__new_1 (p_lockedIndex)
    returning i64
    let p_lockedIndex = (jI p_lockedIndex)
    (LockablePaintable__clinit)
    local this : i64 = (jnew (deref jcid_LockablePaintable) (deref jsize_LockablePaintable))
    (LockablePaintable__init_1 (deref this) p_lockedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockablePaintable__m_paint_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn LockablePaintable__m_paint_4__pOIII__xGraphics_int_int_int (this p_graphics p_currentIndex p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_currentIndex = (jI p_currentIndex)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_currentIndex : i64 = p_currentIndex
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    if (jt (jb ((jt (jm_isLocked_0 (LockedUtil__s_getInstance_0))) and (jt (jb ((deref l_currentIndex) >= (jm_getLockedIndex_0 this)))))))
        (jm_paintXY_3__hOII__xGraphics_int_int (jm_getAnimation_0 this) (deref l_graphics) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LockablePaintable__m_getLockedIndex_0 i64 -> i64
fn LockablePaintable__m_getLockedIndex_0 (this)
    returning i64
    let this = (jI this)
    return (LockablePaintable__uget_lockedIndex this)
# jsig LockablePaintable__m_getAnimation_0 i64 -> i64
fn LockablePaintable__m_getAnimation_0 (this)
    returning i64
    let this = (jI this)
    return (LockablePaintable__uget_animation this)


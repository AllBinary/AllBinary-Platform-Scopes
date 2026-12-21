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
# jpackage org.allbinary.game.displayable.canvas
# jclass PreGameLockablePaintable extends LockablePaintable
# jfield PreGameLockablePaintable halfWidth paintableForm
global PreGameLockablePaintable__sinit = 0:i64
# jsig PreGameLockablePaintable__clinit -> i64
fn PreGameLockablePaintable__clinit ()
    returning i64
    if ((deref PreGameLockablePaintable__sinit) != 0:i64)
        return 0:i64
    PreGameLockablePaintable__sinit = 1:i64
    (LockablePaintable__clinit)
    return 0:i64
# jsig PreGameLockablePaintable__initFields i64 -> i64
fn PreGameLockablePaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameLockablePaintable__init_2 i64 i64 i64 -> i64
fn PreGameLockablePaintable__init_2 (this p_paintableForm p_lockedIndex)
    returning i64
    let this = (jI this)
    let p_paintableForm = (jI p_paintableForm)
    let p_lockedIndex = (jI p_lockedIndex)
    local l_paintableForm : i64 = p_paintableForm
    local l_lockedIndex : i64 = p_lockedIndex
    (LockablePaintable__init_1 this (deref l_lockedIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameLockablePaintable__initFields this)
    (PreGameLockablePaintable__uset_paintableForm this (deref l_paintableForm))
    (PreGameLockablePaintable__uset_halfWidth this (jidiv (jm_getWidth_0 (jm_getWithKey_1__hS (GameFeatureImageCacheFactory__s_getInstance_0) (jgetf_LOCKED_DEMO_GAME_FEATURE_RESOURCE (LockedResources__s_getInstance_0)))) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameLockablePaintable__new_2 i64 i64 -> i64
fn PreGameLockablePaintable__new_2 (p_paintableForm p_lockedIndex)
    returning i64
    let p_paintableForm = (jI p_paintableForm)
    let p_lockedIndex = (jI p_lockedIndex)
    (PreGameLockablePaintable__clinit)
    local this : i64 = (jnew (deref jcid_PreGameLockablePaintable) (deref jsize_PreGameLockablePaintable))
    (PreGameLockablePaintable__init_2 (deref this) p_paintableForm p_lockedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameLockablePaintable__m_paint_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn PreGameLockablePaintable__m_paint_4__pOIII__xGraphics_int_int_int (this p_graphics p_currentIndex p_x p_y)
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
    if (jt (jb ((jt (jm_isLocked_0 (LockedUtil__s_getInstance_0))) and (jt (jb ((jm_getSelectedIndex_0 (jm_getPaintableForm_0 this)) >= (jm_getLockedIndex_0 this)))))))
        (jm_paintXY_3__hOII__xGraphics_int_int (jm_getAnimation_0 this) (deref l_graphics) (ji ((jm_getDx_0 (jm_getPaintableForm_0 this)) - (PreGameLockablePaintable__uget_halfWidth this))) (ji ((jm_getDy_0 (jm_getPaintableForm_0 this)) + 34:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PreGameLockablePaintable__m_getPaintableForm_0 i64 -> i64
fn PreGameLockablePaintable__m_getPaintableForm_0 (this)
    returning i64
    let this = (jI this)
    return (PreGameLockablePaintable__uget_paintableForm this)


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
# jclass PreGameLockableFormPaintableFactory extends ItemPaintableFactory
# jfield PreGameLockableFormPaintableFactory lockedIndex
global PreGameLockableFormPaintableFactory__sinit = 0:i64
# jsig PreGameLockableFormPaintableFactory__clinit -> i64
fn PreGameLockableFormPaintableFactory__clinit ()
    returning i64
    if ((deref PreGameLockableFormPaintableFactory__sinit) != 0:i64)
        return 0:i64
    PreGameLockableFormPaintableFactory__sinit = 1:i64
    (ItemPaintableFactory__clinit)
    return 0:i64
# jsig PreGameLockableFormPaintableFactory__initFields i64 -> i64
fn PreGameLockableFormPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameLockableFormPaintableFactory__init_1 i64 i64 -> i64
fn PreGameLockableFormPaintableFactory__init_1 (this p_lockedIndex)
    returning i64
    let this = (jI this)
    let p_lockedIndex = (jI p_lockedIndex)
    local l_lockedIndex : i64 = p_lockedIndex
    (ItemPaintableFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameLockableFormPaintableFactory__initFields this)
    (PreGameLockableFormPaintableFactory__uset_lockedIndex this (deref l_lockedIndex))
    return 0:i64
# jsig PreGameLockableFormPaintableFactory__new_1 i64 -> i64
fn PreGameLockableFormPaintableFactory__new_1 (p_lockedIndex)
    returning i64
    let p_lockedIndex = (jI p_lockedIndex)
    (PreGameLockableFormPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_PreGameLockableFormPaintableFactory) (deref jsize_PreGameLockableFormPaintableFactory))
    (PreGameLockableFormPaintableFactory__init_1 (deref this) p_lockedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameLockableFormPaintableFactory__m_getInstanceItemPaintable_1__pO__xPaintableForm i64 i64 -> i64
fn PreGameLockableFormPaintableFactory__m_getInstanceItemPaintable_1__pO__xPaintableForm (this p_paintableForm)
    returning i64
    let this = (jI this)
    let p_paintableForm = (jI p_paintableForm)
    local l_paintableForm : i64 = p_paintableForm
    return (PreGameLockablePaintable__new_2 (deref l_paintableForm) (PreGameLockableFormPaintableFactory__uget_lockedIndex this))


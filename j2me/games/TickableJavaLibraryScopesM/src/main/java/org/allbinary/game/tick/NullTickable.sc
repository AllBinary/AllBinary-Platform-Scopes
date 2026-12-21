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
# jpackage org.allbinary.game.tick
# jclass NullTickable extends Object implements TickableInterface
# jfield NullTickable NAME
global NullTickable__sinit = 0:i64
global NullTickable__sv_SINGLETON = 0:i64
# jsig NullTickable__sget_SINGLETON -> i64
fn NullTickable__sget_SINGLETON ()
    returning i64
    (NullTickable__clinit)
    return (deref NullTickable__sv_SINGLETON)
# jsig NullTickable__sset_SINGLETON i64 -> i64
fn NullTickable__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullTickable__clinit)
    NullTickable__sv_SINGLETON = v
    return v
# jsig NullTickable__clinit -> i64
fn NullTickable__clinit ()
    returning i64
    if ((deref NullTickable__sinit) != 0:i64)
        return 0:i64
    NullTickable__sinit = 1:i64
    (Object__clinit)
    NullTickable__sv_SINGLETON = (NullTickable__new_0)
    return 0:i64
# jsig NullTickable__initFields i64 -> i64
fn NullTickable__initFields (this)
    returning i64
    let this = (jI this)
    (NullTickable__uset_NAME this (jr_str "NulLTickable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullTickable__init_0 i64 -> i64
fn NullTickable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullTickable__initFields this)
# jsig NullTickable__new_0 -> i64
fn NullTickable__new_0 ()
    returning i64
    (NullTickable__clinit)
    local this : i64 = (jnew (deref jcid_NullTickable) (deref jsize_NullTickable))
    (NullTickable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullTickable__s_getInstance_0 -> i64
fn NullTickable__s_getInstance_0 ()
    returning i64
    (NullTickable__clinit)
    return (NullTickable__sget_SINGLETON)
# jsig NullTickable__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NullTickable__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64
# jsig NullTickable__m_getName_0 i64 -> i64
fn NullTickable__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (NullTickable__uget_NAME this)


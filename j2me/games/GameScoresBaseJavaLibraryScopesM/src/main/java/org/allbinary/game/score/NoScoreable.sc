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
# jpackage org.allbinary.game.score
# jclass NoScoreable extends Scoreable
global NoScoreable__sinit = 0:i64
global NoScoreable__sv_SINGLETON = 0:i64
# jsig NoScoreable__sget_SINGLETON -> i64
fn NoScoreable__sget_SINGLETON ()
    returning i64
    (NoScoreable__clinit)
    return (deref NoScoreable__sv_SINGLETON)
# jsig NoScoreable__sset_SINGLETON i64 -> i64
fn NoScoreable__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoScoreable__clinit)
    NoScoreable__sv_SINGLETON = v
    return v
# jsig NoScoreable__clinit -> i64
fn NoScoreable__clinit ()
    returning i64
    if ((deref NoScoreable__sinit) != 0:i64)
        return 0:i64
    NoScoreable__sinit = 1:i64
    (Scoreable__clinit)
    NoScoreable__sv_SINGLETON = (NoScoreable__new_0)
    return 0:i64
# jsig NoScoreable__initFields i64 -> i64
fn NoScoreable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoScoreable__s_getInstance_0 -> i64
fn NoScoreable__s_getInstance_0 ()
    returning i64
    (NoScoreable__clinit)
    return (NoScoreable__sget_SINGLETON)
# jsig NoScoreable__init_0 i64 -> i64
fn NoScoreable__init_0 (this)
    returning i64
    let this = (jI this)
    (Scoreable__init_1 this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoScoreable__initFields this)
    return 0:i64
# jsig NoScoreable__new_0 -> i64
fn NoScoreable__new_0 ()
    returning i64
    (NoScoreable__clinit)
    local this : i64 = (jnew (deref jcid_NoScoreable) (deref jsize_NoScoreable))
    (NoScoreable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoScoreable__m_addPoints_1__pI i64 i64 -> i64
fn NoScoreable__m_addPoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    return 0:i64
# jsig NoScoreable__m_removePoints_1__pI i64 i64 -> i64
fn NoScoreable__m_removePoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    return 0:i64


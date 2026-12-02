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
# jclass Scoreable extends Object implements ScoreableInterface
# jfield Scoreable points
global Scoreable__sinit = 0:i64
global Scoreable__sv_ID = 0:i64
# jsig Scoreable__sget_ID -> i64
fn Scoreable__sget_ID ()
    returning i64
    (Scoreable__clinit)
    return (deref Scoreable__sv_ID)
# jsig Scoreable__sset_ID i64 -> i64
fn Scoreable__sset_ID (v)
    returning i64
    let v = (jI v)
    (Scoreable__clinit)
    Scoreable__sv_ID = v
    return v
# jsig Scoreable__clinit -> i64
fn Scoreable__clinit ()
    returning i64
    if ((deref Scoreable__sinit) != 0:i64)
        return 0:i64
    Scoreable__sinit = 1:i64
    (Object__clinit)
    Scoreable__sv_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 3:i64)
    return 0:i64
# jsig Scoreable__initFields i64 -> i64
fn Scoreable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Scoreable__init_1 i64 i64 -> i64
fn Scoreable__init_1 (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Scoreable__initFields this)
    (Scoreable__uset_points this (deref l_points))
    return 0:i64
# jsig Scoreable__new_1 i64 -> i64
fn Scoreable__new_1 (p_points)
    returning i64
    let p_points = (jI p_points)
    (Scoreable__clinit)
    local this : i64 = (jnew (deref jcid_Scoreable) (deref jsize_Scoreable))
    (Scoreable__init_1 (deref this) p_points)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Scoreable__m_addPoints_1__pI i64 i64 -> i64
fn Scoreable__m_addPoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Scoreable__uset_points this (ji ((Scoreable__uget_points this) + (deref l_points))))
    return 0:i64
# jsig Scoreable__m_removePoints_1__pI i64 i64 -> i64
fn Scoreable__m_removePoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Scoreable__uset_points this (ji ((Scoreable__uget_points this) - (deref l_points))))
    return 0:i64
# jsig Scoreable__m_setPoints_1__pI i64 i64 -> i64
fn Scoreable__m_setPoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Scoreable__uset_points this (deref l_points))
    return 0:i64
# jsig Scoreable__m_getPoints_0 i64 -> i64
fn Scoreable__m_getPoints_0 (this)
    returning i64
    let this = (jI this)
    return (Scoreable__uget_points this)


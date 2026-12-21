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
# jpackage org.allbinary.vector
# jclass VectorInfo extends Object
# jfield VectorInfo width height points totalFrames
global VectorInfo__sinit = 0:i64
# jsig VectorInfo__clinit -> i64
fn VectorInfo__clinit ()
    returning i64
    if ((deref VectorInfo__sinit) != 0:i64)
        return 0:i64
    VectorInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorInfo__initFields i64 -> i64
fn VectorInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorInfo__init_4 i64 i64 i64 i64 i64 -> i64
fn VectorInfo__init_4 (this p_width p_height p_points p_totalFrames)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_points = (jI p_points)
    let p_totalFrames = (jI p_totalFrames)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_points : i64 = p_points
    local l_totalFrames : i64 = p_totalFrames
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorInfo__initFields this)
    (VectorInfo__uset_width this (deref l_width))
    (VectorInfo__uset_height this (deref l_height))
    (VectorInfo__uset_points this (deref l_points))
    (VectorInfo__uset_totalFrames this (deref l_totalFrames))
    return 0:i64
# jsig VectorInfo__new_4 i64 i64 i64 i64 -> i64
fn VectorInfo__new_4 (p_width p_height p_points p_totalFrames)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_points = (jI p_points)
    let p_totalFrames = (jI p_totalFrames)
    (VectorInfo__clinit)
    local this : i64 = (jnew (deref jcid_VectorInfo) (deref jsize_VectorInfo))
    (VectorInfo__init_4 (deref this) p_width p_height p_points p_totalFrames)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorInfo__m_getWidth_0 i64 -> i64
fn VectorInfo__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (VectorInfo__uget_width this)
# jsig VectorInfo__m_setWidth_1__pI i64 i64 -> i64
fn VectorInfo__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (VectorInfo__uset_width this (deref l_width))
    return 0:i64
# jsig VectorInfo__m_getHeight_0 i64 -> i64
fn VectorInfo__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (VectorInfo__uget_height this)
# jsig VectorInfo__m_setHeight_1__pI i64 i64 -> i64
fn VectorInfo__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (VectorInfo__uset_height this (deref l_height))
    return 0:i64
# jsig VectorInfo__m_getPoints_0 i64 -> i64
fn VectorInfo__m_getPoints_0 (this)
    returning i64
    let this = (jI this)
    return (VectorInfo__uget_points this)
# jsig VectorInfo__m_setPoints_1__pA__xintAA i64 i64 -> i64
fn VectorInfo__m_setPoints_1__pA__xintAA (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (VectorInfo__uset_points this (deref l_points))
    return 0:i64
# jsig VectorInfo__m_getTotalFrames_0 i64 -> i64
fn VectorInfo__m_getTotalFrames_0 (this)
    returning i64
    let this = (jI this)
    return (VectorInfo__uget_totalFrames this)
# jsig VectorInfo__m_setTotalFrames_1__pI i64 i64 -> i64
fn VectorInfo__m_setTotalFrames_1__pI (this p_totalFrames)
    returning i64
    let this = (jI this)
    let p_totalFrames = (jI p_totalFrames)
    local l_totalFrames : i64 = p_totalFrames
    (VectorInfo__uset_totalFrames this (deref l_totalFrames))
    return 0:i64


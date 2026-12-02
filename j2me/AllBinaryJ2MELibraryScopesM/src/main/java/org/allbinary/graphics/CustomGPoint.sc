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
# jpackage org.allbinary.graphics
# jclass CustomGPoint extends GPoint
# jfield CustomGPoint cx cy cz
global CustomGPoint__sinit = 0:i64
global CustomGPoint__sv_NULL_CUSTOM_POINT = 0:i64
# jsig CustomGPoint__sget_NULL_CUSTOM_POINT -> i64
fn CustomGPoint__sget_NULL_CUSTOM_POINT ()
    returning i64
    (CustomGPoint__clinit)
    return (deref CustomGPoint__sv_NULL_CUSTOM_POINT)
# jsig CustomGPoint__sset_NULL_CUSTOM_POINT i64 -> i64
fn CustomGPoint__sset_NULL_CUSTOM_POINT (v)
    returning i64
    let v = (jI v)
    (CustomGPoint__clinit)
    CustomGPoint__sv_NULL_CUSTOM_POINT = v
    return v
# jsig CustomGPoint__clinit -> i64
fn CustomGPoint__clinit ()
    returning i64
    if ((deref CustomGPoint__sinit) != 0:i64)
        return 0:i64
    CustomGPoint__sinit = 1:i64
    (GPoint__clinit)
    CustomGPoint__sv_NULL_CUSTOM_POINT = (CustomGPoint__new_3 0:i64 0:i64 0:i64)
    return 0:i64
# jsig CustomGPoint__initFields i64 -> i64
fn CustomGPoint__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomGPoint__s_getInstance_1__pO i64 -> i64
fn CustomGPoint__s_getInstance_1__pO (p_point)
    returning i64
    let p_point = (jI p_point)
    (CustomGPoint__clinit)
    local l_point : i64 = p_point
    return (CustomGPoint__new_3 (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (jm_getZ_0 (deref l_point)))
# jsig CustomGPoint__s_getInstance3_2__pII i64 i64 -> i64
fn CustomGPoint__s_getInstance3_2__pII (p_x p_y)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (CustomGPoint__clinit)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return (CustomGPoint__new_3 (deref l_x) (deref l_y) 3:i64)
# jsig CustomGPoint__init_3 i64 i64 i64 i64 -> i64
fn CustomGPoint__init_3 (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (GPoint__init_3 this (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomGPoint__initFields this)
    return 0:i64
# jsig CustomGPoint__new_3 i64 i64 i64 -> i64
fn CustomGPoint__new_3 (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (CustomGPoint__clinit)
    local this : i64 = (jnew (deref jcid_CustomGPoint) (deref jsize_CustomGPoint))
    (CustomGPoint__init_3 (deref this) p_x p_y p_z)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomGPoint__m_setX_1__pI i64 i64 -> i64
fn CustomGPoint__m_setX_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    (CustomGPoint__uset_cx this (deref l_x))
    return 0:i64
# jsig CustomGPoint__m_getX_0 i64 -> i64
fn CustomGPoint__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (CustomGPoint__uget_cx this)
# jsig CustomGPoint__m_setY_1__pI i64 i64 -> i64
fn CustomGPoint__m_setY_1__pI (this p_y)
    returning i64
    let this = (jI this)
    let p_y = (jI p_y)
    local l_y : i64 = p_y
    (CustomGPoint__uset_cy this (deref l_y))
    return 0:i64
# jsig CustomGPoint__m_getY_0 i64 -> i64
fn CustomGPoint__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (CustomGPoint__uget_cy this)
# jsig CustomGPoint__m_setZ_1__pI i64 i64 -> i64
fn CustomGPoint__m_setZ_1__pI (this p_z)
    returning i64
    let this = (jI this)
    let p_z = (jI p_z)
    local l_z : i64 = p_z
    (CustomGPoint__uset_cz this (deref l_z))
    return 0:i64
# jsig CustomGPoint__m_getZ_0 i64 -> i64
fn CustomGPoint__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (CustomGPoint__uget_cz this)


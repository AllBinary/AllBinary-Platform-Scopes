#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.view
# jclass ViewPosition extends ViewPositionBase
# jfield ViewPosition allbinaryLayer
global ViewPosition__sinit = 0:i64
# jsig ViewPosition__clinit -> i64
fn ViewPosition__clinit ()
    returning i64
    if ((deref ViewPosition__sinit) != 0:i64)
        return 0:i64
    ViewPosition__sinit = 1:i64
    (ViewPositionBase__clinit)
    return 0:i64
# jsig ViewPosition__initFields i64 -> i64
fn ViewPosition__initFields (this)
    returning i64
    let this = (jI this)
    (ViewPosition__uset_allbinaryLayer this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewPosition__s_getInstanceD_0 -> i64
fn ViewPosition__s_getInstanceD_0 ()
    returning i64
    (ViewPosition__clinit)
    return (ViewPosition__new_3 0:i64 0:i64 0:i64)
# jsig ViewPosition__init_3 i64 i64 i64 i64 -> i64
fn ViewPosition__init_3 (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (ViewPositionBase__init_3 this (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewPosition__initFields this)
    return 0:i64
# jsig ViewPosition__new_3 i64 i64 i64 -> i64
fn ViewPosition__new_3 (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (ViewPosition__clinit)
    local this : i64 = (jnew (deref jcid_ViewPosition) (deref jsize_ViewPosition))
    (ViewPosition__init_3 (deref this) p_x p_y p_z)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewPosition__m_getX_0 i64 -> i64
fn ViewPosition__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getXP_0 (ViewPosition__uget_allbinaryLayer this))
# jsig ViewPosition__m_getY_0 i64 -> i64
fn ViewPosition__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getYP_0 (ViewPosition__uget_allbinaryLayer this))
# jsig ViewPosition__m_getZ_0 i64 -> i64
fn ViewPosition__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getZP_0 (ViewPosition__uget_allbinaryLayer this))
# jsig ViewPosition__m_getX2_0 i64 -> i64
fn ViewPosition__m_getX2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getX_0 this) + (jm_getWidth_0 (ViewPosition__uget_allbinaryLayer this))))
# jsig ViewPosition__m_getY2_0 i64 -> i64
fn ViewPosition__m_getY2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getY_0 this) + (jm_getHeight_0 (ViewPosition__uget_allbinaryLayer this))))
# jsig ViewPosition__m_getZ2_0 i64 -> i64
fn ViewPosition__m_getZ2_0 (this)
    returning i64
    let this = (jI this)
    return (ji (jladd (jm_getZ_0 this) (jm_getDepth_0 (ViewPosition__uget_allbinaryLayer this))))
# jsig ViewPosition__m_setAllbinaryLayer_1__pO__xAny i64 i64 -> i64
fn ViewPosition__m_setAllbinaryLayer_1__pO__xAny (this p_allbinaryLayer)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    (ViewPosition__uset_allbinaryLayer this (deref l_allbinaryLayer))
    return 0:i64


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
# jpackage org.allbinary.view
# jclass ViewPositionBase extends GPoint
global ViewPositionBase__sinit = 0:i64
global ViewPositionBase__sv_NULL_VIEW_POSITION = 0:i64
# jsig ViewPositionBase__sget_NULL_VIEW_POSITION -> i64
fn ViewPositionBase__sget_NULL_VIEW_POSITION ()
    returning i64
    (ViewPositionBase__clinit)
    return (deref ViewPositionBase__sv_NULL_VIEW_POSITION)
# jsig ViewPositionBase__sset_NULL_VIEW_POSITION i64 -> i64
fn ViewPositionBase__sset_NULL_VIEW_POSITION (v)
    returning i64
    let v = (jI v)
    (ViewPositionBase__clinit)
    ViewPositionBase__sv_NULL_VIEW_POSITION = v
    return v
# jsig ViewPositionBase__clinit -> i64
fn ViewPositionBase__clinit ()
    returning i64
    if ((deref ViewPositionBase__sinit) != 0:i64)
        return 0:i64
    ViewPositionBase__sinit = 1:i64
    (GPoint__clinit)
    ViewPositionBase__sv_NULL_VIEW_POSITION = (ViewPositionBase__new_3 0:i64 0:i64 0:i64)
    return 0:i64
# jsig ViewPositionBase__initFields i64 -> i64
fn ViewPositionBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewPositionBase__init_3 i64 i64 i64 i64 -> i64
fn ViewPositionBase__init_3 (this p_x p_y p_z)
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
    (ViewPositionBase__initFields this)
    return 0:i64
# jsig ViewPositionBase__new_3 i64 i64 i64 -> i64
fn ViewPositionBase__new_3 (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (ViewPositionBase__clinit)
    local this : i64 = (jnew (deref jcid_ViewPositionBase) (deref jsize_ViewPositionBase))
    (ViewPositionBase__init_3 (deref this) p_x p_y p_z)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewPositionBase__m_getX2_0 i64 -> i64
fn ViewPositionBase__m_getX2_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getX_0 this)
# jsig ViewPositionBase__m_getY2_0 i64 -> i64
fn ViewPositionBase__m_getY2_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getY_0 this)
# jsig ViewPositionBase__m_getZ2_0 i64 -> i64
fn ViewPositionBase__m_getZ2_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getZ_0 this)
# jsig ViewPositionBase__m_setAllbinaryLayer_1__pO__xAny i64 i64 -> i64
fn ViewPositionBase__m_setAllbinaryLayer_1__pO__xAny (this p_allbinaryLayer)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    return 0:i64


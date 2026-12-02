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
# jclass StaticViewPosition extends ViewPosition
global StaticViewPosition__sinit = 0:i64
# jsig StaticViewPosition__clinit -> i64
fn StaticViewPosition__clinit ()
    returning i64
    if ((deref StaticViewPosition__sinit) != 0:i64)
        return 0:i64
    StaticViewPosition__sinit = 1:i64
    (ViewPosition__clinit)
    return 0:i64
# jsig StaticViewPosition__initFields i64 -> i64
fn StaticViewPosition__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StaticViewPosition__init_3 i64 i64 i64 i64 -> i64
fn StaticViewPosition__init_3 (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (ViewPosition__init_3 this (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticViewPosition__initFields this)
    return 0:i64
# jsig StaticViewPosition__new_3 i64 i64 i64 -> i64
fn StaticViewPosition__new_3 (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (StaticViewPosition__clinit)
    local this : i64 = (jnew (deref jcid_StaticViewPosition) (deref jsize_StaticViewPosition))
    (StaticViewPosition__init_3 (deref this) p_x p_y p_z)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticViewPosition__m_getX_0 i64 -> i64
fn StaticViewPosition__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRawX_0 this)
# jsig StaticViewPosition__m_getY_0 i64 -> i64
fn StaticViewPosition__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRawY_0 this)
# jsig StaticViewPosition__m_getZ_0 i64 -> i64
fn StaticViewPosition__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRawZ_0 this)


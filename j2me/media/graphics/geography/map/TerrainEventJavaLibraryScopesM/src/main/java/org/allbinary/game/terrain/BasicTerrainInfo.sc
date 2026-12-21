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
# jpackage org.allbinary.game.terrain
# jclass BasicTerrainInfo extends Object
# jfield BasicTerrainInfo angle
global BasicTerrainInfo__sinit = 0:i64
global BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO = 0:i64
# jsig BasicTerrainInfo__sget_NULL_BASIC_TERRAIN_INFO -> i64
fn BasicTerrainInfo__sget_NULL_BASIC_TERRAIN_INFO ()
    returning i64
    (BasicTerrainInfo__clinit)
    return (deref BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO)
# jsig BasicTerrainInfo__sset_NULL_BASIC_TERRAIN_INFO i64 -> i64
fn BasicTerrainInfo__sset_NULL_BASIC_TERRAIN_INFO (v)
    returning i64
    let v = (jI v)
    (BasicTerrainInfo__clinit)
    BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO = v
    return v
# jsig BasicTerrainInfo__clinit -> i64
fn BasicTerrainInfo__clinit ()
    returning i64
    if ((deref BasicTerrainInfo__sinit) != 0:i64)
        return 0:i64
    BasicTerrainInfo__sinit = 1:i64
    (Object__clinit)
    BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO = (BasicTerrainInfo__new_1 (jgetf_NOT_ANGLE (AngleFactory__s_getInstance_0)))
    return 0:i64
# jsig BasicTerrainInfo__initFields i64 -> i64
fn BasicTerrainInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTerrainInfo__init_1 i64 i64 -> i64
fn BasicTerrainInfo__init_1 (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTerrainInfo__initFields this)
    (BasicTerrainInfo__uset_angle this (deref l_angle))
    return 0:i64
# jsig BasicTerrainInfo__new_1 i64 -> i64
fn BasicTerrainInfo__new_1 (p_angle)
    returning i64
    let p_angle = (jI p_angle)
    (BasicTerrainInfo__clinit)
    local this : i64 = (jnew (deref jcid_BasicTerrainInfo) (deref jsize_BasicTerrainInfo))
    (BasicTerrainInfo__init_1 (deref this) p_angle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTerrainInfo__m_getAngle_0 i64 -> i64
fn BasicTerrainInfo__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (BasicTerrainInfo__uget_angle this)
# jsig BasicTerrainInfo__m_setAngle_1__pO__xAngle i64 i64 -> i64
fn BasicTerrainInfo__m_setAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (BasicTerrainInfo__uset_angle this (deref l_angle))
    return 0:i64


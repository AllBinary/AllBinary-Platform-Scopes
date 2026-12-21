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
# jclass TerrainEvent extends AllBinaryEventObject
# jfield TerrainEvent basicTerrainInfo
global TerrainEvent__sinit = 0:i64
# jsig TerrainEvent__clinit -> i64
fn TerrainEvent__clinit ()
    returning i64
    if ((deref TerrainEvent__sinit) != 0:i64)
        return 0:i64
    TerrainEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig TerrainEvent__initFields i64 -> i64
fn TerrainEvent__initFields (this)
    returning i64
    let this = (jI this)
    (TerrainEvent__uset_basicTerrainInfo this (BasicTerrainInfo__sget_NULL_BASIC_TERRAIN_INFO))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEvent__init_1 i64 i64 -> i64
fn TerrainEvent__init_1 (this p_basicTerrainInfo)
    returning i64
    let this = (jI this)
    let p_basicTerrainInfo = (jI p_basicTerrainInfo)
    local l_basicTerrainInfo : i64 = p_basicTerrainInfo
    (AllBinaryEventObject__init_1 this (deref l_basicTerrainInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TerrainEvent__initFields this)
    (jm_setBasicTerrainInfo_1__hO this (TerrainEvent__uget_basicTerrainInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEvent__new_1 i64 -> i64
fn TerrainEvent__new_1 (p_basicTerrainInfo)
    returning i64
    let p_basicTerrainInfo = (jI p_basicTerrainInfo)
    (TerrainEvent__clinit)
    local this : i64 = (jnew (deref jcid_TerrainEvent) (deref jsize_TerrainEvent))
    (TerrainEvent__init_1 (deref this) p_basicTerrainInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainEvent__m_toString_0 i64 -> i64
fn TerrainEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "TerrainEvent: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "LayerInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (TerrainEvent__uget_basicTerrainInfo this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TerrainEvent__m_getBasicTerrainInfo_0 i64 -> i64
fn TerrainEvent__m_getBasicTerrainInfo_0 (this)
    returning i64
    let this = (jI this)
    return (TerrainEvent__uget_basicTerrainInfo this)
# jsig TerrainEvent__m_setBasicTerrainInfo_1__pO__xBasicTerrainInfo i64 i64 -> i64
fn TerrainEvent__m_setBasicTerrainInfo_1__pO__xBasicTerrainInfo (this p_basicTerrainInfo)
    returning i64
    let this = (jI this)
    let p_basicTerrainInfo = (jI p_basicTerrainInfo)
    local l_basicTerrainInfo : i64 = p_basicTerrainInfo
    (TerrainEvent__uset_basicTerrainInfo this (deref l_basicTerrainInfo))
    return 0:i64
# jsig TerrainEvent__m_setBasicTerrainInfoForCircularStaticPool_1__pO__xBasicTerrainInfo i64 i64 -> i64
fn TerrainEvent__m_setBasicTerrainInfoForCircularStaticPool_1__pO__xBasicTerrainInfo (this p_basicTerrainInfo)
    returning i64
    let this = (jI this)
    let p_basicTerrainInfo = (jI p_basicTerrainInfo)
    local l_basicTerrainInfo : i64 = p_basicTerrainInfo
    (TerrainEvent__uset_basicTerrainInfo this (deref l_basicTerrainInfo))
    return 0:i64


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.input.form
# jclass PrimaryWaypointHelper extends Object
# jfield PrimaryWaypointHelper waypointLayer
global PrimaryWaypointHelper__sinit = 0:i64
global PrimaryWaypointHelper__sv_instance = 0:i64
# jsig PrimaryWaypointHelper__sget_instance -> i64
fn PrimaryWaypointHelper__sget_instance ()
    returning i64
    (PrimaryWaypointHelper__clinit)
    return (deref PrimaryWaypointHelper__sv_instance)
# jsig PrimaryWaypointHelper__sset_instance i64 -> i64
fn PrimaryWaypointHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (PrimaryWaypointHelper__clinit)
    PrimaryWaypointHelper__sv_instance = v
    return v
# jsig PrimaryWaypointHelper__clinit -> i64
fn PrimaryWaypointHelper__clinit ()
    returning i64
    if ((deref PrimaryWaypointHelper__sinit) != 0:i64)
        return 0:i64
    PrimaryWaypointHelper__sinit = 1:i64
    (Object__clinit)
    PrimaryWaypointHelper__sv_instance = (PrimaryWaypointHelper__new_0)
    return 0:i64
# jsig PrimaryWaypointHelper__initFields i64 -> i64
fn PrimaryWaypointHelper__initFields (this)
    returning i64
    let this = (jI this)
    (PrimaryWaypointHelper__uset_waypointLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimaryWaypointHelper__s_getInstance_0 -> i64
fn PrimaryWaypointHelper__s_getInstance_0 ()
    returning i64
    (PrimaryWaypointHelper__clinit)
    return (PrimaryWaypointHelper__sget_instance)
# jsig PrimaryWaypointHelper__init_0 i64 -> i64
fn PrimaryWaypointHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimaryWaypointHelper__initFields this)
    return 0:i64
# jsig PrimaryWaypointHelper__new_0 -> i64
fn PrimaryWaypointHelper__new_0 ()
    returning i64
    (PrimaryWaypointHelper__clinit)
    local this : i64 = (jnew (deref jcid_PrimaryWaypointHelper) (deref jsize_PrimaryWaypointHelper))
    (PrimaryWaypointHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimaryWaypointHelper__m_getWaypointLayer_0 i64 -> i64
fn PrimaryWaypointHelper__m_getWaypointLayer_0 (this)
    returning i64
    let this = (jI this)
    return (PrimaryWaypointHelper__uget_waypointLayer this)
# jsig PrimaryWaypointHelper__m_setWaypointLayer_1__pO__xWaypointLayer i64 i64 -> i64
fn PrimaryWaypointHelper__m_setWaypointLayer_1__pO__xWaypointLayer (this p_waypointLayer)
    returning i64
    let this = (jI this)
    let p_waypointLayer = (jI p_waypointLayer)
    local l_waypointLayer : i64 = p_waypointLayer
    (PrimaryWaypointHelper__uset_waypointLayer this (deref l_waypointLayer))
    return 0:i64


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer
# jclass AdvancedRTSLayerUtil extends Object
global AdvancedRTSLayerUtil__sinit = 0:i64
global AdvancedRTSLayerUtil__sv_instance = 0:i64
# jsig AdvancedRTSLayerUtil__sget_instance -> i64
fn AdvancedRTSLayerUtil__sget_instance ()
    returning i64
    (AdvancedRTSLayerUtil__clinit)
    return (deref AdvancedRTSLayerUtil__sv_instance)
# jsig AdvancedRTSLayerUtil__sset_instance i64 -> i64
fn AdvancedRTSLayerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvancedRTSLayerUtil__clinit)
    AdvancedRTSLayerUtil__sv_instance = v
    return v
# jsig AdvancedRTSLayerUtil__clinit -> i64
fn AdvancedRTSLayerUtil__clinit ()
    returning i64
    if ((deref AdvancedRTSLayerUtil__sinit) != 0:i64)
        return 0:i64
    AdvancedRTSLayerUtil__sinit = 1:i64
    (Object__clinit)
    AdvancedRTSLayerUtil__sv_instance = (AdvancedRTSLayerUtil__new_0)
    return 0:i64
# jsig AdvancedRTSLayerUtil__initFields i64 -> i64
fn AdvancedRTSLayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvancedRTSLayerUtil__init_0 i64 -> i64
fn AdvancedRTSLayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AdvancedRTSLayerUtil__initFields this)
# jsig AdvancedRTSLayerUtil__new_0 -> i64
fn AdvancedRTSLayerUtil__new_0 ()
    returning i64
    (AdvancedRTSLayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedRTSLayerUtil) (deref jsize_AdvancedRTSLayerUtil))
    (AdvancedRTSLayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvancedRTSLayerUtil__s_getInstance_0 -> i64
fn AdvancedRTSLayerUtil__s_getInstance_0 ()
    returning i64
    (AdvancedRTSLayerUtil__clinit)
    return (AdvancedRTSLayerUtil__sget_instance)
# jsig AdvancedRTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO__xBaseRaceTrackGeographicMap i64 i64 -> i64
fn AdvancedRTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO__xBaseRaceTrackGeographicMap (this p_baseRaceTrackGeographicMap)
    returning i64
    let this = (jI this)
    let p_baseRaceTrackGeographicMap = (jI p_baseRaceTrackGeographicMap)
    local l_baseRaceTrackGeographicMap : i64 = p_baseRaceTrackGeographicMap
    local l_hashtable : i64 = (jm_createFakeRTSLayerHashtable_1__hO__xBaseRaceTrackGeographicMap (RTSLayerUtil__s_getInstance_0) (deref l_baseRaceTrackGeographicMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (deref l_hashtable) (WorkWaypoint__sget_ID) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 50:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)


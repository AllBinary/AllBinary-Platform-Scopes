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
# jpackage org.allbinary.media.graphics.geography.map.racetrack.threed
# jclass AllBinaryThreedTiledLayerFactory extends Object
global AllBinaryThreedTiledLayerFactory__sinit = 0:i64
global AllBinaryThreedTiledLayerFactory__sv_instance = 0:i64
# jsig AllBinaryThreedTiledLayerFactory__sget_instance -> i64
fn AllBinaryThreedTiledLayerFactory__sget_instance ()
    returning i64
    (AllBinaryThreedTiledLayerFactory__clinit)
    return (deref AllBinaryThreedTiledLayerFactory__sv_instance)
# jsig AllBinaryThreedTiledLayerFactory__sset_instance i64 -> i64
fn AllBinaryThreedTiledLayerFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AllBinaryThreedTiledLayerFactory__clinit)
    AllBinaryThreedTiledLayerFactory__sv_instance = v
    return v
# jsig AllBinaryThreedTiledLayerFactory__clinit -> i64
fn AllBinaryThreedTiledLayerFactory__clinit ()
    returning i64
    if ((deref AllBinaryThreedTiledLayerFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryThreedTiledLayerFactory__sinit = 1:i64
    (Object__clinit)
    AllBinaryThreedTiledLayerFactory__sv_instance = (AllBinaryThreedTiledLayerFactory__new_0)
    return 0:i64
# jsig AllBinaryThreedTiledLayerFactory__initFields i64 -> i64
fn AllBinaryThreedTiledLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryThreedTiledLayerFactory__init_0 i64 -> i64
fn AllBinaryThreedTiledLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryThreedTiledLayerFactory__initFields this)
# jsig AllBinaryThreedTiledLayerFactory__new_0 -> i64
fn AllBinaryThreedTiledLayerFactory__new_0 ()
    returning i64
    (AllBinaryThreedTiledLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryThreedTiledLayerFactory) (deref jsize_AllBinaryThreedTiledLayerFactory))
    (AllBinaryThreedTiledLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryThreedTiledLayerFactory__s_getInstance_0 -> i64
fn AllBinaryThreedTiledLayerFactory__s_getInstance_0 ()
    returning i64
    (AllBinaryThreedTiledLayerFactory__clinit)
    return (AllBinaryThreedTiledLayerFactory__sget_instance)
# jsig AllBinaryThreedTiledLayerFactory__m_getInstance_2__pOO__xRaceTrackInfo_RaceTrackData i64 i64 i64 -> i64
fn AllBinaryThreedTiledLayerFactory__m_getInstance_2__pOO__xRaceTrackInfo_RaceTrackData (this p_raceTrackInfo p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackInfo : i64 = p_raceTrackInfo
    local l_raceTrackData : i64 = p_raceTrackData
    (jthrow (Exception__new_1 (jr_str "No Threed")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


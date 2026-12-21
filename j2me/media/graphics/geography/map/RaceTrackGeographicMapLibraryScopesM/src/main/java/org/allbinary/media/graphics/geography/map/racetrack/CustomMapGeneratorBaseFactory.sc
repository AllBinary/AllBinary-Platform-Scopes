#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass CustomMapGeneratorBaseFactory extends Object
global CustomMapGeneratorBaseFactory__sinit = 0:i64
global CustomMapGeneratorBaseFactory__sv_instance = 0:i64
# jsig CustomMapGeneratorBaseFactory__sget_instance -> i64
fn CustomMapGeneratorBaseFactory__sget_instance ()
    returning i64
    (CustomMapGeneratorBaseFactory__clinit)
    return (deref CustomMapGeneratorBaseFactory__sv_instance)
# jsig CustomMapGeneratorBaseFactory__sset_instance i64 -> i64
fn CustomMapGeneratorBaseFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CustomMapGeneratorBaseFactory__clinit)
    CustomMapGeneratorBaseFactory__sv_instance = v
    return v
# jsig CustomMapGeneratorBaseFactory__clinit -> i64
fn CustomMapGeneratorBaseFactory__clinit ()
    returning i64
    if ((deref CustomMapGeneratorBaseFactory__sinit) != 0:i64)
        return 0:i64
    CustomMapGeneratorBaseFactory__sinit = 1:i64
    (Object__clinit)
    CustomMapGeneratorBaseFactory__sv_instance = (CustomMapGeneratorBaseFactory__new_0)
    return 0:i64
# jsig CustomMapGeneratorBaseFactory__initFields i64 -> i64
fn CustomMapGeneratorBaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomMapGeneratorBaseFactory__s_getInstance_0 -> i64
fn CustomMapGeneratorBaseFactory__s_getInstance_0 ()
    returning i64
    (CustomMapGeneratorBaseFactory__clinit)
    return (CustomMapGeneratorBaseFactory__sget_instance)
# jsig CustomMapGeneratorBaseFactory__init_0 i64 -> i64
fn CustomMapGeneratorBaseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomMapGeneratorBaseFactory__initFields this)
    return 0:i64
# jsig CustomMapGeneratorBaseFactory__new_0 -> i64
fn CustomMapGeneratorBaseFactory__new_0 ()
    returning i64
    (CustomMapGeneratorBaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomMapGeneratorBaseFactory) (deref jsize_CustomMapGeneratorBaseFactory))
    (CustomMapGeneratorBaseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomMapGeneratorBaseFactory__m_create_1__pO__xRaceTrackGeographicMap i64 i64 -> i64
fn CustomMapGeneratorBaseFactory__m_create_1__pO__xRaceTrackGeographicMap (this p_raceTrackGeographicMap)
    returning i64
    let this = (jI this)
    let p_raceTrackGeographicMap = (jI p_raceTrackGeographicMap)
    local l_raceTrackGeographicMap : i64 = p_raceTrackGeographicMap
    return (CustomMapGeneratorBase__new_0)


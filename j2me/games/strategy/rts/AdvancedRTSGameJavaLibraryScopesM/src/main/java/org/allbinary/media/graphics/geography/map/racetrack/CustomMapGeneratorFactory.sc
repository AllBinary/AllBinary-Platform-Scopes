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
# jclass CustomMapGeneratorFactory extends CustomMapGeneratorBaseFactory
global CustomMapGeneratorFactory__sinit = 0:i64
# jsig CustomMapGeneratorFactory__clinit -> i64
fn CustomMapGeneratorFactory__clinit ()
    returning i64
    if ((deref CustomMapGeneratorFactory__sinit) != 0:i64)
        return 0:i64
    CustomMapGeneratorFactory__sinit = 1:i64
    (CustomMapGeneratorBaseFactory__clinit)
    return 0:i64
# jsig CustomMapGeneratorFactory__initFields i64 -> i64
fn CustomMapGeneratorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomMapGeneratorFactory__init_0 i64 -> i64
fn CustomMapGeneratorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomMapGeneratorBaseFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomMapGeneratorFactory__initFields this)
# jsig CustomMapGeneratorFactory__new_0 -> i64
fn CustomMapGeneratorFactory__new_0 ()
    returning i64
    (CustomMapGeneratorFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomMapGeneratorFactory) (deref jsize_CustomMapGeneratorFactory))
    (CustomMapGeneratorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomMapGeneratorFactory__m_create_1__pO__xRaceTrackGeographicMap i64 i64 -> i64
fn CustomMapGeneratorFactory__m_create_1__pO__xRaceTrackGeographicMap (this p_raceTrackGeographicMap)
    returning i64
    let this = (jI this)
    let p_raceTrackGeographicMap = (jI p_raceTrackGeographicMap)
    local l_raceTrackGeographicMap : i64 = p_raceTrackGeographicMap
    return (CustomMapGenerator__new_1 (deref l_raceTrackGeographicMap))


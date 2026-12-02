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
# jclass CustomMapGeneratorBase extends Object
global CustomMapGeneratorBase__sinit = 0:i64
# jsig CustomMapGeneratorBase__clinit -> i64
fn CustomMapGeneratorBase__clinit ()
    returning i64
    if ((deref CustomMapGeneratorBase__sinit) != 0:i64)
        return 0:i64
    CustomMapGeneratorBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomMapGeneratorBase__initFields i64 -> i64
fn CustomMapGeneratorBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomMapGeneratorBase__init_0 i64 -> i64
fn CustomMapGeneratorBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomMapGeneratorBase__initFields this)
# jsig CustomMapGeneratorBase__new_0 -> i64
fn CustomMapGeneratorBase__new_0 ()
    returning i64
    (CustomMapGeneratorBase__clinit)
    local this : i64 = (jnew (deref jcid_CustomMapGeneratorBase) (deref jsize_CustomMapGeneratorBase))
    (CustomMapGeneratorBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomMapGeneratorBase__m_copyMapIntoCustomMap_0 i64 -> i64
fn CustomMapGeneratorBase__m_copyMapIntoCustomMap_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomMapGeneratorBase__m_getCustomMapArray_0 i64 -> i64
fn CustomMapGeneratorBase__m_getCustomMapArray_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0))
# jsig CustomMapGeneratorBase__m_getCustomType_3__pIII i64 i64 i64 i64 -> i64
fn CustomMapGeneratorBase__m_getCustomType_3__pIII (this p_column p_row p_currentType)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_currentType = (jI p_currentType)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_currentType : i64 = p_currentType
    return -1:i64


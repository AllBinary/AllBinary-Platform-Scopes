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
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfigurationTableMapping extends Object implements TableMappingInterface
# jfield ContextConfigurationTableMapping contextConfigurationInterface
global ContextConfigurationTableMapping__sinit = 0:i64
# jsig ContextConfigurationTableMapping__clinit -> i64
fn ContextConfigurationTableMapping__clinit ()
    returning i64
    if ((deref ContextConfigurationTableMapping__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationTableMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextConfigurationTableMapping__initFields i64 -> i64
fn ContextConfigurationTableMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextConfigurationTableMapping__init_1 i64 i64 -> i64
fn ContextConfigurationTableMapping__init_1 (this p_contextConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    local l_contextConfigurationInterface : i64 = p_contextConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationTableMapping__initFields this)
    (ContextConfigurationTableMapping__uset_contextConfigurationInterface this (deref l_contextConfigurationInterface))
    return 0:i64
# jsig ContextConfigurationTableMapping__new_1 i64 -> i64
fn ContextConfigurationTableMapping__new_1 (p_contextConfigurationInterface)
    returning i64
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    (ContextConfigurationTableMapping__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationTableMapping) (deref jsize_ContextConfigurationTableMapping))
    (ContextConfigurationTableMapping__init_1 (deref this) p_contextConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationTableMapping__m_toHashMap_0 i64 -> i64
fn ContextConfigurationTableMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig ContextConfigurationTableMapping__m_getKey_0 i64 -> i64
fn ContextConfigurationTableMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NAME (ContextConfigurationData__s_getInstance_0))
# jsig ContextConfigurationTableMapping__m_toVector_0 i64 -> i64
fn ContextConfigurationTableMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)


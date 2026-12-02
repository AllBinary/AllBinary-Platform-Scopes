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
# jpackage org.allbinary.business.category.properties.root.store
# jclass RootStoreCategoryPropertiesFactory extends Object implements CategoryPropertiesFactoryInterface
# jfield RootStoreCategoryPropertiesFactory logUtil categoryPropertiesInterface
global RootStoreCategoryPropertiesFactory__sinit = 0:i64
# jsig RootStoreCategoryPropertiesFactory__clinit -> i64
fn RootStoreCategoryPropertiesFactory__clinit ()
    returning i64
    if ((deref RootStoreCategoryPropertiesFactory__sinit) != 0:i64)
        return 0:i64
    RootStoreCategoryPropertiesFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__initFields i64 -> i64
fn RootStoreCategoryPropertiesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RootStoreCategoryPropertiesFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__init_1 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryPropertiesFactory__initFields this)
    (RootStoreCategoryPropertiesFactory__uset_categoryPropertiesInterface this (RootStoreCategoryProperties__new_1 (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__new_1 i64 -> i64
fn RootStoreCategoryPropertiesFactory__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (RootStoreCategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryPropertiesFactory) (deref jsize_RootStoreCategoryPropertiesFactory))
    (RootStoreCategoryPropertiesFactory__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryPropertiesFactory__init_2 i64 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__init_2 (this p_transformInfoInterface p_abPath)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_abPath = (jI p_abPath)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_abPath : i64 = p_abPath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryPropertiesFactory__initFields this)
    (RootStoreCategoryPropertiesFactory__uset_categoryPropertiesInterface this (RootStoreCategoryProperties__new_2 (deref l_transformInfoInterface) (deref l_abPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__new_2 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__new_2 (p_transformInfoInterface p_abPath)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_abPath = (jI p_abPath)
    (RootStoreCategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryPropertiesFactory) (deref jsize_RootStoreCategoryPropertiesFactory))
    (RootStoreCategoryPropertiesFactory__init_2 (deref this) p_transformInfoInterface p_abPath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryPropertiesFactory__init_b_2 i64 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__init_b_2 (this p_transformInfoInterface p_node)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryPropertiesFactory__initFields this)
    (RootStoreCategoryPropertiesFactory__uset_categoryPropertiesInterface this (RootStoreCategoryProperties__new_2 (deref l_transformInfoInterface) (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__new_b_2 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__new_b_2 (p_transformInfoInterface p_node)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    (RootStoreCategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryPropertiesFactory) (deref jsize_RootStoreCategoryPropertiesFactory))
    (RootStoreCategoryPropertiesFactory__init_b_2 (deref this) p_transformInfoInterface p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryPropertiesFactory__init_c_2 i64 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__init_c_2 (this p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryPropertiesFactory__initFields this)
    (RootStoreCategoryPropertiesFactory__uset_categoryPropertiesInterface this (RootStoreCategoryProperties__new_2 (deref l_transformInfoInterface) (deref l_categoryPropertiesHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryPropertiesFactory__new_c_2 i64 i64 -> i64
fn RootStoreCategoryPropertiesFactory__new_c_2 (p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (RootStoreCategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryPropertiesFactory) (deref jsize_RootStoreCategoryPropertiesFactory))
    (RootStoreCategoryPropertiesFactory__init_c_2 (deref this) p_transformInfoInterface p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryPropertiesFactory__m_getInstance_0 i64 -> i64
fn RootStoreCategoryPropertiesFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (RootStoreCategoryPropertiesFactory__uget_categoryPropertiesInterface this)


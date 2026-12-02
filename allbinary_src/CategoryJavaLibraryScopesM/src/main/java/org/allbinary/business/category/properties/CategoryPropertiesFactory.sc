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
# jpackage org.allbinary.business.category.properties
# jclass CategoryPropertiesFactory extends Object implements CategoryPropertiesFactoryInterface
# jfield CategoryPropertiesFactory logUtil categoryPropertiesInterface
global CategoryPropertiesFactory__sinit = 0:i64
# jsig CategoryPropertiesFactory__clinit -> i64
fn CategoryPropertiesFactory__clinit ()
    returning i64
    if ((deref CategoryPropertiesFactory__sinit) != 0:i64)
        return 0:i64
    CategoryPropertiesFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryPropertiesFactory__initFields i64 -> i64
fn CategoryPropertiesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryPropertiesFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesFactory__init_1 i64 i64 -> i64
fn CategoryPropertiesFactory__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPropertiesFactory__initFields this)
    (CategoryPropertiesFactory__uset_categoryPropertiesInterface this (CategoryProperties__new_1 (deref l_name)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesFactory__new_1 i64 -> i64
fn CategoryPropertiesFactory__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (CategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPropertiesFactory) (deref jsize_CategoryPropertiesFactory))
    (CategoryPropertiesFactory__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPropertiesFactory__init_b_1 i64 i64 -> i64
fn CategoryPropertiesFactory__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPropertiesFactory__initFields this)
    (CategoryPropertiesFactory__uset_categoryPropertiesInterface this (CategoryProperties__new_1 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesFactory__new_b_1 i64 -> i64
fn CategoryPropertiesFactory__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPropertiesFactory) (deref jsize_CategoryPropertiesFactory))
    (CategoryPropertiesFactory__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPropertiesFactory__init_c_1 i64 i64 -> i64
fn CategoryPropertiesFactory__init_c_1 (this p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPropertiesFactory__initFields this)
    (CategoryPropertiesFactory__uset_categoryPropertiesInterface this (CategoryProperties__new_1 (deref l_categoryPropertiesHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesFactory__new_c_1 i64 -> i64
fn CategoryPropertiesFactory__new_c_1 (p_categoryPropertiesHashMap)
    returning i64
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (CategoryPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPropertiesFactory) (deref jsize_CategoryPropertiesFactory))
    (CategoryPropertiesFactory__init_c_1 (deref this) p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPropertiesFactory__m_getInstance_0 i64 -> i64
fn CategoryPropertiesFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (CategoryPropertiesFactory__uget_categoryPropertiesInterface this)


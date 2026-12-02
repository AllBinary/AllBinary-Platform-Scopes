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
# jpackage workflows.template.data
# jclass BasicStoreWorkFlow extends BasicWorkFlow implements StoreWorkFlowInterface
global BasicStoreWorkFlow__sinit = 0:i64
# jsig BasicStoreWorkFlow__clinit -> i64
fn BasicStoreWorkFlow__clinit ()
    returning i64
    if ((deref BasicStoreWorkFlow__sinit) != 0:i64)
        return 0:i64
    BasicStoreWorkFlow__sinit = 1:i64
    (BasicWorkFlow__clinit)
    return 0:i64
# jsig BasicStoreWorkFlow__initFields i64 -> i64
fn BasicStoreWorkFlow__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicStoreWorkFlow__init_2 i64 i64 i64 -> i64
fn BasicStoreWorkFlow__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (BasicWorkFlow__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreWorkFlow__initFields this)
    return 0:i64
# jsig BasicStoreWorkFlow__new_2 i64 i64 -> i64
fn BasicStoreWorkFlow__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicStoreWorkFlow__clinit)
    local this : i64 = (jnew (deref jcid_BasicStoreWorkFlow) (deref jsize_BasicStoreWorkFlow))
    (BasicStoreWorkFlow__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicStoreWorkFlow__m_getStoreName_0 i64 -> i64
fn BasicStoreWorkFlow__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (StoreFrontData__s_getInstance_0)))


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
# jpackage org.allbinary.business.context.modules.storefront.statistics.inventory
# jclass StoreFrontInventoryStatisticsView extends Object implements DomNodeInterface
# jfield StoreFrontInventoryStatisticsView storeFrontInventoryStatisticsInterface
global StoreFrontInventoryStatisticsView__sinit = 0:i64
# jsig StoreFrontInventoryStatisticsView__clinit -> i64
fn StoreFrontInventoryStatisticsView__clinit ()
    returning i64
    if ((deref StoreFrontInventoryStatisticsView__sinit) != 0:i64)
        return 0:i64
    StoreFrontInventoryStatisticsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontInventoryStatisticsView__initFields i64 -> i64
fn StoreFrontInventoryStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontInventoryStatisticsView__init_1 i64 i64 -> i64
fn StoreFrontInventoryStatisticsView__init_1 (this p_storeFrontInventoryStatisticsInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInventoryStatisticsInterface = (jI p_storeFrontInventoryStatisticsInterface)
    local l_storeFrontInventoryStatisticsInterface : i64 = p_storeFrontInventoryStatisticsInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontInventoryStatisticsView__initFields this)
    (StoreFrontInventoryStatisticsView__uset_storeFrontInventoryStatisticsInterface this (deref l_storeFrontInventoryStatisticsInterface))
    return 0:i64
# jsig StoreFrontInventoryStatisticsView__new_1 i64 -> i64
fn StoreFrontInventoryStatisticsView__new_1 (p_storeFrontInventoryStatisticsInterface)
    returning i64
    let p_storeFrontInventoryStatisticsInterface = (jI p_storeFrontInventoryStatisticsInterface)
    (StoreFrontInventoryStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontInventoryStatisticsView) (deref jsize_StoreFrontInventoryStatisticsView))
    (StoreFrontInventoryStatisticsView__init_1 (deref this) p_storeFrontInventoryStatisticsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontInventoryStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreFrontInventoryStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (StoreFrontInventoryStatisticsView__uget_storeFrontInventoryStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (StoreFrontInventoryStatisticsData__s_getInstance_0)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


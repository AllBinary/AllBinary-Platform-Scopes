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
# jpackage org.allbinary.business.context.modules.storefront.statistics.advertisements
# jclass StoreFrontAdvertisementsStatisticsView extends Object implements DomNodeInterface
# jfield StoreFrontAdvertisementsStatisticsView storeFrontAdvertisementsStatisticsInterface
global StoreFrontAdvertisementsStatisticsView__sinit = 0:i64
# jsig StoreFrontAdvertisementsStatisticsView__clinit -> i64
fn StoreFrontAdvertisementsStatisticsView__clinit ()
    returning i64
    if ((deref StoreFrontAdvertisementsStatisticsView__sinit) != 0:i64)
        return 0:i64
    StoreFrontAdvertisementsStatisticsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsView__initFields i64 -> i64
fn StoreFrontAdvertisementsStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsView__init_1 i64 i64 -> i64
fn StoreFrontAdvertisementsStatisticsView__init_1 (this p_storeFrontAdvertisementsStatisticsInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontAdvertisementsStatisticsInterface = (jI p_storeFrontAdvertisementsStatisticsInterface)
    local l_storeFrontAdvertisementsStatisticsInterface : i64 = p_storeFrontAdvertisementsStatisticsInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontAdvertisementsStatisticsView__initFields this)
    (StoreFrontAdvertisementsStatisticsView__uset_storeFrontAdvertisementsStatisticsInterface this (deref l_storeFrontAdvertisementsStatisticsInterface))
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsView__new_1 i64 -> i64
fn StoreFrontAdvertisementsStatisticsView__new_1 (p_storeFrontAdvertisementsStatisticsInterface)
    returning i64
    let p_storeFrontAdvertisementsStatisticsInterface = (jI p_storeFrontAdvertisementsStatisticsInterface)
    (StoreFrontAdvertisementsStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontAdvertisementsStatisticsView) (deref jsize_StoreFrontAdvertisementsStatisticsView))
    (StoreFrontAdvertisementsStatisticsView__init_1 (deref this) p_storeFrontAdvertisementsStatisticsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontAdvertisementsStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreFrontAdvertisementsStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (StoreFrontAdvertisementsStatisticsView__uget_storeFrontAdvertisementsStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (StoreFrontAdvertisementsStatisticsData__s_getInstance_0)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


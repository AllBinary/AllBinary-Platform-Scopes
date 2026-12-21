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
# jpackage org.allbinary.business.context.modules.storefront.statistics.users
# jclass StoreFrontUsersStatisticsView extends Object implements DomNodeInterface
# jfield StoreFrontUsersStatisticsView storeFrontUsersStatisticsInterface
global StoreFrontUsersStatisticsView__sinit = 0:i64
# jsig StoreFrontUsersStatisticsView__clinit -> i64
fn StoreFrontUsersStatisticsView__clinit ()
    returning i64
    if ((deref StoreFrontUsersStatisticsView__sinit) != 0:i64)
        return 0:i64
    StoreFrontUsersStatisticsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontUsersStatisticsView__initFields i64 -> i64
fn StoreFrontUsersStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontUsersStatisticsView__init_1 i64 i64 -> i64
fn StoreFrontUsersStatisticsView__init_1 (this p_storeFrontUsersStatisticsInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontUsersStatisticsInterface = (jI p_storeFrontUsersStatisticsInterface)
    local l_storeFrontUsersStatisticsInterface : i64 = p_storeFrontUsersStatisticsInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontUsersStatisticsView__initFields this)
    (StoreFrontUsersStatisticsView__uset_storeFrontUsersStatisticsInterface this (deref l_storeFrontUsersStatisticsInterface))
    return 0:i64
# jsig StoreFrontUsersStatisticsView__new_1 i64 -> i64
fn StoreFrontUsersStatisticsView__new_1 (p_storeFrontUsersStatisticsInterface)
    returning i64
    let p_storeFrontUsersStatisticsInterface = (jI p_storeFrontUsersStatisticsInterface)
    (StoreFrontUsersStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontUsersStatisticsView) (deref jsize_StoreFrontUsersStatisticsView))
    (StoreFrontUsersStatisticsView__init_1 (deref this) p_storeFrontUsersStatisticsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontUsersStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreFrontUsersStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (StoreFrontUsersStatisticsView__uget_storeFrontUsersStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (StoreFrontUsersStatisticsData__s_getInstance_0)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


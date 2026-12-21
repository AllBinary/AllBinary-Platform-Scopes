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
# jpackage org.allbinary.business.context.modules.storefront
# jclass StoreFrontView extends Object implements DomNodeInterface
# jfield StoreFrontView logUtil storeFrontInterface
global StoreFrontView__sinit = 0:i64
# jsig StoreFrontView__clinit -> i64
fn StoreFrontView__clinit ()
    returning i64
    if ((deref StoreFrontView__sinit) != 0:i64)
        return 0:i64
    StoreFrontView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontView__initFields i64 -> i64
fn StoreFrontView__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontView__init_1 i64 i64 -> i64
fn StoreFrontView__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (StoreFrontView__uget_logUtil this) (jr_concat (jr_str "Constructing: StoreFrontView for: ") (jm_getName_0 (deref l_storeFrontInterface))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreFrontView__uset_storeFrontInterface this (deref l_storeFrontInterface))
    return 0:i64
# jsig StoreFrontView__new_1 i64 -> i64
fn StoreFrontView__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (StoreFrontView__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontView) (deref jsize_StoreFrontView))
    (StoreFrontView__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreFrontView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (StoreFrontView__uget_storeFrontInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_CURRENTHOMEHOSTNAME (deref l_storeFrontData)) (jm_getCurrentHomeHostName_0 (StoreFrontView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_CURRENTHOMEHOSTNAMEPATH (deref l_storeFrontData)) (jm_getCurrentHomeHostNamePath_0 (StoreFrontView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_CURRENTHOSTNAME (deref l_storeFrontData)) (jm_getCurrentHostName_0 (StoreFrontView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_CURRENTHOSTNAMEPATH (deref l_storeFrontData)) (jm_getCurrentHostNamePath_0 (StoreFrontView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (BasketData__sget_NAME) (jm_getBasketName_0 (StoreFrontView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (deref l_storeFrontData)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


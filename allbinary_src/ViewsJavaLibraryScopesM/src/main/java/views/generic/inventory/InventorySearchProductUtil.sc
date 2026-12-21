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
# jpackage views.generic.inventory
# jclass InventorySearchProductUtil extends Object
# jfield InventorySearchProductUtil logUtil commonStrings ITEM_NOT_FOUND
global InventorySearchProductUtil__sinit = 0:i64
global InventorySearchProductUtil__sv_instance = 0:i64
# jsig InventorySearchProductUtil__sget_instance -> i64
fn InventorySearchProductUtil__sget_instance ()
    returning i64
    (InventorySearchProductUtil__clinit)
    return (deref InventorySearchProductUtil__sv_instance)
# jsig InventorySearchProductUtil__sset_instance i64 -> i64
fn InventorySearchProductUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (InventorySearchProductUtil__clinit)
    InventorySearchProductUtil__sv_instance = v
    return v
# jsig InventorySearchProductUtil__clinit -> i64
fn InventorySearchProductUtil__clinit ()
    returning i64
    if ((deref InventorySearchProductUtil__sinit) != 0:i64)
        return 0:i64
    InventorySearchProductUtil__sinit = 1:i64
    (Object__clinit)
    InventorySearchProductUtil__sv_instance = (InventorySearchProductUtil__new_0)
    return 0:i64
# jsig InventorySearchProductUtil__initFields i64 -> i64
fn InventorySearchProductUtil__initFields (this)
    returning i64
    let this = (jI this)
    (InventorySearchProductUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchProductUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchProductUtil__uset_ITEM_NOT_FOUND this (jr_str "Item Not Found."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearchProductUtil__init_0 i64 -> i64
fn InventorySearchProductUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventorySearchProductUtil__initFields this)
# jsig InventorySearchProductUtil__new_0 -> i64
fn InventorySearchProductUtil__new_0 ()
    returning i64
    (InventorySearchProductUtil__clinit)
    local this : i64 = (jnew (deref jcid_InventorySearchProductUtil) (deref jsize_InventorySearchProductUtil))
    (InventorySearchProductUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventorySearchProductUtil__s_getInstance_0 -> i64
fn InventorySearchProductUtil__s_getInstance_0 ()
    returning i64
    (InventorySearchProductUtil__clinit)
    return (InventorySearchProductUtil__sget_instance)
# jsig InventorySearchProductUtil__m_getProduct_3__pOOS__xAbeClientInformationInterface_SearchRequest_String i64 i64 i64 i64 -> i64
fn InventorySearchProductUtil__m_getProduct_3__pOOS__xAbeClientInformationInterface_SearchRequest_String (this p_abeClientInformation p_searchRequest p_product)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_searchRequest = (jI p_searchRequest)
    let p_product = (jI p_product)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_searchRequest : i64 = p_searchRequest
    local l_product : i64 = p_product
    loop ()
        local l_inventoryEntityInterface : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_itemInterface : i64 = (jm_getItem_1__hS (deref l_inventoryEntityInterface) (deref l_product))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_itemInterface) != 0:i64)))
            local l_viewDocumentInterface : i64 = (TransformStoreDocumentFactory__s_getInstance_1__hO__xSearchRequest (deref l_searchRequest))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (jm_getBaseNode_0 (deref l_viewDocumentInterface)) (jm_toXmlNode_1__hU (BasicItemView__new_2 (deref l_itemInterface) (BasicArrayListD__new_0)) (jm_getDoc_0 (deref l_viewDocumentInterface))))
            if ((deref jexc) != 0:i64)
                break;
            local l_success : i64 = (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 (deref l_viewDocumentInterface)))
            if ((deref jexc) != 0:i64)
                break;
            local l_outputStr : i64 = (jm_translate_1__hS (StoreTransformer__new_2 (deref l_abeClientInformation) (TransformInfoHttpSearch__new_1 (deref l_searchRequest))) (deref l_success))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_outputStr)
        else
            return (InventorySearchProductUtil__uget_ITEM_NOT_FOUND this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventorySearchProductUtil__uget_logUtil this) (jgetf_FAILURE (InventorySearchProductUtil__uget_commonStrings this)) this (jr_str "getProduct") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (Exception__new_1 (jr_str "Failed to getProduct")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass InventorySearch extends Object implements InventoryViewSearchInterface
# jfield InventorySearch logUtil commonStrings basicItemData searchRequest
global InventorySearch__sinit = 0:i64
# jsig InventorySearch__clinit -> i64
fn InventorySearch__clinit ()
    returning i64
    if ((deref InventorySearch__sinit) != 0:i64)
        return 0:i64
    InventorySearch__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InventorySearch__initFields i64 -> i64
fn InventorySearch__initFields (this)
    returning i64
    let this = (jI this)
    (InventorySearch__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearch__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearch__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearch__init_1 i64 i64 -> i64
fn InventorySearch__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearch__initFields this)
    (InventorySearch__uset_searchRequest this (deref l_searchRequest))
    return 0:i64
# jsig InventorySearch__new_1 i64 -> i64
fn InventorySearch__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (InventorySearch__clinit)
    local this : i64 = (jnew (deref jcid_InventorySearch) (deref jsize_InventorySearch))
    (InventorySearch__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventorySearch__m_searchSingleStaticPage_0 i64 -> i64
fn InventorySearch__m_searchSingleStaticPage_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_storeFront : i64 = (jm_getStoreFront_0 (InventorySearch__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_searchParams : i64 = (jm_getParams_0 (InventorySearch__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_columnValueHashMap : i64 = (jm_get_0 (deref l_searchParams))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (jm_getFile_2__hSS (StaticPagesEntity__new_0) (jm_getName_0 (deref l_storeFront)) (jm_all_1__hO__xString (Replace__new_2 (jr_str "-") (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_get_1__hS (deref l_columnValueHashMap) (jgetf_KEYWORDS (InventorySearch__uget_basicItemData this)))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_file)))
            return 0:i64
        else
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostName_0 (deref l_storeFront)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostNamePath_0 (deref l_storeFront)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getStaticPath_0 (deref l_storeFront)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getEndPage_0 (jm_getParams_0 (InventorySearch__uget_searchRequest this))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_DEFAULT (InputOutputTypeData__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            local l_filePath : i64 = (jm_all_1__hS (Replace__new_2 (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jr_str "%20")) (jm_toString_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_filePath)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventorySearch__uget_logUtil this) (jgetf_FAILURE (InventorySearch__uget_commonStrings this)) this (jr_str "searchSingleStaticPage") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (Exception__new_1 (jr_str "Failed retrieve Single Product Page Static")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearch__m_searchSingleDynamicPage_0 i64 -> i64
fn InventorySearch__m_searchSingleDynamicPage_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_str : i64 = (jm_search_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (jr_aget (deref l_str) (jm_intValue_0 (jm_getStartPageInt_0 (jm_getParams_0 (InventorySearch__uget_searchRequest this)))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventorySearch__uget_logUtil this) (jgetf_FAILURE (InventorySearch__uget_commonStrings this)) this (jr_str "searchSingleDynamicPage") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (Exception__new_1 (jr_str "Failed retrieve Single Product Page Dynamically")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearch__m_search_0 i64 -> i64
fn InventorySearch__m_search_0 (this)
    returning i64
    let this = (jI this)
    local l_abeClientInformation : i64 = (ServiceClientInformationInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventorySearchUtil : i64 = (InventorySearchUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getBasicItemIdColumn_1__hO (deref l_inventorySearchUtil) (InventorySearch__uget_searchRequest this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_search_3__hOOO__xAbeClientInformationInterface_SearchRequest_BasicArrayList (deref l_inventorySearchUtil) (deref l_abeClientInformation) (InventorySearch__uget_searchRequest this) (deref l_vector))
# jsig InventorySearch__m_getProduct_1__pS i64 i64 -> i64
fn InventorySearch__m_getProduct_1__pS (this p_product)
    returning i64
    let this = (jI this)
    let p_product = (jI p_product)
    local l_product : i64 = p_product
    local l_abeClientInformation : i64 = (ServiceClientInformationInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getProduct_3__hOOS (InventorySearchProductUtil__s_getInstance_0) (deref l_abeClientInformation) (InventorySearch__uget_searchRequest this) (deref l_product))


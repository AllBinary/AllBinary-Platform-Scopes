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
# jpackage views.admin.inventory.listings
# jclass ProductListing extends Object implements ProductListingInterface
# jfield ProductListing logUtil directory basicItemData storeFronts staticPages inventory searchRequest INVENTORY
global ProductListing__sinit = 0:i64
# jsig ProductListing__clinit -> i64
fn ProductListing__clinit ()
    returning i64
    if ((deref ProductListing__sinit) != 0:i64)
        return 0:i64
    ProductListing__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ProductListing__initFields i64 -> i64
fn ProductListing__initFields (this)
    returning i64
    let this = (jI this)
    (ProductListing__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__uset_INVENTORY this (jr_str ".InventoryView"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProductListing__init_1 i64 i64 -> i64
fn ProductListing__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__initFields this)
    (ProductListing__uset_searchRequest this (deref l_searchRequest))
    (ProductListing__uset_storeFronts this (StoreFrontsEntity__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__uset_staticPages this (StaticPagesEntity__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListing__uset_inventory this (InventoryEntity__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProductListing__new_1 i64 -> i64
fn ProductListing__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (ProductListing__clinit)
    local this : i64 = (jnew (deref jcid_ProductListing) (deref jsize_ProductListing))
    (ProductListing__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProductListing__m_getHashSet_1__pO__xStoreFrontInterface i64 i64 -> i64
fn ProductListing__m_getHashSet_1__pO__xStoreFrontInterface (this p_storeFront)
    returning i64
    let this = (jI this)
    let p_storeFront = (jI p_storeFront)
    local l_storeFront : i64 = p_storeFront
    local l_inventoryColumnUtil : i64 = (InventoryColumnUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keywords : i64 = (jm_getColumnWhereLike_3__hOSS (deref l_inventoryColumnUtil) (ProductListing__uget_inventory this) (jm_getCategoryPath_0 (deref l_storeFront)) (jgetf_KEYWORDS (ProductListing__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_subStoreVector : i64 = (jm_getSubStores_0 (deref l_storeFront))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_subStoreVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79492 : bool = true
    loop ()
        if (not (deref jfirst_N79492))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79492 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_subStore : i64 = (jm_get_1__hI (deref l_subStoreVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_substoreKeywords : i64 = (jm_getColumnWhereLike_3__hOSU (deref l_inventoryColumnUtil) (ProductListing__uget_inventory this) (jr_concat (jgetf_SEPARATOR (AbPathData__s_getInstance_0)) (deref l_subStore)) (jgetf_CATEGORY (ProductListing__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hO__xBasicArrayList (deref l_keywords) (deref l_substoreKeywords))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_uniqueTokens : i64 = (UniqueTokens__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keywordHashSet : i64 = (jm_getWhithoutDashesAndSkipNumberOnlyTokens_1__hO__xBasicArrayList (deref l_uniqueTokens) (deref l_keywords))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_keywordHashSet)
# jsig ProductListing__m_savePage_2__pSS i64 i64 i64 -> i64
fn ProductListing__m_savePage_2__pSS (this p_file p_data)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_data = (jI p_data)
    local l_file : i64 = p_file
    local l_data : i64 = p_data
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STATICPAGEGENERATIONLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (ProductListing__uget_logUtil this) (jr_concat (jr_str "Creating File: ") (deref l_file)) this (jr_str "generateAll()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_newFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_newFile)))
        (jm_delete_0 (deref l_newFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_createNewFile_0 (deref l_newFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_newFile)))
        local l_idOutData : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_newFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_writeBytes_1__hS (deref l_idOutData) (deref l_data))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_flush_0 (deref l_idOutData))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_idOutData))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STATICPAGEGENERATIONLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ProductListing__uget_logUtil this) (jr_concat (jr_str "Wrote Total Bytes: ") (jr_strOfLong (jm_length_0 (deref l_newFile)))) this (jr_str "generateAll()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jthrow (Exception__new_1 (jr_concat (jr_str "Could Not Create: ") (deref l_file))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ProductListing__m_create_4__pSOOO__xString_HashMap_BasicArrayList_AbPath i64 i64 i64 i64 i64 -> i64
fn ProductListing__m_create_4__pSOOO__xString_HashMap_BasicArrayList_AbPath (this p_keywordData p_keywordFilenameHashMap p_vector p_staticPath)
    returning i64
    let this = (jI this)
    let p_keywordData = (jI p_keywordData)
    let p_keywordFilenameHashMap = (jI p_keywordFilenameHashMap)
    let p_vector = (jI p_vector)
    let p_staticPath = (jI p_staticPath)
    local l_keywordData : i64 = p_keywordData
    local l_keywordFilenameHashMap : i64 = p_keywordFilenameHashMap
    local l_vector : i64 = p_vector
    local l_staticPath : i64 = p_staticPath
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (SpecialCharacterUtil__s_getHashMap_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pageName : i64 = (jm_all_1__hS (Replace__new_1 (deref l_hashMap)) (deref l_keywordData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_searchParams : i64 = (jm_getParams_0 (ProductListing__uget_searchRequest this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSS (deref l_searchParams) (jgetf_KEYWORDS (ProductListing__uget_basicItemData this)) (deref l_keywordData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStartPage_1__hS (deref l_searchParams) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setParams_1__hO__xSearchParams (ProductListing__uget_searchRequest this) (deref l_searchParams))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFileBaseName_1__hS (ProductListing__uget_searchRequest this) (deref l_pageName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abeClientInformation : i64 = (ServiceClientInformationInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventorySearchUtil : i64 = (InventorySearchUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_productListingPages : i64 = (jm_search_3__hOOO__xAbeClientInformationInterface_SearchRequest_BasicArrayList (deref l_inventorySearchUtil) (deref l_abeClientInformation) (ProductListing__uget_searchRequest this) (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N81220 : bool = true
    loop ()
        if (not (deref jfirst_N81220))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81220 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_productListingPages))))))
            break;
        if (jt (jb ((jr_aget (deref l_productListingPages) (deref l_index)) == 0:i64)))
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STATICPAGEGENERATIONLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ProductListing__uget_logUtil this) (jr_concat (jr_str "Saving Listing: ") (jr_strOfLong (deref l_index))) this (jr_str "generateAll()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_indexStr : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) > 0:i64)))
            l_indexStr = (jm_toString_0 (Integer__new_1 (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_put_2__hSS (deref l_keywordFilenameHashMap) (deref l_keywordData) (jr_concat (deref l_pageName) (deref l_indexStr)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_staticPath)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_pageName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_indexStr))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_DEFAULT (InputOutputTypeData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_create_1__hO__xAbPath (ProductListing__uget_directory this) (deref l_staticPath))))
            (jthrow (Exception__new_1 (jr_concat (jr_str "Could Not Create Directory: ") (jr_strOf (deref l_staticPath)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_savePage_2__hSS this (deref l_file) (jr_aget (deref l_productListingPages) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProductListing__m_addStaticPageInfoToDatabase_2__pOO__xStoreFrontInterface_HashMap i64 i64 i64 -> i64
fn ProductListing__m_addStaticPageInfoToDatabase_2__pOO__xStoreFrontInterface_HashMap (this p_storeFront p_keywordFilenameHashMap)
    returning i64
    let this = (jI this)
    let p_storeFront = (jI p_storeFront)
    let p_keywordFilenameHashMap = (jI p_keywordFilenameHashMap)
    local l_storeFront : i64 = p_storeFront
    local l_keywordFilenameHashMap : i64 = p_keywordFilenameHashMap
    local l_keywordHashSet : i64 = (jm_keySet_0 (deref l_keywordFilenameHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keywordArray : i64 = (jm_toArray_0 (deref l_keywordHashSet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keywordArray))
    local l_index : i64 = 0:i64
    local jfirst_N82303 : bool = true
    loop ()
        if (not (deref jfirst_N82303))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82303 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_insertVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keywordData : i64 = (jr_aget (deref l_keywordArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileName : i64 = (jm_get_1__hS (deref l_keywordFilenameHashMap) (deref l_keywordData))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_insertVector) (jm_getName_0 (deref l_storeFront)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_insertVector) (deref l_keywordData))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_insertVector) (deref l_fileName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (ProductListing__uget_staticPages this) (deref l_insertVector))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProductListing__m_generateAll_0 i64 -> i64
fn ProductListing__m_generateAll_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_storeFront : i64 = (jm_getStoreFront_0 (ProductListing__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_storeFront)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getStaticPath_0 (deref l_storeFront)))
        if ((deref jexc) != 0:i64)
            break;
        local l_staticPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STATICPAGEGENERATIONLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ProductListing__uget_logUtil this) (jr_concat (jr_str "Store Static Pages Path: ") (jr_strOf (deref l_staticPath))) this (jr_str "generateAll()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_keywordHashSet : i64 = (jm_getHashSet_1__hO__xStoreFrontInterface this (deref l_storeFront))
        if ((deref jexc) != 0:i64)
            break;
        local l_keywordArray : i64 = (jm_toArray_0 (deref l_keywordHashSet))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keywordArray))
        local l_keywordFilenameHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_size) == 0:i64)))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Products For "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_storeFront)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Store Not Found"))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_toString_0 (deref l_stringBuffer))
        local l_inventorySearchUtil : i64 = (InventorySearchUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (jm_getBasicItemIdColumn_1__hO (deref l_inventorySearchUtil) (ProductListing__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N83728 : bool = true
        loop ()
            if (not (deref jfirst_N83728))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N83728 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_keywordData : i64 = (jr_aget (deref l_keywordArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_length_0 (deref l_keywordData)) > 1:i64)))
                (jm_create_4__hSOOO__xString_HashMap_BasicArrayList_AbPath this (deref l_keywordData) (deref l_keywordFilenameHashMap) (deref l_vector) (deref l_staticPath))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_addStaticPageInfoToDatabase_2__hOO__xStoreFrontInterface_HashMap this (deref l_storeFront) (deref l_keywordFilenameHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Static Files Generated Successfully For "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_storeFront)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " it used packages "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getPackageLocation_0 (deref l_storeFront)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (ProductListing__uget_INVENTORY this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProductListing__m_generateAll_1__pS i64 i64 -> i64
fn ProductListing__m_generateAll_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_storeName) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (deref l_storeName) (GLOBALS2__sget_GENERATEALLSTORES)) != 0:i64)))
                (jm_setStoreFront_1__hU (ProductListing__uget_searchRequest this) (jm_getStoreFrontInterface_1__hS (ProductListing__uget_storeFronts this) (deref l_storeName)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_generateAll_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                local l_storeFrontVector : i64 = (jm_getStoreFrontNames_0 (ProductListing__uget_storeFronts this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_size : i64 = (jm_size_0 (deref l_storeFrontVector))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 0:i64
                local jfirst_N84527 : bool = true
                loop ()
                    if (not (deref jfirst_N84527))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N84527 = false
                    if (not (jt (jb ((deref l_index) < (deref l_size)))))
                        break;
                    l_storeName = (jm_get_1__hI (deref l_storeFrontVector) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setStoreFront_1__hU (ProductListing__uget_searchRequest this) (jm_getStoreFrontInterface_1__hS (ProductListing__uget_storeFronts this) (deref l_storeName)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_generateAll_0 this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            return (jr_str "Generation Failed No Store Specified<br/>")
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "All Static Pages Generated<br/>"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass InventorySearchUtil extends Object
# jfield InventorySearchUtil logUtil commonStrings commonPhoneStrings basicItemData
global InventorySearchUtil__sinit = 0:i64
global InventorySearchUtil__sv_instance = 0:i64
# jsig InventorySearchUtil__sget_instance -> i64
fn InventorySearchUtil__sget_instance ()
    returning i64
    (InventorySearchUtil__clinit)
    return (deref InventorySearchUtil__sv_instance)
# jsig InventorySearchUtil__sset_instance i64 -> i64
fn InventorySearchUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (InventorySearchUtil__clinit)
    InventorySearchUtil__sv_instance = v
    return v
# jsig InventorySearchUtil__clinit -> i64
fn InventorySearchUtil__clinit ()
    returning i64
    if ((deref InventorySearchUtil__sinit) != 0:i64)
        return 0:i64
    InventorySearchUtil__sinit = 1:i64
    (Object__clinit)
    InventorySearchUtil__sv_instance = (InventorySearchUtil__new_0)
    return 0:i64
# jsig InventorySearchUtil__initFields i64 -> i64
fn InventorySearchUtil__initFields (this)
    returning i64
    let this = (jI this)
    (InventorySearchUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchUtil__uset_commonPhoneStrings this (CommonPhoneStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchUtil__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearchUtil__init_0 i64 -> i64
fn InventorySearchUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventorySearchUtil__initFields this)
# jsig InventorySearchUtil__new_0 -> i64
fn InventorySearchUtil__new_0 ()
    returning i64
    (InventorySearchUtil__clinit)
    local this : i64 = (jnew (deref jcid_InventorySearchUtil) (deref jsize_InventorySearchUtil))
    (InventorySearchUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventorySearchUtil__s_getInstance_0 -> i64
fn InventorySearchUtil__s_getInstance_0 ()
    returning i64
    (InventorySearchUtil__clinit)
    return (InventorySearchUtil__sget_instance)
# jsig InventorySearchUtil__m_getBasicItemIdColumn_1__pO__xSearchRequest i64 i64 -> i64
fn InventorySearchUtil__m_getBasicItemIdColumn_1__pO__xSearchRequest (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    local l_inventoryEntityInterface : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontInterface : i64 = (jm_getStoreFront_0 (deref l_searchRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventorySearchUtil : i64 = (InventoryColumnUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = (jm_getColumnWhereLike_3__hOSS__xInventoryEntity_String_String (deref l_inventorySearchUtil) (deref l_inventoryEntityInterface) (jm_getCategoryPath_0 (deref l_storeFrontInterface)) (jgetf_ID (InventorySearchUtil__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventorySearchUtil__uget_logUtil this) (jr_concat (jr_str "Number Of Items Found: ") (jr_strOfLong (jm_size_0 (deref l_column)))) this (jr_str "search"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_subStoreVector : i64 = (jm_getSubStores_0 (deref l_storeFrontInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_subStoreVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79178 : bool = true
    loop ()
        if (not (deref jfirst_N79178))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79178 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_subStore : i64 = (jm_get_1__hI (deref l_subStoreVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_substoreIdColumn : i64 = (jm_getColumnWhereLike_3__hOSS__xInventoryEntity_String_String (deref l_inventorySearchUtil) (deref l_inventoryEntityInterface) (deref l_subStore) (jgetf_ID (InventorySearchUtil__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hO__xBasicArrayList (deref l_column) (deref l_substoreIdColumn))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventorySearchUtil__uget_logUtil this) (jr_concat (jr_str "Number Of Items Found Including SubStores: ") (jr_strOfLong (jm_size_0 (deref l_column)))) this (jr_str "search"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_column)
# jsig InventorySearchUtil__m_getNoResults_2__pOO__xTransformDocumentInterface_Node i64 i64 i64 -> i64
fn InventorySearchUtil__m_getNoResults_2__pOO__xTransformDocumentInterface_Node (this p_viewDocumentInterface p_inventoryNode)
    returning i64
    let this = (jI this)
    let p_viewDocumentInterface = (jI p_viewDocumentInterface)
    let p_inventoryNode = (jI p_inventoryNode)
    local l_viewDocumentInterface : i64 = p_viewDocumentInterface
    local l_inventoryNode : i64 = p_inventoryNode
    (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_TOTAL_NUMBER_PAGES) (jgetf_ZERO (InventorySearchUtil__uget_commonPhoneStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_TOTAL_NUMBER_ITEMS) (jgetf_ZERO (InventorySearchUtil__uget_commonPhoneStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_success : i64 = (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 (deref l_viewDocumentInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventorySearchUtil__uget_logUtil this) (jr_concat (jr_str "No Results Xml: ") (deref l_success)) this (jr_str "search"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_success)
# jsig InventorySearchUtil__m_search_3__pOOO__xAbeClientInformationInterface_SearchRequest_BasicArrayList i64 i64 i64 i64 -> i64
fn InventorySearchUtil__m_search_3__pOOO__xAbeClientInformationInterface_SearchRequest_BasicArrayList (this p_abeClientInformation p_searchRequest p_column)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_searchRequest = (jI p_searchRequest)
    let p_column = (jI p_column)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_searchRequest : i64 = p_searchRequest
    local l_column : i64 = p_column
    loop ()
        local l_inventoryEntityInterface : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_searchParams : i64 = (jm_getParams_0 (deref l_searchRequest))
        if ((deref jexc) != 0:i64)
            break;
        local l_startPage : i64 = (jm_intValue_0 (jm_getStartPageInt_0 (deref l_searchParams)))
        if ((deref jexc) != 0:i64)
            break;
        local l_endPage : i64 = (jm_intValue_0 (jm_getEndPageInt_0 (deref l_searchParams)))
        if ((deref jexc) != 0:i64)
            break;
        local l_pageLength : i64 = (jm_intValue_0 (jm_getLengthInt_0 (deref l_searchParams)))
        if ((deref jexc) != 0:i64)
            break;
        local l_savedPagesInRange : i64 = 0:i64
        local l_columnValueHashMap : i64 = (jm_get_0 (deref l_searchParams))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyword : i64 = (jm_all_1__hO__xString (Replace__new_2 (jr_str "-") (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_get_1__hS (deref l_columnValueHashMap) (jgetf_KEYWORDS (InventorySearchUtil__uget_basicItemData this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_keyword)))
            return 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_startPage) >= 0:i64)))
            if (jt (jb ((deref l_pageLength) == 0:i64)))
                l_pageLength = (SearchData__sget_DEFAULT_PAGE_LENGTH)
                _;
            local l_MAXPAGES : i64 = 100:i64
            local l_productListingPages : i64 = (jr_newArray (deref l_MAXPAGES))
            if ((deref jexc) != 0:i64)
                break;
            local l_documents : i64 = (jr_newArray (deref l_MAXPAGES))
            if ((deref jexc) != 0:i64)
                break;
            local l_inventoryNodes : i64 = (jr_newArray (deref l_MAXPAGES))
            if ((deref jexc) != 0:i64)
                break;
            l_keyword = (jm_toUpperCase_0 (deref l_keyword))
            if ((deref jexc) != 0:i64)
                break;
            local l_lastPage : i64 = -1:i64
            local l_numberOfResultsOnCurrentPage : i64 = 0:i64
            local l_numberOfResults : i64 = 0:i64
            local l_viewDocumentInterface : i64 = (TransformStoreDocumentFactory__s_getInstance_1__hO__xSearchRequest (deref l_searchRequest))
            if ((deref jexc) != 0:i64)
                break;
            local l_inventoryNode : i64 = (jm_createElement_1__hS (jm_getDoc_0 (deref l_viewDocumentInterface)) (InventoryData__sget_INVENTORY))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (jm_getBaseNode_0 (deref l_viewDocumentInterface)) (deref l_inventoryNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_PAGE) (jm_toString_0 (Integer__new_1 (deref l_startPage)))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getFileBaseName_0 (deref l_searchRequest)) != 0:i64)))
                (jm_appendChild_1__hU (deref l_inventoryNode) (jm_getFileBaseNameNode_1__hU (deref l_searchRequest) (jm_getDoc_0 (deref l_viewDocumentInterface))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_currentPage : i64 = -1:i64
            local l_size : i64 = (jm_size_0 (deref l_column))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N81509 : bool = true
            loop ()
                if (not (deref jfirst_N81509))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N81509 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_product : i64 = (jr_newString1 (jm_get_1__hI (deref l_column) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_itemInterface : i64 = (jm_getItem_1__hS (deref l_inventoryEntityInterface) (deref l_product))
                if ((deref jexc) != 0:i64)
                    break;
                local l_keywords : i64 = (jm_getKeywords_0 (deref l_itemInterface))
                if ((deref jexc) != 0:i64)
                    break;
                l_keywords = (jm_toUpperCase_0 (deref l_keywords))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_indexOf_1__hS (deref l_keywords) (deref l_keyword)) != -1:i64)))
                    if (jt (jb ((jt (jb ((ji ((deref l_currentPage) + 1:i64)) >= (deref l_startPage)))) and (jt (jb ((ji ((deref l_currentPage) + 1:i64)) <= (deref l_endPage)))))))
                        local l_itemNode : i64 = (jm_toXmlNode_1__hU (BasicItemView__new_2 (deref l_itemInterface) (BasicArrayListD__new_0)) (jm_getDoc_0 (deref l_viewDocumentInterface)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_appendChild_1__hU (deref l_itemNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (BasketData__sget_ITEMTOTALINBASKET) (jgetf_ONE (InventorySearchUtil__uget_commonPhoneStrings this))))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_appendChild_1__hU (deref l_inventoryNode) (jm_cloneNode_1__hZ (deref l_itemNode) 1:i64))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    l_currentPage = (ji ((jidiv (ji ((deref l_numberOfResults) + 1:i64)) (deref l_pageLength)) - 1:i64))
                    l_numberOfResultsOnCurrentPage = (ji ((deref l_numberOfResultsOnCurrentPage) + 1:i64))
                    if (jt (jb ((deref l_lastPage) < (deref l_currentPage))))
                        if (jt (jb ((jt (jb ((deref l_currentPage) >= (deref l_startPage)))) and (jt (jb ((deref l_currentPage) <= (deref l_endPage)))))))
                            (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE) (jm_toString_0 (Integer__new_1 (deref l_numberOfResultsOnCurrentPage)))))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jr_aset (deref l_documents) (deref l_currentPage) (jm_getDoc_0 (deref l_viewDocumentInterface)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jr_aset (deref l_inventoryNodes) (deref l_currentPage) (deref l_inventoryNode))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_savedPagesInRange = (ji ((deref l_savedPagesInRange) + 1:i64))
                            l_viewDocumentInterface = (TransformStoreDocumentFactory__s_getInstance_1__hO__xSearchRequest (deref l_searchRequest))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_inventoryNode = (jm_createElement_1__hS (jm_getDoc_0 (deref l_viewDocumentInterface)) (InventoryData__sget_INVENTORY))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_appendChild_1__hO__xNode (jm_getBaseNode_0 (deref l_viewDocumentInterface)) (deref l_inventoryNode))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_PAGE) (jm_toString_0 (Integer__new_1 (ji ((deref l_currentPage) + 1:i64))))))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jm_getFileBaseName_0 (deref l_searchRequest)) != 0:i64)))
                                (jm_appendChild_1__hU (deref l_inventoryNode) (jm_getFileBaseNameNode_1__hU (deref l_searchRequest) (jm_getDoc_0 (deref l_viewDocumentInterface))))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        l_lastPage = (deref l_currentPage)
                        l_numberOfResultsOnCurrentPage = 0:i64
                        _;
                    l_numberOfResults = (ji ((deref l_numberOfResults) + 1:i64))
                    if (jt (jb ((deref l_lastPage) >= (ji ((deref l_MAXPAGES) - 1:i64)))))
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((deref l_numberOfResultsOnCurrentPage) > 0:i64))) and (jt (jb ((jt (jb ((ji ((deref l_currentPage) + 1:i64)) >= (deref l_startPage)))) and (jt (jb ((ji ((deref l_currentPage) + 1:i64)) <= (deref l_endPage))))))))))
                (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hUSS (jm_getDoc_0 (deref l_viewDocumentInterface)) (SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE) (jm_toString_0 (Integer__new_1 (ji ((deref l_numberOfResultsOnCurrentPage) - 1:i64))))))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (deref l_documents) (ji ((deref l_lastPage) + 1:i64)) (jm_getDoc_0 (deref l_viewDocumentInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (deref l_inventoryNodes) (ji ((deref l_lastPage) + 1:i64)) (deref l_inventoryNode))
                if ((deref jexc) != 0:i64)
                    break;
                l_savedPagesInRange = (ji ((deref l_savedPagesInRange) + 1:i64))
                _;
            if (jt (jb ((deref l_numberOfResultsOnCurrentPage) > 0:i64)))
                l_lastPage = (ji ((deref l_lastPage) + 1:i64))
                _;
            if (jt (jb ((deref l_endPage) > (ji ((deref l_MAXPAGES) - 1:i64)))))
                l_endPage = (ji ((deref l_MAXPAGES) - 1:i64))
                _;
            local l_index : i64 = (deref l_startPage)
            local jfirst_N83471 : bool = true
            loop ()
                if (not (deref jfirst_N83471))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N83471 = false
                if (not (jt (jb ((deref l_index) <= (deref l_endPage)))))
                    break;
                if (jt (jb ((deref l_index) <= (deref l_lastPage))))
                    local l_tempDocument : i64 = (jr_aget (deref l_documents) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendChild_1__hU (jr_aget (deref l_inventoryNodes) (deref l_index)) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_tempDocument) (SearchData__sget_TOTAL_NUMBER_PAGES) (jm_toString_0 (Integer__new_1 (ji ((deref l_lastPage) + 1:i64))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendChild_1__hU (jr_aget (deref l_inventoryNodes) (deref l_index)) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_tempDocument) (SearchData__sget_TOTAL_NUMBER_ITEMS) (jm_toString_0 (Integer__new_1 (deref l_numberOfResults)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_pageIndex : i64 = 0:i64
                    local jfirst_N83786 : bool = true
                    loop ()
                        if (not (deref jfirst_N83786))
                            l_pageIndex = (ji ((deref l_pageIndex) + 1:i64))
                            _;
                        jfirst_N83786 = false
                        if (not (jt (jb ((deref l_pageIndex) <= (deref l_lastPage)))))
                            break;
                        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (jm_getFileBaseName_0 (deref l_searchRequest)))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((jm_length_0 (deref l_stringBuffer)) > 0:i64)))
                            if (jt (jb ((deref l_pageIndex) != 0:i64)))
                                (jm_append_1__hS (deref l_stringBuffer) (jr_strOfLong (deref l_pageIndex)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            (jm_appendChild_1__hU (jr_aget (deref l_inventoryNodes) (deref l_index)) (ModDomHelper__s_createNameValueNodes_4__hOSSS__xDocument_String_String_String (deref l_tempDocument) (SearchData__sget_PAGE_INFO) (jr_strOfLong (deref l_pageIndex)) (jm_toString_0 (deref l_stringBuffer))))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            (jm_appendChild_1__hU (jr_aget (deref l_inventoryNodes) (deref l_index)) (ModDomHelper__s_createNameValueNodes_4__hOSSS__xDocument_String_String_String (deref l_tempDocument) (SearchData__sget_PAGE_INFO) (jr_strOfLong (deref l_pageIndex)) (SearchData__sget_SEARCH)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_success : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_tempDocument))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (deref l_productListingPages) (deref l_index) (jm_translate_1__hS (StoreTransformer__new_2 (deref l_abeClientInformation) (TransformInfoHttpSearch__new_1 (deref l_searchRequest))) (deref l_success)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_savedPagesInRange) == 0:i64)))
                local l_result : i64 = (jm_getNoResults_2__hOO__xTransformDocumentInterface_Node this (deref l_viewDocumentInterface) (deref l_inventoryNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (deref l_productListingPages) 0:i64 (jm_translate_1__hS (StoreTransformer__new_2 (deref l_abeClientInformation) (TransformInfoHttpSearch__new_1 (deref l_searchRequest))) (deref l_result)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_productListingPages)
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventorySearchUtil__uget_logUtil this) (jgetf_FAILURE (InventorySearchUtil__uget_commonStrings this)) this (jr_str "search") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


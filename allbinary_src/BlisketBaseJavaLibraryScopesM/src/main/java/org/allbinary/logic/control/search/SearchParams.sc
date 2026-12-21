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
# jpackage org.allbinary.logic.control.search
# jclass SearchParams extends Object
# jfield SearchParams columnsAndSearchValues order sortBy listLength startPage endPage
global SearchParams__sinit = 0:i64
# jsig SearchParams__clinit -> i64
fn SearchParams__clinit ()
    returning i64
    if ((deref SearchParams__sinit) != 0:i64)
        return 0:i64
    SearchParams__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SearchParams__initFields i64 -> i64
fn SearchParams__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SearchParams__init_1 i64 i64 -> i64
fn SearchParams__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SearchParams__initFields this)
    (SearchParams__uset_columnsAndSearchValues this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLength_1__hU this (jm_getParameter_1__hS (deref l_request) (SearchData__sget_LENGTH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOrder_1__hU this (jm_getParameter_1__hS (deref l_request) (SearchData__sget_ORDER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_page : i64 = (jm_getParameter_1__hS (deref l_request) (SearchData__sget_PAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStartPage_1__hS this (deref l_page))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEndPage_1__hS this (deref l_page))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSortBy_1__hU this (jm_getParameter_1__hS (deref l_request) (SearchData__sget_SORTBY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_columnName : i64 = (jm_getParameter_1__hS (deref l_request) (jr_concat (SearchData__sget_COLUMNNAME) (jr_str "[0]")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnValue : i64 = (jm_getParameter_1__hS (deref l_request) (jr_concat (SearchData__sget_COLUMNVALUE) (jr_str "[0]")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_columnName) != 0:i64)))
            (jm_add_2__hSS this (deref l_columnName) (deref l_columnValue))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            l_columnName = (jm_getParameter_1__hS (deref l_request) (jr_concat (jr_concat (jr_concat (SearchData__sget_COLUMNNAME) (jr_str "[")) (jr_strOfLong (deref l_index))) (jr_str "]")))
            if ((deref jexc) != 0:i64)
                break;
            l_columnValue = (jm_getParameter_1__hS (deref l_request) (jr_concat (jr_concat (jr_concat (SearchData__sget_COLUMNVALUE) (jr_str "[")) (jr_strOfLong (deref l_index))) (jr_str "]")))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SearchParams__new_1 i64 -> i64
fn SearchParams__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (SearchParams__clinit)
    local this : i64 = (jnew (deref jcid_SearchParams) (deref jsize_SearchParams))
    (SearchParams__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SearchParams__m_add_2__pSS i64 i64 i64 -> i64
fn SearchParams__m_add_2__pSS (this p_column p_value)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_value = (jI p_value)
    local l_column : i64 = p_column
    local l_value : i64 = p_value
    (jm_put_2__hSS (SearchParams__uget_columnsAndSearchValues this) (deref l_column) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SearchParams__m_setOrder_1__pS i64 i64 -> i64
fn SearchParams__m_setOrder_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchParams__uset_order this (deref l_value))
    return 0:i64
# jsig SearchParams__m_setSortBy_1__pS i64 i64 -> i64
fn SearchParams__m_setSortBy_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchParams__uset_sortBy this (deref l_value))
    return 0:i64
# jsig SearchParams__m_setLength_1__pS i64 i64 -> i64
fn SearchParams__m_setLength_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchParams__uset_listLength this (deref l_value))
    return 0:i64
# jsig SearchParams__m_setStartPage_1__pS i64 i64 -> i64
fn SearchParams__m_setStartPage_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchParams__uset_startPage this (deref l_value))
    return 0:i64
# jsig SearchParams__m_setEndPage_1__pS i64 i64 -> i64
fn SearchParams__m_setEndPage_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchParams__uset_endPage this (deref l_value))
    return 0:i64
# jsig SearchParams__m_get_0 i64 -> i64
fn SearchParams__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_columnsAndSearchValues this)
# jsig SearchParams__m_getOrder_0 i64 -> i64
fn SearchParams__m_getOrder_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_order this)
# jsig SearchParams__m_getSortBy_0 i64 -> i64
fn SearchParams__m_getSortBy_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_sortBy this)
# jsig SearchParams__m_getLength_0 i64 -> i64
fn SearchParams__m_getLength_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_listLength this)
# jsig SearchParams__m_getLengthInt_0 i64 -> i64
fn SearchParams__m_getLengthInt_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((SearchParams__uget_listLength this) != 0:i64)))
        return (Integer__new_1 (SearchParams__uget_listLength this))
    else
        return (Integer__new_1 0:i64)
# jsig SearchParams__m_getStartPage_0 i64 -> i64
fn SearchParams__m_getStartPage_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_startPage this)
# jsig SearchParams__m_getEndPage_0 i64 -> i64
fn SearchParams__m_getEndPage_0 (this)
    returning i64
    let this = (jI this)
    return (SearchParams__uget_endPage this)
# jsig SearchParams__m_getStartPageInt_0 i64 -> i64
fn SearchParams__m_getStartPageInt_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((SearchParams__uget_startPage this) != 0:i64)))
        return (Integer__new_1 (SearchParams__uget_startPage this))
    else
        return (Integer__new_1 0:i64)
# jsig SearchParams__m_getEndPageInt_0 i64 -> i64
fn SearchParams__m_getEndPageInt_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((SearchParams__uget_endPage this) != 0:i64)))
        return (Integer__new_1 (SearchParams__uget_endPage this))
    else
        return (Integer__new_1 0:i64)
# jsig SearchParams__m_getParamsNode_1__pO__xDocument i64 i64 -> i64
fn SearchParams__m_getParamsNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_paramsNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_PARAMS) (SearchData__sget_PARAMS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO (deref l_paramsNode) (jm_getFieldsNode_1__hO__xDocument this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO (deref l_paramsNode) (jm_getOrderNode_1__hO__xDocument this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO (deref l_paramsNode) (jm_getSortByNode_1__hO__xDocument this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO (deref l_paramsNode) (jm_getLengthNode_1__hO__xDocument this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_paramsNode)
# jsig SearchParams__m_getFieldsNode_1__pO__xDocument i64 i64 -> i64
fn SearchParams__m_getFieldsNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_fieldsNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_FIELDS) (jm_toString_0 (Integer__new_1 (jm_size_0 (SearchParams__uget_columnsAndSearchValues this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (SearchParams__uget_columnsAndSearchValues this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_searchValueArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_searchValueArray))
    local l_index : i64 = 0:i64
    local jfirst_N72169 : bool = true
    loop ()
        if (not (deref jfirst_N72169))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72169 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_key : i64 = (jr_aget (deref l_searchValueArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_searchValue : i64 = (jm_get_1__hS (SearchParams__uget_columnsAndSearchValues this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_fieldsNode) (ModDomHelper__s_createNameValueNodes_4__hOSSS__xDocument_String_String_String (deref l_document) (SearchData__sget_FIELD) (deref l_key) (ToDomHelper__s_convertNull_1__hS (deref l_searchValue))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_fieldsNode)
# jsig SearchParams__m_getOrderNode_1__pO__xDocument i64 i64 -> i64
fn SearchParams__m_getOrderNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_ORDER) (ToDomHelper__s_convertNull_1__hO (jm_getOrder_0 this)))
# jsig SearchParams__m_getSortByNode_1__pO__xDocument i64 i64 -> i64
fn SearchParams__m_getSortByNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_SORTBY) (ToDomHelper__s_convertNull_1__hO (jm_getSortBy_0 this)))
# jsig SearchParams__m_getLengthNode_1__pO__xDocument i64 i64 -> i64
fn SearchParams__m_getLengthNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_LENGTH) (ToDomHelper__s_convertNull_1__hO (jm_getLength_0 this)))


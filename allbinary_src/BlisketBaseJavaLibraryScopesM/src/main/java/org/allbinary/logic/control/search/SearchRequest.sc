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
# jclass SearchRequest extends AbContext
# jfield SearchRequest xslFile pageName contentType searchParams storeFront
global SearchRequest__sinit = 0:i64
# jsig SearchRequest__clinit -> i64
fn SearchRequest__clinit ()
    returning i64
    if ((deref SearchRequest__sinit) != 0:i64)
        return 0:i64
    SearchRequest__sinit = 1:i64
    (AbContext__clinit)
    return 0:i64
# jsig SearchRequest__initFields i64 -> i64
fn SearchRequest__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SearchRequest__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SearchRequest__init_6 (this p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_storeFront = (jI p_storeFront)
    let p_searchParams = (jI p_searchParams)
    let p_xslFile = (jI p_xslFile)
    let p_contentType = (jI p_contentType)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_storeFront : i64 = p_storeFront
    local l_searchParams : i64 = p_searchParams
    local l_xslFile : i64 = p_xslFile
    local l_contentType : i64 = p_contentType
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (AbContext__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SearchRequest__initFields this)
    (SearchRequest__uset_storeFront this (deref l_storeFront))
    (SearchRequest__uset_searchParams this (deref l_searchParams))
    (SearchRequest__uset_xslFile this (deref l_xslFile))
    (SearchRequest__uset_pageName this (SearchRequest__uget_pageName this))
    (SearchRequest__uset_contentType this (deref l_contentType))
    return 0:i64
# jsig SearchRequest__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn SearchRequest__new_6 (p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext)
    returning i64
    let p_storeFront = (jI p_storeFront)
    let p_searchParams = (jI p_searchParams)
    let p_xslFile = (jI p_xslFile)
    let p_contentType = (jI p_contentType)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (SearchRequest__clinit)
    local this : i64 = (jnew (deref jcid_SearchRequest) (deref jsize_SearchRequest))
    (SearchRequest__init_6 (deref this) p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SearchRequest__m_setStoreFront_1__pO__xStoreFrontInterface i64 i64 -> i64
fn SearchRequest__m_setStoreFront_1__pO__xStoreFrontInterface (this p_storeFront)
    returning i64
    let this = (jI this)
    let p_storeFront = (jI p_storeFront)
    local l_storeFront : i64 = p_storeFront
    (SearchRequest__uset_storeFront this (deref l_storeFront))
    return 0:i64
# jsig SearchRequest__m_setParams_1__pO__xSearchParams i64 i64 -> i64
fn SearchRequest__m_setParams_1__pO__xSearchParams (this p_searchParams)
    returning i64
    let this = (jI this)
    let p_searchParams = (jI p_searchParams)
    local l_searchParams : i64 = p_searchParams
    (SearchRequest__uset_searchParams this (deref l_searchParams))
    return 0:i64
# jsig SearchRequest__m_setXslFile_1__pS i64 i64 -> i64
fn SearchRequest__m_setXslFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchRequest__uset_xslFile this (deref l_value))
    return 0:i64
# jsig SearchRequest__m_setFileBaseName_1__pS i64 i64 -> i64
fn SearchRequest__m_setFileBaseName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchRequest__uset_pageName this (deref l_value))
    return 0:i64
# jsig SearchRequest__m_setContentType_1__pS i64 i64 -> i64
fn SearchRequest__m_setContentType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (SearchRequest__uset_contentType this (deref l_value))
    return 0:i64
# jsig SearchRequest__m_getStoreFront_0 i64 -> i64
fn SearchRequest__m_getStoreFront_0 (this)
    returning i64
    let this = (jI this)
    return (SearchRequest__uget_storeFront this)
# jsig SearchRequest__m_getParams_0 i64 -> i64
fn SearchRequest__m_getParams_0 (this)
    returning i64
    let this = (jI this)
    return (SearchRequest__uget_searchParams this)
# jsig SearchRequest__m_getXslFile_0 i64 -> i64
fn SearchRequest__m_getXslFile_0 (this)
    returning i64
    let this = (jI this)
    return (SearchRequest__uget_xslFile this)
# jsig SearchRequest__m_getFileBaseName_0 i64 -> i64
fn SearchRequest__m_getFileBaseName_0 (this)
    returning i64
    let this = (jI this)
    return (SearchRequest__uget_pageName this)
# jsig SearchRequest__m_getContentType_0 i64 -> i64
fn SearchRequest__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (SearchRequest__uget_contentType this)
# jsig SearchRequest__m_getFileBaseNameNode_1__pO__xDocument i64 i64 -> i64
fn SearchRequest__m_getFileBaseNameNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSO (deref l_document) (SearchData__sget_FILENAME) (jm_getFileBaseName_0 this))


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
# jclass TableSearchRequest extends Object
# jfield TableSearchRequest xslFile pageName contentType keywords searchParams
global TableSearchRequest__sinit = 0:i64
# jsig TableSearchRequest__clinit -> i64
fn TableSearchRequest__clinit ()
    returning i64
    if ((deref TableSearchRequest__sinit) != 0:i64)
        return 0:i64
    TableSearchRequest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TableSearchRequest__initFields i64 -> i64
fn TableSearchRequest__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TableSearchRequest__init_4 i64 i64 i64 i64 i64 -> i64
fn TableSearchRequest__init_4 (this p_keywords p_searchParams p_xslFile p_contentType)
    returning i64
    let this = (jI this)
    let p_keywords = (jI p_keywords)
    let p_searchParams = (jI p_searchParams)
    let p_xslFile = (jI p_xslFile)
    let p_contentType = (jI p_contentType)
    local l_keywords : i64 = p_keywords
    local l_searchParams : i64 = p_searchParams
    local l_xslFile : i64 = p_xslFile
    local l_contentType : i64 = p_contentType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TableSearchRequest__initFields this)
    (TableSearchRequest__uset_keywords this (deref l_keywords))
    (TableSearchRequest__uset_searchParams this (deref l_searchParams))
    (TableSearchRequest__uset_xslFile this (deref l_xslFile))
    (TableSearchRequest__uset_pageName this (TableSearchRequest__uget_pageName this))
    (TableSearchRequest__uset_contentType this (deref l_contentType))
    return 0:i64
# jsig TableSearchRequest__new_4 i64 i64 i64 i64 -> i64
fn TableSearchRequest__new_4 (p_keywords p_searchParams p_xslFile p_contentType)
    returning i64
    let p_keywords = (jI p_keywords)
    let p_searchParams = (jI p_searchParams)
    let p_xslFile = (jI p_xslFile)
    let p_contentType = (jI p_contentType)
    (TableSearchRequest__clinit)
    local this : i64 = (jnew (deref jcid_TableSearchRequest) (deref jsize_TableSearchRequest))
    (TableSearchRequest__init_4 (deref this) p_keywords p_searchParams p_xslFile p_contentType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TableSearchRequest__m_setKeywords_1__pS i64 i64 -> i64
fn TableSearchRequest__m_setKeywords_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TableSearchRequest__uset_keywords this (deref l_value))
    return 0:i64
# jsig TableSearchRequest__m_setParams_1__pO__xSearchParams i64 i64 -> i64
fn TableSearchRequest__m_setParams_1__pO__xSearchParams (this p_searchParams)
    returning i64
    let this = (jI this)
    let p_searchParams = (jI p_searchParams)
    local l_searchParams : i64 = p_searchParams
    (TableSearchRequest__uset_searchParams this (deref l_searchParams))
    return 0:i64
# jsig TableSearchRequest__m_setXslFile_1__pS i64 i64 -> i64
fn TableSearchRequest__m_setXslFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TableSearchRequest__uset_xslFile this (deref l_value))
    return 0:i64
# jsig TableSearchRequest__m_setFileBaseName_1__pS i64 i64 -> i64
fn TableSearchRequest__m_setFileBaseName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TableSearchRequest__uset_pageName this (deref l_value))
    return 0:i64
# jsig TableSearchRequest__m_setContentType_1__pS i64 i64 -> i64
fn TableSearchRequest__m_setContentType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TableSearchRequest__uset_contentType this (deref l_value))
    return 0:i64
# jsig TableSearchRequest__m_getKeywords_0 i64 -> i64
fn TableSearchRequest__m_getKeywords_0 (this)
    returning i64
    let this = (jI this)
    return (TableSearchRequest__uget_keywords this)
# jsig TableSearchRequest__m_getParams_0 i64 -> i64
fn TableSearchRequest__m_getParams_0 (this)
    returning i64
    let this = (jI this)
    return (TableSearchRequest__uget_searchParams this)
# jsig TableSearchRequest__m_getXslFile_0 i64 -> i64
fn TableSearchRequest__m_getXslFile_0 (this)
    returning i64
    let this = (jI this)
    local l_path : i64 = (jr_concat (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (TableSearchRequest__uget_xslFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_path)
# jsig TableSearchRequest__m_getFileBaseName_0 i64 -> i64
fn TableSearchRequest__m_getFileBaseName_0 (this)
    returning i64
    let this = (jI this)
    return (TableSearchRequest__uget_pageName this)
# jsig TableSearchRequest__m_getContentType_0 i64 -> i64
fn TableSearchRequest__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (TableSearchRequest__uget_contentType this)
# jsig TableSearchRequest__m_getFileBaseNameNode_1__pO__xDocument i64 i64 -> i64
fn TableSearchRequest__m_getFileBaseNameNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSO (deref l_document) (SearchData__sget_FILENAME) (jm_getFileBaseName_0 this))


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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfoHttpSearch extends TransformInfoHttp
global TransformInfoHttpSearch__sinit = 0:i64
# jsig TransformInfoHttpSearch__clinit -> i64
fn TransformInfoHttpSearch__clinit ()
    returning i64
    if ((deref TransformInfoHttpSearch__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpSearch__sinit = 1:i64
    (TransformInfoHttp__clinit)
    return 0:i64
# jsig TransformInfoHttpSearch__initFields i64 -> i64
fn TransformInfoHttpSearch__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoHttpSearch__init_1 i64 i64 -> i64
fn TransformInfoHttpSearch__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (TransformInfoHttp__init_2 this (jm_getPropertiesHashMap_0 (deref l_searchRequest)) (jm_getPageContext_0 (deref l_searchRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpSearch__initFields this)
    if (jt (jb ((jm_getName_0 (jm_getStoreFront_0 (deref l_searchRequest))) != 0:i64)))
        (jm_setStoreName_1__hS this (jm_getName_0 (jm_getStoreFront_0 (deref l_searchRequest))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setStoreName_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_dataFileName : i64 = (jm_getXslFile_0 (deref l_searchRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTemplateFile_1__hS this (deref l_dataFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpSearch__new_1 i64 -> i64
fn TransformInfoHttpSearch__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (TransformInfoHttpSearch__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpSearch) (deref jsize_TransformInfoHttpSearch))
    (TransformInfoHttpSearch__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpSearch__m_getPath_0 i64 -> i64
fn TransformInfoHttpSearch__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getStoreName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransformInfoHttpSearch__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfoHttpSearch__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getTemplateFile_0 this))
# jsig TransformInfoHttpSearch__m_getObjectConfigFilePath_0 i64 -> i64
fn TransformInfoHttpSearch__m_getObjectConfigFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getObjectConfigFile_0 this))
# jsig TransformInfoHttpSearch__m_getDataFilePath_0 i64 -> i64
fn TransformInfoHttpSearch__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getDataFile_0 this))


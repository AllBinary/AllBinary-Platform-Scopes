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
# jclass TransformInfoHttpContext extends TransformInfoHttp
# jfield TransformInfoHttpContext logUtil
global TransformInfoHttpContext__sinit = 0:i64
# jsig TransformInfoHttpContext__clinit -> i64
fn TransformInfoHttpContext__clinit ()
    returning i64
    if ((deref TransformInfoHttpContext__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpContext__sinit = 1:i64
    (TransformInfoHttp__clinit)
    return 0:i64
# jsig TransformInfoHttpContext__initFields i64 -> i64
fn TransformInfoHttpContext__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoHttpContext__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpContext__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttpContext__init_3 (this p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_databaseHashMap : i64 = p_databaseHashMap
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfoHttp__init_3 this (deref l_databaseHashMap) (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpContext__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Database HashMap: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_databaseHashMap)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AProperties HashMap: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_propertiesHashMap)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfoHttpContext__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_CONSTRUCTOR (TransformInfoHttpContext__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setStoreName_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpContext__new_3 i64 i64 i64 -> i64
fn TransformInfoHttpContext__new_3 (p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpContext__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpContext) (deref jsize_TransformInfoHttpContext))
    (TransformInfoHttpContext__init_3 (deref this) p_databaseHashMap p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpContext__init_2 i64 i64 i64 -> i64
fn TransformInfoHttpContext__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfoHttp__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpContext__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttpContext__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jgetf_CONSTRUCTOR (TransformInfoHttpContext__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setStoreName_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpContext__new_2 i64 i64 -> i64
fn TransformInfoHttpContext__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpContext__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpContext) (deref jsize_TransformInfoHttpContext))
    (TransformInfoHttpContext__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpContext__m_getPath_0 i64 -> i64
fn TransformInfoHttpContext__m_getPath_0 (this)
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
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INSTALLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getStoreName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransformInfoHttpContext__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfoHttpContext__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getTemplateFile_0 this))
# jsig TransformInfoHttpContext__m_getObjectConfigFilePath_0 i64 -> i64
fn TransformInfoHttpContext__m_getObjectConfigFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getObjectConfigFile_0 this))
# jsig TransformInfoHttpContext__m_getDataFilePath_0 i64 -> i64
fn TransformInfoHttpContext__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getDataFile_0 this))


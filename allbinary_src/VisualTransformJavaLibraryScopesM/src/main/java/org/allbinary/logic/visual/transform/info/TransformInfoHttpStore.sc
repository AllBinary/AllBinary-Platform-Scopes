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
# jclass TransformInfoHttpStore extends TransformInfoHttp implements TransformInfoHttpStoreInterface
# jfield TransformInfoHttpStore logUtil
global TransformInfoHttpStore__sinit = 0:i64
# jsig TransformInfoHttpStore__clinit -> i64
fn TransformInfoHttpStore__clinit ()
    returning i64
    if ((deref TransformInfoHttpStore__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpStore__sinit = 1:i64
    (TransformInfoHttp__clinit)
    return 0:i64
# jsig TransformInfoHttpStore__initFields i64 -> i64
fn TransformInfoHttpStore__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoHttpStore__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpStore__init_2 i64 i64 i64 -> i64
fn TransformInfoHttpStore__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfoHttp__init_3 this (deref l_propertiesHashMap) (deref l_pageContext) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpStore__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttpStore__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jgetf_CONSTRUCTOR (TransformInfoHttpStore__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoHttpStore__new_2 i64 i64 -> i64
fn TransformInfoHttpStore__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpStore__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpStore) (deref jsize_TransformInfoHttpStore))
    (TransformInfoHttpStore__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpStore__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttpStore__init_3 (this p_databaseHashMap p_propertiesHashMap p_pageContext)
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
    (TransformInfoHttpStore__initFields this)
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
        (jm_putF_3__hSOS (TransformInfoHttpStore__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "Constructor(HashMap, HashMap , PageContext)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setStoreName_1__hO__xString this (jm_get_1__hS (deref l_databaseHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpStore__new_3 i64 i64 i64 -> i64
fn TransformInfoHttpStore__new_3 (p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpStore__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpStore) (deref jsize_TransformInfoHttpStore))
    (TransformInfoHttpStore__init_3 (deref this) p_databaseHashMap p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpStore__init_b_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttpStore__init_b_3 (this p_storeFrontInterface p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfoHttp__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpStore__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttpStore__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jgetf_CONSTRUCTOR (TransformInfoHttpStore__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setStoreName_1__hS this (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpStore__new_b_3 i64 i64 i64 -> i64
fn TransformInfoHttpStore__new_b_3 (p_storeFrontInterface p_propertiesHashMap p_pageContext)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpStore__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpStore) (deref jsize_TransformInfoHttpStore))
    (TransformInfoHttpStore__init_b_3 (deref this) p_storeFrontInterface p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpStore__m_getPath_0 i64 -> i64
fn TransformInfoHttpStore__m_getPath_0 (this)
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
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getStoreName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransformInfoHttpStore__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfoHttpStore__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getTemplateFile_0 this))
# jsig TransformInfoHttpStore__m_getObjectConfigFilePath_0 i64 -> i64
fn TransformInfoHttpStore__m_getObjectConfigFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getObjectConfigFile_0 this))
# jsig TransformInfoHttpStore__m_getDataFilePath_0 i64 -> i64
fn TransformInfoHttpStore__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jm_getPath_0 this) (jm_getDataFile_0 this))
# jsig TransformInfoHttpStore__m_setStoreName_1__pS i64 i64 -> i64
fn TransformInfoHttpStore__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoHttp__m_setStoreName_1__hS this (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpStore__m_getStoreName_0 i64 -> i64
fn TransformInfoHttpStore__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoHttp__m_getStoreName_0 this)


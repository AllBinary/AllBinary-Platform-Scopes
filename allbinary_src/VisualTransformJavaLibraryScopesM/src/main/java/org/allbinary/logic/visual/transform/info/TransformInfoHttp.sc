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
# jclass TransformInfoHttp extends TransformInfo implements TransformInfoHttpInterface
# jfield TransformInfoHttp logUtil abContext
global TransformInfoHttp__sinit = 0:i64
# jsig TransformInfoHttp__clinit -> i64
fn TransformInfoHttp__clinit ()
    returning i64
    if ((deref TransformInfoHttp__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttp__sinit = 1:i64
    (TransformInfo__clinit)
    return 0:i64
# jsig TransformInfoHttp__initFields i64 -> i64
fn TransformInfoHttp__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoHttp__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttp__init_3 (this p_propertiesHashMap p_pageContext p_crud)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    let p_crud = (jI p_crud)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    local l_crud : i64 = p_crud
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttp__initFields this)
    (TransformInfoHttp__uset_abContext this (AbContext__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttp__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jr_str "Constructor(HashMap, PageContext, boolean)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_override_1__hO__xHashMap this (deref l_propertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__new_3 i64 i64 i64 -> i64
fn TransformInfoHttp__new_3 (p_propertiesHashMap p_pageContext p_crud)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    let p_crud = (jI p_crud)
    (TransformInfoHttp__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttp) (deref jsize_TransformInfoHttp))
    (TransformInfoHttp__init_3 (deref this) p_propertiesHashMap p_pageContext p_crud)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttp__init_b_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttp__init_b_3 (this p_request p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_request : i64 = p_request
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttp__initFields this)
    (TransformInfoHttp__uset_abContext this (AbContext__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttp__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jr_str "Constructor(HttpServletRequest, HashMap, PageContext)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_set_1__hU this (jm_toHashMap_0 (RequestParams__new_1 (deref l_request))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_override_1__hO__xHashMap this (deref l_propertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__new_b_3 i64 i64 i64 -> i64
fn TransformInfoHttp__new_b_3 (p_request p_propertiesHashMap p_pageContext)
    returning i64
    let p_request = (jI p_request)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttp__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttp) (deref jsize_TransformInfoHttp))
    (TransformInfoHttp__init_b_3 (deref this) p_request p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttp__init_c_3 i64 i64 i64 i64 -> i64
fn TransformInfoHttp__init_c_3 (this p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_databaseHashMap : i64 = p_databaseHashMap
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttp__initFields this)
    (TransformInfoHttp__uset_abContext this (AbContext__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttp__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jr_str "Constructor(HashMap, HashMap, PageContext)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_set_1__hO__xHashMap this (deref l_databaseHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__new_c_3 i64 i64 i64 -> i64
fn TransformInfoHttp__new_c_3 (p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttp__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttp) (deref jsize_TransformInfoHttp))
    (TransformInfoHttp__init_c_3 (deref this) p_databaseHashMap p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttp__init_2 i64 i64 i64 -> i64
fn TransformInfoHttp__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttp__initFields this)
    (TransformInfoHttp__uset_abContext this (AbContext__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttp__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jr_str "Constructor(HashMap, PageContext)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_set_1__hO__xHashMap this (deref l_propertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__new_2 i64 i64 -> i64
fn TransformInfoHttp__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttp__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttp) (deref jsize_TransformInfoHttp))
    (TransformInfoHttp__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttp__init_1 i64 i64 -> i64
fn TransformInfoHttp__init_1 (this p_parentViewOfThisTransformInfoInterface)
    returning i64
    let this = (jI this)
    let p_parentViewOfThisTransformInfoInterface = (jI p_parentViewOfThisTransformInfoInterface)
    local l_parentViewOfThisTransformInfoInterface : i64 = p_parentViewOfThisTransformInfoInterface
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttp__initFields this)
    (TransformInfoHttp__uset_abContext this (AbContext__new_2 (jm_getPropertiesHashMap_0 (deref l_parentViewOfThisTransformInfoInterface)) (jm_getPageContext_0 (deref l_parentViewOfThisTransformInfoInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttp__new_1 i64 -> i64
fn TransformInfoHttp__new_1 (p_parentViewOfThisTransformInfoInterface)
    returning i64
    let p_parentViewOfThisTransformInfoInterface = (jI p_parentViewOfThisTransformInfoInterface)
    (TransformInfoHttp__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttp) (deref jsize_TransformInfoHttp))
    (TransformInfoHttp__init_1 (deref this) p_parentViewOfThisTransformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttp__m_set_1__pO__xHashMap i64 i64 -> i64
fn TransformInfoHttp__m_set_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttp__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "set()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStoreName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObjectFile_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTFILENAME (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObject_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECT (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigString : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (deref l_objectConfigString) 10:i64 (AbSqlData__sget_MAXBLOB)))
        (jm_setObjectConfig_1__hS this (deref l_objectConfigString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setObjectConfig_1__hS this (jm_toString_0 (TransformInfoObjectConfig__new_1 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isEmpty_1__hO__xString (deref l_stringValidationUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData))))))
        (jm_setObjectConfigFile_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setTemplateFile_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_TEMPLATEFILENAME (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTemplate_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_TEMPLATE (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDataFile_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_DATAFILENAME (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setData_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_DATA (deref l_transformInfoData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hUOS (TransformInfoHttp__uget_logUtil this) (jm_log_0 this) this (jr_str "set()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoHttp__m_getWeblisketSession_0 i64 -> i64
fn TransformInfoHttp__m_getWeblisketSession_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWeblisketSession_0 (TransformInfoHttp__uget_abContext this))
# jsig TransformInfoHttp__m_getPageContext_0 i64 -> i64
fn TransformInfoHttp__m_getPageContext_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPageContext_0 (TransformInfoHttp__uget_abContext this))
# jsig TransformInfoHttp__m_getPropertiesHashMap_0 i64 -> i64
fn TransformInfoHttp__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPropertiesHashMap_0 (TransformInfoHttp__uget_abContext this))
# jsig TransformInfoHttp__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfoHttp__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jm_getTemplateFile_0 this))
# jsig TransformInfoHttp__m_getObjectConfigFilePath_0 i64 -> i64
fn TransformInfoHttp__m_getObjectConfigFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jm_getObjectConfigFile_0 this))
# jsig TransformInfoHttp__m_getDataFilePath_0 i64 -> i64
fn TransformInfoHttp__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jm_getDataFile_0 this))


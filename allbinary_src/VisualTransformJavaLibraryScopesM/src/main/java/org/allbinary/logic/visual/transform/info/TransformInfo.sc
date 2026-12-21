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
# jclass TransformInfo extends Object implements TransformInfoInterface
# jfield TransformInfo logUtil commonStrings abeClientInformation isChild name storeName objectFileName anyType objectConfigFileName objectConfigInterface template templateFileName dataFileName data
global TransformInfo__sinit = 0:i64
# jsig TransformInfo__clinit -> i64
fn TransformInfo__clinit ()
    returning i64
    if ((deref TransformInfo__sinit) != 0:i64)
        return 0:i64
    TransformInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfo__initFields i64 -> i64
fn TransformInfo__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__uset_isChild this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__uset_data this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfo__init_0 i64 -> i64
fn TransformInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__initFields this)
    return 0:i64
# jsig TransformInfo__new_0 -> i64
fn TransformInfo__new_0 ()
    returning i64
    (TransformInfo__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfo) (deref jsize_TransformInfo))
    (TransformInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfo__init_1 i64 i64 -> i64
fn TransformInfo__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfo__new_1 i64 -> i64
fn TransformInfo__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (TransformInfo__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfo) (deref jsize_TransformInfo))
    (TransformInfo__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfo__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn TransformInfo__init_5 (this p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    let p_dataFileName = (jI p_dataFileName)
    local l_name : i64 = p_name
    local l_objectFileName : i64 = p_objectFileName
    local l_objectConfigFileName : i64 = p_objectConfigFileName
    local l_templateFileName : i64 = p_templateFileName
    local l_dataFileName : i64 = p_dataFileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfo__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObjectFile_1__hS this (deref l_objectFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObjectConfigFile_1__hS this (deref l_objectConfigFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTemplateFile_1__hS this (deref l_templateFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDataFile_1__hS this (deref l_dataFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfo__new_5 i64 i64 i64 i64 i64 -> i64
fn TransformInfo__new_5 (p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    returning i64
    let p_name = (jI p_name)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    let p_dataFileName = (jI p_dataFileName)
    (TransformInfo__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfo) (deref jsize_TransformInfo))
    (TransformInfo__init_5 (deref this) p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfo__m_override_1__pO__xHashMap i64 i64 -> i64
fn TransformInfo__m_override_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aName))))
        (TransformInfo__uset_name this (deref l_aName))
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfo properties overridden for: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A properties: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "override(HashMap hashMap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_aStoreName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aStoreName))))
        (TransformInfo__uset_storeName this (deref l_aStoreName))
        _;
    local l_aObjectFileName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aObjectFileName))))
        (TransformInfo__uset_objectFileName this (deref l_aObjectFileName))
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aObject : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECT (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aObject))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "TransformInfo override view Object for: ") (jm_getName_0 this)) this (jr_str "override(HashMap hashMap)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_fileDataString : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectData__s_getInstance_0))) (AbPath__new_2 (jm_toString_0 (deref l_fileAbPath)) (deref l_aObject)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_fileDataString) != 0:i64)))
            (TransformInfo__uset_anyType this (deref l_fileDataString))
            _;
        _;
    if (jt (jnot (jm_isEmpty_1__hO__xString (deref l_stringValidationUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData))))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "TransformInfo override ObjectConfig for: ") (jm_getName_0 this)) this (jr_str "override(HashMap hashMap)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setObjectConfig_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_objectConfigFileName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_objectConfigFileName))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "TransformInfo override ObjectConfig File for: ") (jm_getName_0 this)) this (jr_str "override(HashMap hashMap)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setObjectConfigFile_1__hS this (deref l_objectConfigFileName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_type : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (OutputTypeData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_type))))
        if (jt (jb ((jm_getObjectConfigInterface_0 this) == 0:i64)))
            (jm_setObjectConfigInterface_1__hO__xTransformInfoObjectConfig this (TransformInfoObjectConfig__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setOutputTypeName_1__hS (jm_getObjectConfigInterface_0 this) (deref l_type))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_aTemplateFileName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_TEMPLATEFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aTemplateFileName))))
        (TransformInfo__uset_templateFileName this (deref l_aTemplateFileName))
        _;
    local l_aTemplate : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_TEMPLATE (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aTemplate))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "TransformInfo override Template for: ") (jm_getName_0 this)) this (jr_str "override(HashMap hashMap)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_fileDataString : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0))) (AbPath__new_2 (jm_toString_0 (deref l_fileAbPath)) (deref l_aTemplate)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_fileDataString))))
            (TransformInfo__uset_template this (deref l_fileDataString))
            _;
        _;
    local l_aDataFileName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_DATAFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aDataFileName))))
        (TransformInfo__uset_dataFileName this (deref l_aDataFileName))
        _;
    local l_aData : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_DATA (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aData))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "TransformInfo override Data for: ") (jm_getName_0 this)) this (jr_str "override(HashMap hashMap)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_fileDataString : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoDataData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoDataData__s_getInstance_0))) (AbPath__new_2 (jm_toString_0 (deref l_fileAbPath)) (deref l_aData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_fileDataString))))
            (TransformInfo__uset_data this (deref l_fileDataString))
            _;
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        l_stringBuffer = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_aName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATemp Object File: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_aObject))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATemp Object Config File: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getObjectConfigFilePath_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATemp Template File: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_aTemplate))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATemp Data File: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_aData))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AStore Name: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_aStoreName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AObjectFile: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getObjectFile_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "->TransformInfo"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "TransformInfoInterface(HashMap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hOOS (TransformInfo__uget_logUtil this) (jm_log_0 this) this (jr_str "override"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfo__m_log_0 i64 -> i64
fn TransformInfo__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AObject File: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_objectFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AObject Config File Path: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getObjectConfigFile_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATemplate File: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_templateFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AData File: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_dataFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AStore Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getObjectFile_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "->TransformInfo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfoInterface(HashMap)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransformInfo__m_setName_1__pS i64 i64 -> i64
fn TransformInfo__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_name this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setStoreName_1__pS i64 i64 -> i64
fn TransformInfo__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_storeName this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_getStoreName_0 i64 -> i64
fn TransformInfo__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_storeName this)
# jsig TransformInfo__m_setObject_1__pO__xAny i64 i64 -> i64
fn TransformInfo__m_setObject_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (TransformInfo__uset_anyType this (deref l_anyType))
    return 0:i64
# jsig TransformInfo__m_setObjectFile_1__pS i64 i64 -> i64
fn TransformInfo__m_setObjectFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_objectFileName this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setTemplate_1__pS i64 i64 -> i64
fn TransformInfo__m_setTemplate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_template this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setTemplateFile_1__pS i64 i64 -> i64
fn TransformInfo__m_setTemplateFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_templateFileName this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setObjectConfigFileName_1__pS i64 i64 -> i64
fn TransformInfo__m_setObjectConfigFileName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_objectConfigFileName this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setObjectConfigFile_1__pS i64 i64 -> i64
fn TransformInfo__m_setObjectConfigFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_objectConfigFileName this (deref l_value))
    (jm_setObjectConfigInterface_1__hU this (jm_getInstance_3__hOOO (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (TransformInfo__uget_abeClientInformation this) this (jm_getObjectConfigFilePath_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfo__m_setObjectConfig_1__pS i64 i64 -> i64
fn TransformInfo__m_setObjectConfig_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObjectConfigInterface_1__hU this (jm_getInstance_3__hOOO (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (TransformInfo__uget_abeClientInformation this) this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfo__m_setDataFile_1__pS i64 i64 -> i64
fn TransformInfo__m_setDataFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_dataFileName this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_setData_1__pS i64 i64 -> i64
fn TransformInfo__m_setData_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfo__uset_data this (deref l_value))
    return 0:i64
# jsig TransformInfo__m_getName_0 i64 -> i64
fn TransformInfo__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_name this)
# jsig TransformInfo__m_getObject_0 i64 -> i64
fn TransformInfo__m_getObject_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_anyType this)
# jsig TransformInfo__m_getObjectFile_0 i64 -> i64
fn TransformInfo__m_getObjectFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_objectFileName this)
# jsig TransformInfo__m_getTemplate_0 i64 -> i64
fn TransformInfo__m_getTemplate_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_template this)
# jsig TransformInfo__m_getTemplateFile_0 i64 -> i64
fn TransformInfo__m_getTemplateFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_templateFileName this)
# jsig TransformInfo__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfo__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbFilePath__new_1 (jm_getTemplateFile_0 this))
# jsig TransformInfo__m_getObjectConfigFilePath_0 i64 -> i64
fn TransformInfo__m_getObjectConfigFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbFilePath__new_1 (jm_getObjectConfigFile_0 this))
# jsig TransformInfo__m_getDataFilePath_0 i64 -> i64
fn TransformInfo__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbFilePath__new_1 (jm_getDataFile_0 this))
# jsig TransformInfo__m_getObjectConfigFile_0 i64 -> i64
fn TransformInfo__m_getObjectConfigFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_objectConfigFileName this)
# jsig TransformInfo__m_getData_0 i64 -> i64
fn TransformInfo__m_getData_0 (this)
    returning i64
    let this = (jI this)
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataFileString : i64 = (jm_getDataFile_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_dataFileString))))
        loop ()
            local l_fileData : i64 = (jm_get_1__hO (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoDataData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoDataData__s_getInstance_0))) (jm_getDataFilePath_0 this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (TransformInfo__uget_data this))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "Data File overriding existing data: ") (jr_strOf (jm_getDataFilePath_0 this))) this (jr_str "getData()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            (TransformInfo__uset_data this (deref l_fileData))
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (TransformInfo__uget_logUtil this) (jr_concat (jr_str "Could Not Load Data from: ") (jr_strOf (jm_getDataFile_0 this))) this (jr_str "getData()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    loop ()
        if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (TransformInfo__uget_data this))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_concat (jr_str "Data: ") (XmlDocumentHelper__s_toString_1__hU (DomDocumentHelper__s_create_1__hS (TransformInfo__uget_data this)))) this (jr_str "getData()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (TransformInfo__uget_name this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AEmpty Data For: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_dataFileString))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0APath: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toFileSystemString_0 (jm_getDataFilePath_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getData()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfo__uget_logUtil this) (jr_concat (jr_str "Could Not Preview Data: ") (TransformInfo__uget_data this)) this (jr_str "getData()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TransformInfo__uget_data this)
# jsig TransformInfo__m_getDataDocument_0 i64 -> i64
fn TransformInfo__m_getDataDocument_0 (this)
    returning i64
    let this = (jI this)
    local l_localData : i64 = (jm_getData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_localData)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfo__uget_logUtil this) (jr_str "No Data So Creating New Document") this (jr_str "getDataDocument()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (DomDocumentHelper__s_create_0)
    else
        local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_localData))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_document)
# jsig TransformInfo__m_getDataFile_0 i64 -> i64
fn TransformInfo__m_getDataFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_dataFileName this)
# jsig TransformInfo__m_toHashMap_0 i64 -> i64
fn TransformInfo__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (deref l_transformInfoData)) (TransformInfo__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (TransformInfo__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_OBJECTFILENAME (deref l_transformInfoData)) (TransformInfo__uget_objectFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_OBJECT (deref l_transformInfoData)) (TransformInfo__uget_anyType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData)) (jm_getObjectConfigFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData)) (Encoder__s_encode_1__hU (jm_getBytes_0 (jm_toString_0 (jm_getObjectConfigInterface_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TEMPLATEFILENAME (deref l_transformInfoData)) (TransformInfo__uget_templateFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TEMPLATE (deref l_transformInfoData)) (TransformInfo__uget_template this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DATAFILENAME (deref l_transformInfoData)) (TransformInfo__uget_dataFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DATA (deref l_transformInfoData)) (Encoder__s_encode_1__hU (jm_getBytes_0 (TransformInfo__uget_data this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig TransformInfo__m_toVector_0 i64 -> i64
fn TransformInfo__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_objectFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_vector) (TransformInfo__uget_anyType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_vector) (jm_getObjectConfigFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (Encoder__s_encode_1__hU (jm_getBytes_0 (jm_toString_0 (jm_getObjectConfigInterface_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_templateFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_template this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (TransformInfo__uget_dataFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (Encoder__s_encode_1__hU (jm_getBytes_0 (TransformInfo__uget_data this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig TransformInfo__m_getKey_0 i64 -> i64
fn TransformInfo__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig TransformInfo__m_setChild_0 i64 -> i64
fn TransformInfo__m_setChild_0 (this)
    returning i64
    let this = (jI this)
    (TransformInfo__uset_isChild this 1:i64)
    return 0:i64
# jsig TransformInfo__m_isChild_0 i64 -> i64
fn TransformInfo__m_isChild_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_isChild this)
# jsig TransformInfo__m_getObjectConfigInterface_0 i64 -> i64
fn TransformInfo__m_getObjectConfigInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfo__uget_objectConfigInterface this)
# jsig TransformInfo__m_setObjectConfigInterface_1__pO__xTransformInfoObjectConfigInterface i64 i64 -> i64
fn TransformInfo__m_setObjectConfigInterface_1__pO__xTransformInfoObjectConfigInterface (this p_objectConfigInterface)
    returning i64
    let this = (jI this)
    let p_objectConfigInterface = (jI p_objectConfigInterface)
    local l_objectConfigInterface : i64 = p_objectConfigInterface
    (TransformInfo__uset_objectConfigInterface this (deref l_objectConfigInterface))
    return 0:i64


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
# jpackage tags.transform.info
# jclass TransformInfoTag extends ModifyTag
# jfield TransformInfoTag logUtil name storeName objectFile anyType objectConfigFile objectConfig templateFile template dataFile data type
global TransformInfoTag__sinit = 0:i64
# jsig TransformInfoTag__clinit -> i64
fn TransformInfoTag__clinit ()
    returning i64
    if ((deref TransformInfoTag__sinit) != 0:i64)
        return 0:i64
    TransformInfoTag__sinit = 1:i64
    (ModifyTag__clinit)
    return 0:i64
# jsig TransformInfoTag__initFields i64 -> i64
fn TransformInfoTag__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__init_0 i64 -> i64
fn TransformInfoTag__init_0 (this)
    returning i64
    let this = (jI this)
    (ModifyTag__init_1 this (TransformInfoRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoTag__initFields this)
    return 0:i64
# jsig TransformInfoTag__new_0 -> i64
fn TransformInfoTag__new_0 ()
    returning i64
    (TransformInfoTag__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoTag) (deref jsize_TransformInfoTag))
    (TransformInfoTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoTag__init_1 i64 i64 -> i64
fn TransformInfoTag__init_1 (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (ModifyTag__init_1 this (deref l_tagHelperFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoTag__initFields this)
    return 0:i64
# jsig TransformInfoTag__new_1 i64 -> i64
fn TransformInfoTag__new_1 (p_tagHelperFactoryInterface)
    returning i64
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    (TransformInfoTag__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoTag) (deref jsize_TransformInfoTag))
    (TransformInfoTag__init_1 (deref this) p_tagHelperFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoTag__m_setName_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_name this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setStoreName_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_storeName this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (TransformInfoTag__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setObjectFile_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setObjectFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_objectFile this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_OBJECTFILENAME (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_objectFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setObject_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setObject_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_anyType this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_OBJECT (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_anyType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setTemplateFile_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setTemplateFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_templateFile this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_TEMPLATEFILENAME (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_templateFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setTemplate_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setTemplate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_template this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_TEMPLATE (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_template this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setDataFile_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setDataFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_dataFile this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_DATAFILENAME (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_dataFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setData_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setData_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_data this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_DATA (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_data this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setObjectConfigFile_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setObjectConfigFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_objectConfigFile this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_OBJECTCONFIGFILENAME (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_objectConfigFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setObjectConfig_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setObjectConfig_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_objectConfig this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_OBJECTCONFIG (TransformInfoData__s_getInstance_0)) (TransformInfoTag__uget_objectConfig this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTag__m_setType_1__pS i64 i64 -> i64
fn TransformInfoTag__m_setType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoTag__uset_type this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (OutputTypeData__s_getInstance_0)) (TransformInfoTag__uget_type this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoTag__uget_logUtil this) (jr_concat (jr_str "TransformInfoTag type set: ") (TransformInfoTag__uget_type this)) this (jr_str "setType"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoTag__m_getName_0 i64 -> i64
fn TransformInfoTag__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoTag__uget_name this)
# jsig TransformInfoTag__m_getObjectFile_0 i64 -> i64
fn TransformInfoTag__m_getObjectFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoTag__uget_objectFile this)
# jsig TransformInfoTag__m_doStartTag_0 i64 -> i64
fn TransformInfoTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (ModifyTag__m_doStartTag_0 this)


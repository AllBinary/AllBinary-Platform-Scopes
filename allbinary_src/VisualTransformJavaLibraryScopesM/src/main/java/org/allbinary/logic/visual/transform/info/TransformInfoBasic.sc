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
# jclass TransformInfoBasic extends AbContext implements TransformInfoHttpInterface
# jfield TransformInfoBasic storeFrontInterface
global TransformInfoBasic__sinit = 0:i64
# jsig TransformInfoBasic__clinit -> i64
fn TransformInfoBasic__clinit ()
    returning i64
    if ((deref TransformInfoBasic__sinit) != 0:i64)
        return 0:i64
    TransformInfoBasic__sinit = 1:i64
    (AbContext__clinit)
    return 0:i64
# jsig TransformInfoBasic__initFields i64 -> i64
fn TransformInfoBasic__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoBasic__init_3 (this p_storeFrontInterface p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (AbContext__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoBasic__initFields this)
    (TransformInfoBasic__uset_storeFrontInterface this (deref l_storeFrontInterface))
    return 0:i64
# jsig TransformInfoBasic__new_3 i64 i64 i64 -> i64
fn TransformInfoBasic__new_3 (p_storeFrontInterface p_propertiesHashMap p_pageContext)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoBasic__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoBasic) (deref jsize_TransformInfoBasic))
    (TransformInfoBasic__init_3 (deref this) p_storeFrontInterface p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoBasic__m_getStoreName_0 i64 -> i64
fn TransformInfoBasic__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 (TransformInfoBasic__uget_storeFrontInterface this))
# jsig TransformInfoBasic__m_log_0 i64 -> i64
fn TransformInfoBasic__m_log_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NOT_IMPLEMENTED (TransformInfoBasic__uget_commonStrings this))
# jsig TransformInfoBasic__m_override_1__pO__xHashMap i64 i64 -> i64
fn TransformInfoBasic__m_override_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    return 0:i64
# jsig TransformInfoBasic__m_getName_0 i64 -> i64
fn TransformInfoBasic__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getObjectFile_0 i64 -> i64
fn TransformInfoBasic__m_getObjectFile_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getObject_0 i64 -> i64
fn TransformInfoBasic__m_getObject_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getObjectConfigInterface_0 i64 -> i64
fn TransformInfoBasic__m_getObjectConfigInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_setObjectConfigInterface_1__pO__xTransformInfoObjectConfigInterface i64 i64 -> i64
fn TransformInfoBasic__m_setObjectConfigInterface_1__pO__xTransformInfoObjectConfigInterface (this p_transformInfoObjectConfigInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoObjectConfigInterface = (jI p_transformInfoObjectConfigInterface)
    local l_transformInfoObjectConfigInterface : i64 = p_transformInfoObjectConfigInterface
    return 0:i64
# jsig TransformInfoBasic__m_getTemplateFilePath_0 i64 -> i64
fn TransformInfoBasic__m_getTemplateFilePath_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getTemplateFile_0 i64 -> i64
fn TransformInfoBasic__m_getTemplateFile_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getTemplate_0 i64 -> i64
fn TransformInfoBasic__m_getTemplate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getDataFilePath_0 i64 -> i64
fn TransformInfoBasic__m_getDataFilePath_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getDataFile_0 i64 -> i64
fn TransformInfoBasic__m_getDataFile_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getDataDocument_0 i64 -> i64
fn TransformInfoBasic__m_getDataDocument_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (TransformInfoBasic__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoBasic__m_setName_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setStoreName_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setObjectFile_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setObjectFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setObject_1__pO__xAny i64 i64 -> i64
fn TransformInfoBasic__m_setObject_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64
# jsig TransformInfoBasic__m_setObjectConfigFile_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setObjectConfigFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setTemplateFile_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setTemplateFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setTemplate_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setTemplate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setDataFile_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setDataFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setData_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setData_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig TransformInfoBasic__m_setChild_0 i64 -> i64
fn TransformInfoBasic__m_setChild_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_isChild_0 i64 -> i64
fn TransformInfoBasic__m_isChild_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig TransformInfoBasic__m_getImportUriPath_0 i64 -> i64
fn TransformInfoBasic__m_getImportUriPath_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_setImportUriPath_1__pS i64 i64 -> i64
fn TransformInfoBasic__m_setImportUriPath_1__pS (this p_importUriPath)
    returning i64
    let this = (jI this)
    let p_importUriPath = (jI p_importUriPath)
    local l_importUriPath : i64 = p_importUriPath
    return 0:i64
# jsig TransformInfoBasic__m_getKey_0 i64 -> i64
fn TransformInfoBasic__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_toVector_0 i64 -> i64
fn TransformInfoBasic__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_toHashMap_0 i64 -> i64
fn TransformInfoBasic__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoBasic__m_getWeblisketSession_0 i64 -> i64
fn TransformInfoBasic__m_getWeblisketSession_0 (this)
    returning i64
    let this = (jI this)
    return (AbContext__m_getWeblisketSession_0 this)
# jsig TransformInfoBasic__m_getPageContext_0 i64 -> i64
fn TransformInfoBasic__m_getPageContext_0 (this)
    returning i64
    let this = (jI this)
    return (AbContext__m_getPageContext_0 this)
# jsig TransformInfoBasic__m_getPropertiesHashMap_0 i64 -> i64
fn TransformInfoBasic__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (AbContext__m_getPropertiesHashMap_0 this)


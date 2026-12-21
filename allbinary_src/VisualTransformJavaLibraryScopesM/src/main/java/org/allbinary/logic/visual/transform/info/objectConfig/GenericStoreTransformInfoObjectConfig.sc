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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig
# jclass GenericStoreTransformInfoObjectConfig extends TransformInfoObjectConfig
# jfield GenericStoreTransformInfoObjectConfig logUtil abeClientInformation
global GenericStoreTransformInfoObjectConfig__sinit = 0:i64
# jsig GenericStoreTransformInfoObjectConfig__clinit -> i64
fn GenericStoreTransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref GenericStoreTransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    GenericStoreTransformInfoObjectConfig__sinit = 1:i64
    (TransformInfoObjectConfig__clinit)
    return 0:i64
# jsig GenericStoreTransformInfoObjectConfig__initFields i64 -> i64
fn GenericStoreTransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    (GenericStoreTransformInfoObjectConfig__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericStoreTransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__init_2 (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoObjectConfig__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericStoreTransformInfoObjectConfig__initFields this)
    (GenericStoreTransformInfoObjectConfig__uset_abeClientInformation this (deref l_abeClientInformation))
    return 0:i64
# jsig GenericStoreTransformInfoObjectConfig__new_2 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__new_2 (p_abeClientInformation p_transformInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (GenericStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_GenericStoreTransformInfoObjectConfig) (deref jsize_GenericStoreTransformInfoObjectConfig))
    (GenericStoreTransformInfoObjectConfig__init_2 (deref this) p_abeClientInformation p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericStoreTransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__init_3 (this p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (TransformInfoObjectConfig__init_2 this (deref l_transformInfoInterface) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericStoreTransformInfoObjectConfig__initFields this)
    (GenericStoreTransformInfoObjectConfig__uset_abeClientInformation this (deref l_abeClientInformation))
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericStoreTransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__new_3 (p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (GenericStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_GenericStoreTransformInfoObjectConfig) (deref jsize_GenericStoreTransformInfoObjectConfig))
    (GenericStoreTransformInfoObjectConfig__init_3 (deref this) p_abeClientInformation p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericStoreTransformInfoObjectConfig__init_4 i64 i64 i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__init_4 (this p_abeClientInformation p_transformInfoInterface p_name p_type)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    (TransformInfoObjectConfig__init_3 this (deref l_transformInfoInterface) (deref l_name) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericStoreTransformInfoObjectConfig__initFields this)
    (GenericStoreTransformInfoObjectConfig__uset_abeClientInformation this (deref l_abeClientInformation))
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericStoreTransformInfoObjectConfig__new_4 i64 i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__new_4 (p_abeClientInformation p_transformInfoInterface p_name p_type)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (GenericStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_GenericStoreTransformInfoObjectConfig) (deref jsize_GenericStoreTransformInfoObjectConfig))
    (GenericStoreTransformInfoObjectConfig__init_4 (deref this) p_abeClientInformation p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericStoreTransformInfoObjectConfig__m_generate_1__pO__xDocument i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__m_generate_1__pO__xDocument (this p_objectConfigDocument)
    returning i64
    let this = (jI this)
    let p_objectConfigDocument = (jI p_objectConfigDocument)
    local l_objectConfigDocument : i64 = p_objectConfigDocument
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfo: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getTransformInfoInterface_0 this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getTransformInfoInterface_0 this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "No Owner!?#@"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_putF_3__hSOS (GenericStoreTransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "generate()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoHttpStoreInterface : i64 = (jm_getTransformInfoInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigDocumentString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_objectConfigDocument))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_replaceHashMap : i64 = (jm_createReplaceHashMap_2__hOS__xTransformInfoHttp_String this (deref l_transformInfoHttpStoreInterface) (deref l_objectConfigDocumentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_generate_2__hSO__xString_HashMap this (deref l_objectConfigDocumentString) (deref l_replaceHashMap))
# jsig GenericStoreTransformInfoObjectConfig__m_createReplaceHashMap_2__pOS__xTransformInfoHttp_String i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__m_createReplaceHashMap_2__pOS__xTransformInfoHttp_String (this p_transformInfoHttpStoreInterface p_objectConfigDocumentString)
    returning i64
    let this = (jI this)
    let p_transformInfoHttpStoreInterface = (jI p_transformInfoHttpStoreInterface)
    let p_objectConfigDocumentString = (jI p_objectConfigDocumentString)
    local l_transformInfoHttpStoreInterface : i64 = p_transformInfoHttpStoreInterface
    local l_objectConfigDocumentString : i64 = p_objectConfigDocumentString
    local l_storeName : i64 = (jm_getStoreName_0 (deref l_transformInfoHttpStoreInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_2__hOS__xTransformInfoHttp_String this (deref l_transformInfoHttpStoreInterface) (deref l_objectConfigDocumentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformInfoObjectConfigData : i64 = (TransformInfoObjectConfigData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_concat (jgetf_VARKEY (deref l_transformInfoObjectConfigData)) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pageName : i64 = (jm_getPageNameHack_2__hSS (TransformTemplateCustomizerUtil__s_getInstance_0) (jm_getName_0 (jm_getTransformInfoInterface_0 this)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_concat (jgetf_VARKEY (deref l_transformInfoObjectConfigData)) (jgetf_PARTIAL (TransformInfoData__s_getInstance_0))) (deref l_pageName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig GenericStoreTransformInfoObjectConfig__m_createHashMap_2__pOS__xTransformInfoHttp_String i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__m_createHashMap_2__pOS__xTransformInfoHttp_String (this p_transformInfoHttpStoreInterface p_objectConfigDocumentString)
    returning i64
    let this = (jI this)
    let p_transformInfoHttpStoreInterface = (jI p_transformInfoHttpStoreInterface)
    let p_objectConfigDocumentString = (jI p_objectConfigDocumentString)
    local l_transformInfoHttpStoreInterface : i64 = p_transformInfoHttpStoreInterface
    local l_objectConfigDocumentString : i64 = p_objectConfigDocumentString
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_getStoreName_0 (deref l_transformInfoHttpStoreInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertiesHashMap : i64 = (jm_getPropertiesHashMap_0 (deref l_transformInfoHttpStoreInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_templateNameOverride : i64 = (jm_getNonNull_1__hO__xString (StringUtil__s_getInstance_0) (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_PARTIAL (TransformInfoData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (GenericStoreTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "TemplateNameOverride: ") (deref l_templateNameOverride)) this (jr_str "generate()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_templateNameStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_templateNameStringBuffer) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_templateNameStringBuffer) (deref l_templateNameOverride))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_templateNameStringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_templateNameStringBuffer) (RootTransformInfoData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_templateNameKey : i64 = (jr_concat (jgetf_VARKEY (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_OWNER (TransformInfoData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_indexOf_1__hS (deref l_objectConfigDocumentString) (deref l_templateNameKey)) != -1:i64)))
        local l_templateInterface : i64 = (jm_getInstance_4__hOSUU (TransformTemplateFactory__s_getInstance_0) (GenericStoreTransformInfoObjectConfig__uget_abeClientInformation this) (jm_toString_0 (deref l_templateNameStringBuffer)) (jm_getPropertiesHashMap_0 (deref l_transformInfoHttpStoreInterface)) (jm_getPageContext_0 (deref l_transformInfoHttpStoreInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_selectedTemplate : i64 = (jm_getName_0 (deref l_templateInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_hashMap) (deref l_templateNameKey) (deref l_selectedTemplate))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashMap)
# jsig GenericStoreTransformInfoObjectConfig__m_generate_2__pSO__xString_HashMap i64 i64 i64 -> i64
fn GenericStoreTransformInfoObjectConfig__m_generate_2__pSO__xString_HashMap (this p_objectConfigDocumentString p_hashMap)
    returning i64
    let this = (jI this)
    let p_objectConfigDocumentString = (jI p_objectConfigDocumentString)
    let p_hashMap = (jI p_hashMap)
    local l_objectConfigDocumentString : i64 = p_objectConfigDocumentString
    local l_hashMap : i64 = p_hashMap
    local l_replace : i64 = (Replace__new_1 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newObjectConfigDocument : i64 = (DomDocumentHelper__s_create_1__hS (jm_all_1__hS (deref l_replace) (deref l_objectConfigDocumentString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (GenericStoreTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Final ObjectConfig: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_newObjectConfigDocument))) this (jr_str "generate()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_newObjectConfigDocument)


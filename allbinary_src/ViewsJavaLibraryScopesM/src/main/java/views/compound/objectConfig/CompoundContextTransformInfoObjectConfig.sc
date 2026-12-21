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
# jpackage views.compound.objectConfig
# jclass CompoundContextTransformInfoObjectConfig extends GenericStoreTransformInfoObjectConfig
# jfield CompoundContextTransformInfoObjectConfig logUtil
global CompoundContextTransformInfoObjectConfig__sinit = 0:i64
# jsig CompoundContextTransformInfoObjectConfig__clinit -> i64
fn CompoundContextTransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref CompoundContextTransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    CompoundContextTransformInfoObjectConfig__sinit = 1:i64
    (GenericStoreTransformInfoObjectConfig__clinit)
    return 0:i64
# jsig CompoundContextTransformInfoObjectConfig__initFields i64 -> i64
fn CompoundContextTransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    (CompoundContextTransformInfoObjectConfig__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundContextTransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__init_2 (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (GenericStoreTransformInfoObjectConfig__init_2 this (deref l_abeClientInformation) (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundContextTransformInfoObjectConfig__initFields this)
    return 0:i64
# jsig CompoundContextTransformInfoObjectConfig__new_2 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__new_2 (p_abeClientInformation p_transformInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CompoundContextTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_CompoundContextTransformInfoObjectConfig) (deref jsize_CompoundContextTransformInfoObjectConfig))
    (CompoundContextTransformInfoObjectConfig__init_2 (deref this) p_abeClientInformation p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundContextTransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__init_3 (this p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (GenericStoreTransformInfoObjectConfig__init_3 this (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundContextTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hU this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundContextTransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__new_3 (p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (CompoundContextTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_CompoundContextTransformInfoObjectConfig) (deref jsize_CompoundContextTransformInfoObjectConfig))
    (CompoundContextTransformInfoObjectConfig__init_3 (deref this) p_abeClientInformation p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundContextTransformInfoObjectConfig__init_4 i64 i64 i64 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__init_4 (this p_abeClientInformation p_transformInfoInterface p_name p_type)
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
    (GenericStoreTransformInfoObjectConfig__init_4 this (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_name) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundContextTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hU this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundContextTransformInfoObjectConfig__new_4 i64 i64 i64 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__new_4 (p_abeClientInformation p_transformInfoInterface p_name p_type)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (CompoundContextTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_CompoundContextTransformInfoObjectConfig) (deref jsize_CompoundContextTransformInfoObjectConfig))
    (CompoundContextTransformInfoObjectConfig__init_4 (deref this) p_abeClientInformation p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundContextTransformInfoObjectConfig__m_get_0 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__m_get_0 (this)
    returning i64
    let this = (jI this)
    local l_storeName : i64 = (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_templateNameOverride : i64 = (jm_getNonNull_1__hO__xString (StringUtil__s_getInstance_0) (jm_get_1__hS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_PARTIAL (TransformInfoData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_templateNameOverride))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (RootTransformInfoData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rootComponentInterface : i64 = (jm_getInstance_3__hUSU (TransformFactory__s_getInstance_0) (CompoundContextTransformInfoObjectConfig__uget_abeClientInformation this) (jm_toString_0 (deref l_stringBuffer)) (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewVector : i64 = (jm_getTransformDomNodes_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CompoundContextTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Root View Called with: ") (jr_strOfLong (jm_size_0 (deref l_viewVector)))) this (jr_str "get(transformInfoInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_rootView : i64 = (jm_view_0 (deref l_rootComponentInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_startXMLHeader : i64 = (jr_str "<xsl:text disable-output-escaping=\"yes\" ><![CDATA[")
    local l_endXMLHeader : i64 = (jr_str "]]></xsl:text>")
    local l_size : i64 = (jm_size_0 (deref l_viewVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75101 : bool = true
    loop ()
        if (not (deref jfirst_N75101))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75101 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_objectConfigTransformInfoDomNode : i64 = (jm_get_1__hI (deref l_viewVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_templateKey : i64 = (jm_getReplaceKey_0 (deref l_objectConfigTransformInfoDomNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_componentInterface : i64 = (jm_getInstance_3__hUSU (TransformFactory__s_getInstance_0) (CompoundContextTransformInfoObjectConfig__uget_abeClientInformation this) (jm_getName_0 (jm_getTransformInfoInterface_0 (deref l_objectConfigTransformInfoDomNode))) (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_replacementViewString : i64 = (jm_view_0 (deref l_componentInterface))
        if ((deref jexc) != 0:i64)
            break;
        l_replacementViewString = (DocumentToNode__s_convertDocumentToNodeString_1__hS (deref l_replacementViewString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_startXMLHeader))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_replacementViewString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_endXMLHeader))
        if ((deref jexc) != 0:i64)
            break;
        local l_templateValue : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Replacing: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_templateKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " with "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_templateValue))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (CompoundContextTransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "get()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_replace : i64 = (Replace__new_2 (deref l_templateKey) (deref l_templateValue))
        if ((deref jexc) != 0:i64)
            break;
        l_rootView = (jm_all_1__hS (deref l_replace) (deref l_rootView))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CompoundContextTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "End: Result of a compound view: ") (deref l_rootView)) this (jr_str "get()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_rootView)
# jsig CompoundContextTransformInfoObjectConfig__m_createInputStream_0 i64 -> i64
fn CompoundContextTransformInfoObjectConfig__m_createInputStream_0 (this)
    returning i64
    let this = (jI this)
    local l_completeTemplateViewBytes : i64 = (jm_getBytes_0 (jm_get_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bais : i64 = (ByteArrayInputStream__new_1 (deref l_completeTemplateViewBytes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CompoundContextTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Template: ") (jm_toString_0 (jr_newString1 (deref l_completeTemplateViewBytes)))) this (jr_str "createInputStream()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_bais)


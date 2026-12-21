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
# jpackage views.business.context.modules.storefront.customizer.template
# jclass InsertCustomizerValidationView extends HttpStoreComponentView implements ValidationComponentInterface
# jfield InsertCustomizerValidationView logUtil viewName
global InsertCustomizerValidationView__sinit = 0:i64
# jsig InsertCustomizerValidationView__clinit -> i64
fn InsertCustomizerValidationView__clinit ()
    returning i64
    if ((deref InsertCustomizerValidationView__sinit) != 0:i64)
        return 0:i64
    InsertCustomizerValidationView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig InsertCustomizerValidationView__initFields i64 -> i64
fn InsertCustomizerValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (InsertCustomizerValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertCustomizerValidationView__init_1 i64 i64 -> i64
fn InsertCustomizerValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertCustomizerValidationView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (InsertCustomizerValidationView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_requestHashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertCustomizerValidationView__uset_viewName this (jm_get_1__hS (deref l_requestHashMap) (jgetf_NAME (TransformInfoData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertCustomizerValidationView__new_1 i64 -> i64
fn InsertCustomizerValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (InsertCustomizerValidationView__clinit)
    local this : i64 = (jnew (deref jcid_InsertCustomizerValidationView) (deref jsize_InsertCustomizerValidationView))
    (InsertCustomizerValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InsertCustomizerValidationView__m_isValid_0 i64 -> i64
fn InsertCustomizerValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jr_str "Started Validation") this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_isValid : i64 = 1:i64
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (InsertCustomizerValidationView__uget_viewName this)))
            l_isValid = 0:i64
            _;
        else
            local l_objectConfig : i64 = (NoTemplateTransformInfoObjectConfig__new_2 (jm_getTransformInfoInterface_0 this) (jm_toXmlDoc_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this))))
            if ((deref jexc) != 0:i64)
                break;
            local l_componentVector : i64 = (jm_getGroupTransforms_0 (deref l_objectConfig))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_componentVector))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Pointing "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_componentVector)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Components"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_index : i64 = 0:i64
            local jfirst_N74795 : bool = true
            loop ()
                if (not (deref jfirst_N74795))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N74795 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_transformInfo : i64 = (jm_get_1__hI (deref l_componentVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                local l_transformInfoName : i64 = (jm_getName_0 (deref l_transformInfo))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jr_concat (jr_str "Setting Template Component with ViewName: ") (deref l_transformInfoName)) this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                local l_componentInterface : i64 = (jm_getInstance_3__hUSO (TransformFactory__s_getInstance_0) (InsertCustomizerValidationView__uget_abeClientInformation this) (deref l_transformInfoName) (jm_getTransformInfoInterface_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_templateViewObjectConfig : i64 = (InsertTemplateCustomizerTransformInfoObjectConfig__new_2 (jm_getTransformInfoInterface_0 (deref l_componentInterface)) (jm_toXmlDoc_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 (deref l_componentInterface)))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_storeName : i64 = (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_endIndex : i64 = (ji ((jm_indexOf_1__hS (InsertCustomizerValidationView__uget_viewName this) (deref l_storeName)) + (jm_length_0 (deref l_storeName))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_storePrepend : i64 = (jm_substring_2__hII (InsertCustomizerValidationView__uget_viewName this) 0:i64 (deref l_endIndex))
                if ((deref jexc) != 0:i64)
                    break;
                local l_viewNamePostfix : i64 = (jm_substring_2__hII (InsertCustomizerValidationView__uget_viewName this) (deref l_endIndex) (jm_length_0 (InsertCustomizerValidationView__uget_viewName this)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_newViewNameStringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_newViewNameStringBuffer) (deref l_storePrepend))
                if ((deref jexc) != 0:i64)
                    break;
                local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                local l_transformInfosData : i64 = (TransformInfosData__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_indexOf_1__hS (deref l_transformInfoName) (jgetf_SMALL_PREVIEW (deref l_transformInfosData))) >= 0:i64)))
                    (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_SPACE (deref l_commonSeps)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_SMALL_PREVIEW (deref l_transformInfosData)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_indexOf_1__hS (deref l_transformInfoName) (jgetf_PREVIEW (deref l_transformInfosData))) >= 0:i64)))
                        (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_SPACE (deref l_commonSeps)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_PREVIEW (deref l_transformInfosData)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_SPACE (deref l_commonSeps)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_newViewNameStringBuffer) (deref l_viewNamePostfix))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_indexOf_1__hS (deref l_transformInfoName) (GeneratorTransformInfoData__sget_NAME)) >= 0:i64)))
                    (jm_append_1__hS (deref l_newViewNameStringBuffer) (jgetf_SPACE (deref l_commonSeps)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_newViewNameStringBuffer) (GeneratorTransformInfoData__sget_NAME))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                local l_newViewName : i64 = (jm_toString_0 (deref l_newViewNameStringBuffer))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Template Component: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_transformInfoName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A Now Pointing To View Name: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_newViewName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_set_1__hS (deref l_templateViewObjectConfig) (deref l_newViewName))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Template Component: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_transformInfoName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A with ObjectConfig: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_templateViewObjectConfig)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (InsertCustomizerValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_setObjectConfigInterface_1__hO__xInsertTemplateCustomizerTransformInfoObjectConfig (jm_getTransformInfoInterface_0 (deref l_componentInterface)) (deref l_templateViewObjectConfig))
                if ((deref jexc) != 0:i64)
                    break;
                local l_updatedTransformInfoHashMap : i64 = (jm_toHashMap_0 (jm_getTransformInfoInterface_0 (deref l_componentInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_update_1__hO__xHashMap (TransformInfoEntityBuilder__s_getInstance_0) (deref l_updatedTransformInfoHashMap))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InsertCustomizerValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (InsertCustomizerValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertCustomizerValidationView__m_validationInfo_0 i64 -> i64
fn InsertCustomizerValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error: Template Name Is Empty."))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InsertCustomizerValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertCustomizerValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn InsertCustomizerValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InsertCustomizerValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn InsertCustomizerValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig InsertCustomizerValidationView__m_view_0 i64 -> i64
fn InsertCustomizerValidationView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig InsertCustomizerValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn InsertCustomizerValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)


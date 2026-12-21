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
# jpackage views.business.context.modules.storefront.customizer.generic.page
# jclass PageValidationView extends PageView implements ValidationComponentInterface
# jfield PageValidationView logUtil
global PageValidationView__sinit = 0:i64
# jsig PageValidationView__clinit -> i64
fn PageValidationView__clinit ()
    returning i64
    if ((deref PageValidationView__sinit) != 0:i64)
        return 0:i64
    PageValidationView__sinit = 1:i64
    (PageView__clinit)
    return 0:i64
# jsig PageValidationView__initFields i64 -> i64
fn PageValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (PageValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PageValidationView__init_1 i64 i64 -> i64
fn PageValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (PageView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PageValidationView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "PageViewValidation()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PageValidationView__new_1 i64 -> i64
fn PageValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (PageValidationView__clinit)
    local this : i64 = (jnew (deref jcid_PageValidationView) (deref jsize_PageValidationView))
    (PageValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PageValidationView__m_isValid_0 i64 -> i64
fn PageValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jgetf_START (PageValidationView__uget_commonStrings this)) this (jgetf_IS_VALID (PageValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_pageObjectConfigInterface : i64 = (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_allViewsToBeModifiedVector : i64 = (jm_getGroupTransforms_0 (deref l_pageObjectConfigInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jr_concat (jr_str "Views To Be Modified: ") (jr_strOfLong (jm_size_0 (deref l_allViewsToBeModifiedVector)))) this (jr_str "get(transformInfoInterface)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_size : i64 = (jm_size_0 (deref l_allViewsToBeModifiedVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N77062 : bool = true
        loop ()
            if (not (deref jfirst_N77062))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77062 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_transformInfoInterface : i64 = (jm_get_1__hI (deref l_allViewsToBeModifiedVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_viewNameOfViewToBeModified : i64 = (jm_getName_0 (deref l_transformInfoInterface))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getTransformInfoInterface_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " is modifying view: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_specifiedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewNameOfViewToBeModified) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getTransformInfoInterface_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " is adding data to view: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_title : i64 = (jm_substring_1__hI (jm_getName_0 (deref l_specifiedTransformInfoInterface)) (jm_length_0 (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_title) (jr_str "index")) == 0:i64)))
                (jm_put_2__hSS (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0)) (jr_concat (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)) (jr_str " - Home Page")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_put_2__hSS (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0)) (jr_concat (jr_concat (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)) (jr_str " -")) (deref l_title)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_pageValidation : i64 = (PageValidation__new_1 (deref l_hashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_0 (deref l_pageValidation)) == 0:i64)))
                l_isValid = 0:i64
                _;
            if (jt (jb ((deref l_isValid) == 1:i64)))
                local l_document : i64 = (DomDocumentHelper__s_create_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_document) (jm_toXmlNode_1__hO__xDocument (deref l_pageValidation) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_documentString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " is changing data in "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getDataFilePath_0 (deref l_specifiedTransformInfoInterface))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " to the following data:\x0A"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_documentString))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (PageValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (PageValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_write_2__hOS__xTransformInfoInterface_String (CustomizerUtil__s_getInstance_0) (deref l_specifiedTransformInfoInterface) (deref l_documentString))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PageValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (PageValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PageValidationView__m_validationInfo_0 i64 -> i64
fn PageValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_objectConfig : i64 = (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_allViewsToBeModifiedVector : i64 = (jm_getGroupTransforms_0 (deref l_objectConfig))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_allViewsToBeModifiedVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N79420 : bool = true
        loop ()
            if (not (deref jfirst_N79420))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N79420 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_transformInfoInterface : i64 = (jm_get_1__hI (deref l_allViewsToBeModifiedVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_viewNameOfViewToBeModified : i64 = (jm_getName_0 (deref l_transformInfoInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_specifiedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewNameOfViewToBeModified) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
            if ((deref jexc) != 0:i64)
                break;
            local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_title : i64 = (jm_substring_1__hI (jm_getName_0 (deref l_specifiedTransformInfoInterface)) (jm_length_0 (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_title) (jr_str "index")) == 0:i64)))
                (jm_put_2__hSS (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0)) (jr_concat (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)) (jr_str " - Home Page")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_put_2__hSS (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0)) (jr_concat (jr_concat (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)) (jr_str " -")) (deref l_title)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_pageValidation : i64 = (PageValidation__new_1 (deref l_hashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_0 (deref l_pageValidation)) == 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str "TransformInfo Name for PageValidation:") (jm_getName_0 (deref l_specifiedTransformInfoInterface))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str "PageValidation:") (jr_strOf (deref l_hashMap))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str "PageValidation Info:") (jr_strOf (jm_validationInfo_0 (deref l_pageValidation)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PageValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "An auto generated page name was invalid.")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PageValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn PageValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PageValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn PageValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig PageValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn PageValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PageView__m_getTransformInfoInterface_0 this)


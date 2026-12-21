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
# jpackage views.business.context.modules.storefront.customizer.includes.style.theme
# jclass EditThemeValidationView extends ThemeCustomizerView implements ValidationComponentInterface
# jfield EditThemeValidationView logUtil
global EditThemeValidationView__sinit = 0:i64
# jsig EditThemeValidationView__clinit -> i64
fn EditThemeValidationView__clinit ()
    returning i64
    if ((deref EditThemeValidationView__sinit) != 0:i64)
        return 0:i64
    EditThemeValidationView__sinit = 1:i64
    (ThemeCustomizerView__clinit)
    return 0:i64
# jsig EditThemeValidationView__initFields i64 -> i64
fn EditThemeValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (EditThemeValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EditThemeValidationView__init_1 i64 i64 -> i64
fn EditThemeValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ThemeCustomizerView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditThemeValidationView__initFields this)
    return 0:i64
# jsig EditThemeValidationView__new_1 i64 -> i64
fn EditThemeValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (EditThemeValidationView__clinit)
    local this : i64 = (jnew (deref jcid_EditThemeValidationView) (deref jsize_EditThemeValidationView))
    (EditThemeValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EditThemeValidationView__m_isValid_0 i64 -> i64
fn EditThemeValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        local l_categoryFactoryInterface : i64 = (StoreThemeCategoryFactory__new_1 (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryLoaderInterface : i64 = (CategoryLoaderFactory__s_getInstance_1__hO__xCategoryFactoryInterface (deref l_categoryFactoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_rootStoreThemeCategoryInterface : i64 = (jm_getRootInstance_0 (deref l_categoryFactoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeThemeCategoryInterface : i64 = (jm_getAll_1__hO__xCategoryInterface (deref l_categoryLoaderInterface) (deref l_rootStoreThemeCategoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        (EditThemeValidationView__uset_validationInterface this (StoreThemeCategoryPathValidationView__new_1 (deref l_storeThemeCategoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        l_isValid = (jm_isValid_0 (EditThemeValidationView__uget_validationInterface this))
        if ((deref jexc) != 0:i64)
            break;
        local l_domNodeInterface : i64 = (EditThemeValidationView__uget_validationInterface this)
        local l_document : i64 = (DomDocumentHelper__s_create_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_document) (jm_toXmlNode_1__hO__xDocument (deref l_domNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        local l_documentString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (EditThemeValidationView__uget_logUtil this) (jr_concat (jr_str "Setting Data: ") (deref l_documentString)) this (jgetf_CONSTRUCTOR (EditThemeValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setData_1__hS (jm_getTransformInfoInterface_0 this) (deref l_documentString))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (EditThemeValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (EditThemeValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EditThemeValidationView__m_validationInfo_0 i64 -> i64
fn EditThemeValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (EditThemeValidationView__uget_validationInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (EditThemeValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EditThemeValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn EditThemeValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EditThemeValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn EditThemeValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig EditThemeValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn EditThemeValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ThemeCustomizerView__m_getTransformInfoInterface_0 this)


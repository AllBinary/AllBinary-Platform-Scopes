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
# jclass InsertThemeValidationView extends ThemeCustomizerView implements ValidationComponentInterface
# jfield InsertThemeValidationView logUtil requestHashMap
global InsertThemeValidationView__sinit = 0:i64
# jsig InsertThemeValidationView__clinit -> i64
fn InsertThemeValidationView__clinit ()
    returning i64
    if ((deref InsertThemeValidationView__sinit) != 0:i64)
        return 0:i64
    InsertThemeValidationView__sinit = 1:i64
    (ThemeCustomizerView__clinit)
    return 0:i64
# jsig InsertThemeValidationView__initFields i64 -> i64
fn InsertThemeValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (InsertThemeValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertThemeValidationView__init_1 i64 i64 -> i64
fn InsertThemeValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ThemeCustomizerView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertThemeValidationView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InsertThemeValidationView__uget_logUtil this) (jgetf_CONSTRUCTOR (InsertThemeValidationView__uget_commonStrings this)) this (jr_str "started"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (InsertThemeValidationView__uset_requestHashMap this (jm_toHashMap_0 (NameSpaceRequestParams__new_1 (jm_getPageContext_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InsertThemeValidationView__uget_logUtil this) (jgetf_CONSTRUCTOR (InsertThemeValidationView__uget_commonStrings this)) this (jr_str "begin loading theme"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InsertThemeValidationView__new_1 i64 -> i64
fn InsertThemeValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (InsertThemeValidationView__clinit)
    local this : i64 = (jnew (deref jcid_InsertThemeValidationView) (deref jsize_InsertThemeValidationView))
    (InsertThemeValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InsertThemeValidationView__m_toXmlDoc_0 i64 -> i64
fn InsertThemeValidationView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InsertThemeValidationView__m_isValid_0 i64 -> i64
fn InsertThemeValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InsertThemeValidationView__uget_logUtil this) (jr_str "Started Validation") this (jgetf_IS_VALID (InsertThemeValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_themeValidation : i64 = (ThemeValidation__new_2 (jm_getTransformInfoInterface_0 this) (InsertThemeValidationView__uget_requestHashMap this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (deref l_themeValidation)) == 0:i64)))
            l_isValid = 0:i64
            _;
        (InsertThemeValidationView__uset_validationInterface this (jm_getCssStyleValidation_0 (deref l_themeValidation)))
        if ((deref jexc) != 0:i64)
            break;
        l_isValid = (jm_isValid_0 (InsertThemeValidationView__uget_validationInterface this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_isValid) == 1:i64)))
            (jm_insert_2 (CustomizerUtil__s_getInstance_0) (jm_getTransformInfoInterface_0 this) (jr_strOf (InsertThemeValidationView__uget_validationInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InsertThemeValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (InsertThemeValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertThemeValidationView__m_validationInfo_0 i64 -> i64
fn InsertThemeValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InsertThemeValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertThemeValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn InsertThemeValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InsertThemeValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn InsertThemeValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig InsertThemeValidationView__m_view_0 i64 -> i64
fn InsertThemeValidationView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_generate_2__hUO (StoreCustomizerComponentUtil__s_getInstance_0) (InsertThemeValidationView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this))
# jsig InsertThemeValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn InsertThemeValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ThemeCustomizerView__m_getTransformInfoInterface_0 this)


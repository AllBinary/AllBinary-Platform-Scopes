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
# jpackage views.business.context.modules.storefront.customizer.bodies.generic.title
# jclass NewTitleBodyValidationView extends TitleBodyCustomizerView implements ValidationComponentInterface
# jfield NewTitleBodyValidationView logUtil
global NewTitleBodyValidationView__sinit = 0:i64
# jsig NewTitleBodyValidationView__clinit -> i64
fn NewTitleBodyValidationView__clinit ()
    returning i64
    if ((deref NewTitleBodyValidationView__sinit) != 0:i64)
        return 0:i64
    NewTitleBodyValidationView__sinit = 1:i64
    (TitleBodyCustomizerView__clinit)
    return 0:i64
# jsig NewTitleBodyValidationView__initFields i64 -> i64
fn NewTitleBodyValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (NewTitleBodyValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewTitleBodyValidationView__init_1 i64 i64 -> i64
fn NewTitleBodyValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TitleBodyCustomizerView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewTitleBodyValidationView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NewTitleBodyValidationView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "NewTitleBodyValidationView()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (NewTitleBodyValidationView__uset_titleBody this (TitleBodyValidation__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewTitleBodyValidationView__new_1 i64 -> i64
fn NewTitleBodyValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (NewTitleBodyValidationView__clinit)
    local this : i64 = (jnew (deref jcid_NewTitleBodyValidationView) (deref jsize_NewTitleBodyValidationView))
    (NewTitleBodyValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewTitleBodyValidationView__m_toXmlDoc_0 i64 -> i64
fn NewTitleBodyValidationView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewTitleBodyValidationView__m_isValid_0 i64 -> i64
fn NewTitleBodyValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NewTitleBodyValidationView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (jm_getTransformInfoInterface_0 this))) this (jgetf_IS_VALID (NewTitleBodyValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_insert_2 (CustomizerUtil__s_getInstance_0) (jm_getTransformInfoInterface_0 this) (jr_strOf (NewTitleBodyValidationView__uget_titleBody this)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (NewTitleBodyValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (NewTitleBodyValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewTitleBodyValidationView__m_validationInfo_0 i64 -> i64
fn NewTitleBodyValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (NewTitleBodyValidationView__uget_titleBody this)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (NewTitleBodyValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewTitleBodyValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn NewTitleBodyValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewTitleBodyValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn NewTitleBodyValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig NewTitleBodyValidationView__m_view_0 i64 -> i64
fn NewTitleBodyValidationView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig NewTitleBodyValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn NewTitleBodyValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TitleBodyCustomizerView__m_getTransformInfoInterface_0 this)


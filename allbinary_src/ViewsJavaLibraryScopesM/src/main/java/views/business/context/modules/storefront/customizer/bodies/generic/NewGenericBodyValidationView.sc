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
# jpackage views.business.context.modules.storefront.customizer.bodies.generic
# jclass NewGenericBodyValidationView extends GenericBodyCustomizerView implements ValidationComponentInterface
# jfield NewGenericBodyValidationView logUtil
global NewGenericBodyValidationView__sinit = 0:i64
# jsig NewGenericBodyValidationView__clinit -> i64
fn NewGenericBodyValidationView__clinit ()
    returning i64
    if ((deref NewGenericBodyValidationView__sinit) != 0:i64)
        return 0:i64
    NewGenericBodyValidationView__sinit = 1:i64
    (GenericBodyCustomizerView__clinit)
    return 0:i64
# jsig NewGenericBodyValidationView__initFields i64 -> i64
fn NewGenericBodyValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (NewGenericBodyValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewGenericBodyValidationView__init_1 i64 i64 -> i64
fn NewGenericBodyValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (GenericBodyCustomizerView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewGenericBodyValidationView__initFields this)
    (NewGenericBodyValidationView__uset_body this (GenericBodyValidation__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewGenericBodyValidationView__new_1 i64 -> i64
fn NewGenericBodyValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (NewGenericBodyValidationView__clinit)
    local this : i64 = (jnew (deref jcid_NewGenericBodyValidationView) (deref jsize_NewGenericBodyValidationView))
    (NewGenericBodyValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewGenericBodyValidationView__m_toXmlDoc_0 i64 -> i64
fn NewGenericBodyValidationView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewGenericBodyValidationView__m_isValid_0 i64 -> i64
fn NewGenericBodyValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_insert_2 (CustomizerUtil__s_getInstance_0) (jm_getTransformInfoInterface_0 this) (jr_strOf (NewGenericBodyValidationView__uget_body this)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (NewGenericBodyValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (NewGenericBodyValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewGenericBodyValidationView__m_validationInfo_0 i64 -> i64
fn NewGenericBodyValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (NewGenericBodyValidationView__uget_body this)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (NewGenericBodyValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewGenericBodyValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn NewGenericBodyValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewGenericBodyValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn NewGenericBodyValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig NewGenericBodyValidationView__m_view_0 i64 -> i64
fn NewGenericBodyValidationView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig NewGenericBodyValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn NewGenericBodyValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (GenericBodyCustomizerView__m_getTransformInfoInterface_0 this)


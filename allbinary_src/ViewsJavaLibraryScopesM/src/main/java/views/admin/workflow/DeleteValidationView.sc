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
# jpackage views.admin.workflow
# jclass DeleteValidationView extends WorkFlowView implements ValidationComponentInterface
# jfield DeleteValidationView logUtil workFlowName
global DeleteValidationView__sinit = 0:i64
# jsig DeleteValidationView__clinit -> i64
fn DeleteValidationView__clinit ()
    returning i64
    if ((deref DeleteValidationView__sinit) != 0:i64)
        return 0:i64
    DeleteValidationView__sinit = 1:i64
    (WorkFlowView__clinit)
    return 0:i64
# jsig DeleteValidationView__initFields i64 -> i64
fn DeleteValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (DeleteValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationView__init_1 i64 i64 -> i64
fn DeleteValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (WorkFlowView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteValidationView__initFields this)
    (DeleteValidationView__uset_workFlowName this (jm_getParameter_1__hS (jm_getRequest_0 (jm_getPageContext_0 this)) (jgetf_NAME (WorkFlowData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (DeleteValidationView__uget_logUtil this) (jr_concat (jr_str "Name: ") (DeleteValidationView__uget_workFlowName this)) this (jgetf_CONSTRUCTOR (DeleteValidationView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DeleteValidationView__new_1 i64 -> i64
fn DeleteValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DeleteValidationView__clinit)
    local this : i64 = (jnew (deref jcid_DeleteValidationView) (deref jsize_DeleteValidationView))
    (DeleteValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DeleteValidationView__m_isValid_0 i64 -> i64
fn DeleteValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((DeleteValidationView__uget_workFlowName this) == 0:i64)))
            return 0:i64
        if (jt (jb ((jm_get_2__hSS (jm_create2_0 (WorkFlowEntityFactory__s_getInstance_0)) (DeleteValidationView__uget_workFlowName this) (jm_getStoreName_0 (jm_getWeblisketSession_0 this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DeleteValidationView__uget_logUtil this) (jr_str "WorkFlow does not exist.") this (jgetf_IS_VALID (DeleteValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationView__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (DeleteValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationView__m_validationInfo_0 i64 -> i64
fn DeleteValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((DeleteValidationView__uget_workFlowName this) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "WorkFlow name is invalid<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_get_2__hSS (jm_create2_0 (WorkFlowEntityFactory__s_getInstance_0)) (DeleteValidationView__uget_workFlowName this) (jm_getStoreName_0 (jm_getWeblisketSession_0 this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DeleteValidationView__uget_logUtil this) (jr_str "WorkFlow does not exist.") this (jr_str "validationInfo()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "WorkFlow does not exist<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn DeleteValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DeleteValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DeleteValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig DeleteValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn DeleteValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (WorkFlowView__m_getTransformInfoInterface_0 this)


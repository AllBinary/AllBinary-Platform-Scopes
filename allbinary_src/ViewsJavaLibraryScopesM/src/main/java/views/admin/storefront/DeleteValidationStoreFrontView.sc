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
# jpackage views.admin.storefront
# jclass DeleteValidationStoreFrontView extends StoreFrontComponent implements ValidationComponentInterface
# jfield DeleteValidationStoreFrontView logUtil
global DeleteValidationStoreFrontView__sinit = 0:i64
# jsig DeleteValidationStoreFrontView__clinit -> i64
fn DeleteValidationStoreFrontView__clinit ()
    returning i64
    if ((deref DeleteValidationStoreFrontView__sinit) != 0:i64)
        return 0:i64
    DeleteValidationStoreFrontView__sinit = 1:i64
    (StoreFrontComponent__clinit)
    return 0:i64
# jsig DeleteValidationStoreFrontView__initFields i64 -> i64
fn DeleteValidationStoreFrontView__initFields (this)
    returning i64
    let this = (jI this)
    (DeleteValidationStoreFrontView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationStoreFrontView__init_1 i64 i64 -> i64
fn DeleteValidationStoreFrontView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (StoreFrontComponent__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteValidationStoreFrontView__initFields this)
    return 0:i64
# jsig DeleteValidationStoreFrontView__new_1 i64 -> i64
fn DeleteValidationStoreFrontView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DeleteValidationStoreFrontView__clinit)
    local this : i64 = (jnew (deref jcid_DeleteValidationStoreFrontView) (deref jsize_DeleteValidationStoreFrontView))
    (DeleteValidationStoreFrontView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DeleteValidationStoreFrontView__m_isValid_0 i64 -> i64
fn DeleteValidationStoreFrontView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jb ((jm_isNameValid_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this)) == 0:i64)))
            l_valid = 0:i64
            _;
        if (jt (jb ((StoreFrontFactory__s_getInstance_1__hS (jm_getName_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this))) == 0:i64)))
            l_valid = 0:i64
            _;
        (DeleteValidationStoreFrontView__uset_newStoreFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (jm_getName_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this))))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationStoreFrontView__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (DeleteValidationStoreFrontView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationStoreFrontView__m_validationInfo_0 i64 -> i64
fn DeleteValidationStoreFrontView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isNameValid_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_nameValidationInfo_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((StoreFrontFactory__s_getInstance_1__hS (jm_getName_0 (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this))) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_strOf (DeleteValidationStoreFrontView__uget_newStoreFrontInterface this)) (jr_str " does not exist.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_str "Unkown Error")
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationStoreFrontView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationStoreFrontView__m_toValidationInfoDoc_0 i64 -> i64
fn DeleteValidationStoreFrontView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DeleteValidationStoreFrontView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DeleteValidationStoreFrontView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig DeleteValidationStoreFrontView__m_getTransformInfoInterface_0 i64 -> i64
fn DeleteValidationStoreFrontView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontComponent__m_getTransformInfoInterface_0 this)


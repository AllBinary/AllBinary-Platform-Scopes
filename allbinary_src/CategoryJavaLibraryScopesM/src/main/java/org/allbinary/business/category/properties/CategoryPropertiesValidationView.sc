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
# jpackage org.allbinary.business.category.properties
# jclass CategoryPropertiesValidationView extends CategoryPropertiesView implements ValidationInterface
# jfield CategoryPropertiesValidationView logUtil
global CategoryPropertiesValidationView__sinit = 0:i64
# jsig CategoryPropertiesValidationView__clinit -> i64
fn CategoryPropertiesValidationView__clinit ()
    returning i64
    if ((deref CategoryPropertiesValidationView__sinit) != 0:i64)
        return 0:i64
    CategoryPropertiesValidationView__sinit = 1:i64
    (CategoryPropertiesView__clinit)
    return 0:i64
# jsig CategoryPropertiesValidationView__initFields i64 -> i64
fn CategoryPropertiesValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryPropertiesValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesValidationView__init_1 i64 i64 -> i64
fn CategoryPropertiesValidationView__init_1 (this p_categoryPropertiesInterface)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    local l_categoryPropertiesInterface : i64 = p_categoryPropertiesInterface
    (CategoryPropertiesView__init_1 this (deref l_categoryPropertiesInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPropertiesValidationView__initFields this)
    return 0:i64
# jsig CategoryPropertiesValidationView__new_1 i64 -> i64
fn CategoryPropertiesValidationView__new_1 (p_categoryPropertiesInterface)
    returning i64
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    (CategoryPropertiesValidationView__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPropertiesValidationView) (deref jsize_CategoryPropertiesValidationView))
    (CategoryPropertiesValidationView__init_1 (deref this) p_categoryPropertiesInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPropertiesValidationView__m_isValid_0 i64 -> i64
fn CategoryPropertiesValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isValid_0 (CategoryPropertiesValidationView__uget_categoryPropertiesInterface this))
# jsig CategoryPropertiesValidationView__m_validationInfo_0 i64 -> i64
fn CategoryPropertiesValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (CategoryPropertiesValidationView__uget_categoryPropertiesInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryPropertiesValidationView__uget_logUtil this) (jr_str "Failed to generate validation info error") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Data")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPropertiesValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn CategoryPropertiesValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryPropertiesValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn CategoryPropertiesValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64


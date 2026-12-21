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
# jpackage views.admin.storefront.statistics
# jclass ValidationStoreFrontStatisticsView extends StoreFrontStatisticsComponent implements ValidationComponentInterface
# jfield ValidationStoreFrontStatisticsView logUtil newStoreFrontInterface
global ValidationStoreFrontStatisticsView__sinit = 0:i64
# jsig ValidationStoreFrontStatisticsView__clinit -> i64
fn ValidationStoreFrontStatisticsView__clinit ()
    returning i64
    if ((deref ValidationStoreFrontStatisticsView__sinit) != 0:i64)
        return 0:i64
    ValidationStoreFrontStatisticsView__sinit = 1:i64
    (StoreFrontStatisticsComponent__clinit)
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__initFields i64 -> i64
fn ValidationStoreFrontStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    (ValidationStoreFrontStatisticsView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__init_1 i64 i64 -> i64
fn ValidationStoreFrontStatisticsView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (StoreFrontStatisticsComponent__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationStoreFrontStatisticsView__initFields this)
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__new_1 i64 -> i64
fn ValidationStoreFrontStatisticsView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ValidationStoreFrontStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_ValidationStoreFrontStatisticsView) (deref jsize_ValidationStoreFrontStatisticsView))
    (ValidationStoreFrontStatisticsView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationStoreFrontStatisticsView__m_isValid_0 i64 -> i64
fn ValidationStoreFrontStatisticsView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        return (deref l_valid)
# jsig ValidationStoreFrontStatisticsView__m_validationInfo_0 i64 -> i64
fn ValidationStoreFrontStatisticsView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Never"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationStoreFrontStatisticsView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__m_toValidationInfoDoc_0 i64 -> i64
fn ValidationStoreFrontStatisticsView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ValidationStoreFrontStatisticsView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig ValidationStoreFrontStatisticsView__m_getTransformInfoInterface_0 i64 -> i64
fn ValidationStoreFrontStatisticsView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontStatisticsComponent__m_getTransformInfoInterface_0 this)


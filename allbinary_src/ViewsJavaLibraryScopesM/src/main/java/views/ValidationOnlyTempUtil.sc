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
# jpackage views
# jclass ValidationOnlyTempUtil extends Object
# jfield ValidationOnlyTempUtil logUtil
global ValidationOnlyTempUtil__sinit = 0:i64
global ValidationOnlyTempUtil__sv_instance = 0:i64
# jsig ValidationOnlyTempUtil__sget_instance -> i64
fn ValidationOnlyTempUtil__sget_instance ()
    returning i64
    (ValidationOnlyTempUtil__clinit)
    return (deref ValidationOnlyTempUtil__sv_instance)
# jsig ValidationOnlyTempUtil__sset_instance i64 -> i64
fn ValidationOnlyTempUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ValidationOnlyTempUtil__clinit)
    ValidationOnlyTempUtil__sv_instance = v
    return v
# jsig ValidationOnlyTempUtil__clinit -> i64
fn ValidationOnlyTempUtil__clinit ()
    returning i64
    if ((deref ValidationOnlyTempUtil__sinit) != 0:i64)
        return 0:i64
    ValidationOnlyTempUtil__sinit = 1:i64
    (Object__clinit)
    ValidationOnlyTempUtil__sv_instance = (ValidationOnlyTempUtil__new_0)
    return 0:i64
# jsig ValidationOnlyTempUtil__initFields i64 -> i64
fn ValidationOnlyTempUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ValidationOnlyTempUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationOnlyTempUtil__s_getInstance_0 -> i64
fn ValidationOnlyTempUtil__s_getInstance_0 ()
    returning i64
    (ValidationOnlyTempUtil__clinit)
    return (ValidationOnlyTempUtil__sget_instance)
# jsig ValidationOnlyTempUtil__init_0 i64 -> i64
fn ValidationOnlyTempUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationOnlyTempUtil__initFields this)
    return 0:i64
# jsig ValidationOnlyTempUtil__new_0 -> i64
fn ValidationOnlyTempUtil__new_0 ()
    returning i64
    (ValidationOnlyTempUtil__clinit)
    local this : i64 = (jnew (deref jcid_ValidationOnlyTempUtil) (deref jsize_ValidationOnlyTempUtil))
    (ValidationOnlyTempUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationOnlyTempUtil__m_view_1__pO__xValidationComponentInterface i64 i64 -> i64
fn ValidationOnlyTempUtil__m_view_1__pO__xValidationComponentInterface (this p_validationComponentInterface)
    returning i64
    let this = (jI this)
    let p_validationComponentInterface = (jI p_validationComponentInterface)
    local l_validationComponentInterface : i64 = p_validationComponentInterface
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ValidationOnlyTempUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (jm_getTransformInfoInterface_0 (deref l_validationComponentInterface)))) this (jr_str "view()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationOnlyTempUtil__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


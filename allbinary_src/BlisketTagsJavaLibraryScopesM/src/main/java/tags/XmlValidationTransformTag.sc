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
# jpackage tags
# jclass XmlValidationTransformTag extends TransformTag
# jfield XmlValidationTransformTag logUtil
global XmlValidationTransformTag__sinit = 0:i64
# jsig XmlValidationTransformTag__clinit -> i64
fn XmlValidationTransformTag__clinit ()
    returning i64
    if ((deref XmlValidationTransformTag__sinit) != 0:i64)
        return 0:i64
    XmlValidationTransformTag__sinit = 1:i64
    (TransformTag__clinit)
    return 0:i64
# jsig XmlValidationTransformTag__initFields i64 -> i64
fn XmlValidationTransformTag__initFields (this)
    returning i64
    let this = (jI this)
    (XmlValidationTransformTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlValidationTransformTag__init_0 i64 -> i64
fn XmlValidationTransformTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlValidationTransformTag__initFields this)
    return 0:i64
# jsig XmlValidationTransformTag__new_0 -> i64
fn XmlValidationTransformTag__new_0 ()
    returning i64
    (XmlValidationTransformTag__clinit)
    local this : i64 = (jnew (deref jcid_XmlValidationTransformTag) (deref jsize_XmlValidationTransformTag))
    (XmlValidationTransformTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlValidationTransformTag__m_isValid_0 i64 -> i64
fn XmlValidationTransformTag__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_IS_VALID (XmlValidationTransformTag__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (XmlValidationTransformTag__uget_logUtil this) (jgetf_EXCEPTION (XmlValidationTransformTag__uget_commonStrings this)) this (jgetf_IS_VALID (XmlValidationTransformTag__uget_commonStrings this)) (deref l_e))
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
# jsig XmlValidationTransformTag__m_doStartTag_0 i64 -> i64
fn XmlValidationTransformTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setHelper_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_0 this))
            (TransformTag__m_doStartTag_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return (XmlValidationTransformTag__uget_EVAL_BODY_INCLUDE this)
        else
            (TransformTag__m_doStartTag_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return (XmlValidationTransformTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (XmlValidationTransformTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (XmlValidationTransformTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (XmlValidationTransformTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (XmlValidationTransformTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


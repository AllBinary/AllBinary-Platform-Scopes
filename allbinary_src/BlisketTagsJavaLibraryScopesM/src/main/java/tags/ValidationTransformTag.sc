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
# jclass ValidationTransformTag extends TransformTag
# jfield ValidationTransformTag logUtil xslFile logic
global ValidationTransformTag__sinit = 0:i64
# jsig ValidationTransformTag__clinit -> i64
fn ValidationTransformTag__clinit ()
    returning i64
    if ((deref ValidationTransformTag__sinit) != 0:i64)
        return 0:i64
    ValidationTransformTag__sinit = 1:i64
    (TransformTag__clinit)
    return 0:i64
# jsig ValidationTransformTag__initFields i64 -> i64
fn ValidationTransformTag__initFields (this)
    returning i64
    let this = (jI this)
    (ValidationTransformTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationTransformTag__init_0 i64 -> i64
fn ValidationTransformTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformTag__init_1 this (ValidatedViewHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationTransformTag__initFields this)
    (ValidationTransformTag__uset_logic this 1:i64)
    return 0:i64
# jsig ValidationTransformTag__new_0 -> i64
fn ValidationTransformTag__new_0 ()
    returning i64
    (ValidationTransformTag__clinit)
    local this : i64 = (jnew (deref jcid_ValidationTransformTag) (deref jsize_ValidationTransformTag))
    (ValidationTransformTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationTransformTag__m_setXsl_1__pS i64 i64 -> i64
fn ValidationTransformTag__m_setXsl_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (ValidationTransformTag__uset_xslFile this (deref l_value))
    (jm_setTemplateFile_1__hS this (ValidationTransformTag__uget_xslFile this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationTransformTag__m_setLogic_1__pZ i64 i64 -> i64
fn ValidationTransformTag__m_setLogic_1__pZ (this p_logic)
    returning i64
    let this = (jI this)
    let p_logic = (jI p_logic)
    local l_logic : i64 = p_logic
    (ValidationTransformTag__uset_logic this (deref l_logic))
    return 0:i64
# jsig ValidationTransformTag__m_isValid_0 i64 -> i64
fn ValidationTransformTag__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_IS_VALID (ValidationTransformTag__uget_commonStrings this)) 0:i64)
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
            (jm_put_4__hSOSU (ValidationTransformTag__uget_logUtil this) (jgetf_EXCEPTION (ValidationTransformTag__uget_commonStrings this)) this (jgetf_IS_VALID (ValidationTransformTag__uget_commonStrings this)) (deref l_e))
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
# jsig ValidationTransformTag__m_validationInfo_0 i64 -> i64
fn ValidationTransformTag__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_addressHelperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "validationInfo") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationTransformTag__uget_logUtil this) (jgetf_EXCEPTION (ValidationTransformTag__uget_commonStrings this)) this (jr_str "validationInfo()") (deref l_e))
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
# jsig ValidationTransformTag__m_doStartTag_0 i64 -> i64
fn ValidationTransformTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_request : i64 = (jm_getRequest_0 (ValidationTransformTag__uget_pageContext this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "ValidationViewTag Start For: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AView FIle: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getObjectFile_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ARequest URI: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getRequestURI_0 (deref l_request)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (ValidationTransformTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (ValidationTransformTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setHelper_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_0 this))
            (TransformTag__m_doStartTag_0 this)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "View File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_getObjectFile_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ALogic includes body if true="))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendboolean_1__hZ (deref l_stringBuffer) (ValidationTransformTag__uget_logic this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (ValidationTransformTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (ValidationTransformTag__uget_tagStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (ValidationTransformTag__uget_logic this))
                return (ValidationTransformTag__uget_EVAL_BODY_INCLUDE this)
            else
                return (ValidationTransformTag__uget_SKIP_BODY this)
        else
            (jm_print_1 (jm_getOut_0 (ValidationTransformTag__uget_pageContext this)) (jr_strOf (jm_validationInfo_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "View File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_getObjectFile_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AisValid()=false"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ALogic skips body if true="))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendboolean_1__hZ (deref l_stringBuffer) (ValidationTransformTag__uget_logic this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (ValidationTransformTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (ValidationTransformTag__uget_tagStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (ValidationTransformTag__uget_logic this))
                return (ValidationTransformTag__uget_SKIP_BODY this)
            else
                return (ValidationTransformTag__uget_EVAL_BODY_INCLUDE this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (ValidationTransformTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ValidationTransformTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (ValidationTransformTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (ValidationTransformTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationTransformTag__m_doEndTag_0 i64 -> i64
fn ValidationTransformTag__m_doEndTag_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (ValidationTransformTag__uget_logUtil this) (jr_str "Tag Ended") this (jr_str "doEndTag"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (ValidationTransformTag__uset_logic this 1:i64)
    return (TransformTag__m_doEndTag_0 this)


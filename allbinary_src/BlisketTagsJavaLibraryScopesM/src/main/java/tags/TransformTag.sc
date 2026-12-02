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
# jclass TransformTag extends TransformInfoTag
# jfield TransformTag logUtil
global TransformTag__sinit = 0:i64
# jsig TransformTag__clinit -> i64
fn TransformTag__clinit ()
    returning i64
    if ((deref TransformTag__sinit) != 0:i64)
        return 0:i64
    TransformTag__sinit = 1:i64
    (TransformInfoTag__clinit)
    return 0:i64
# jsig TransformTag__initFields i64 -> i64
fn TransformTag__initFields (this)
    returning i64
    let this = (jI this)
    (TransformTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformTag__init_0 i64 -> i64
fn TransformTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformInfoTag__init_1 this (ViewHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformTag__uget_logUtil this) (jgetf_START (TransformTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformTag__new_0 -> i64
fn TransformTag__new_0 ()
    returning i64
    (TransformTag__clinit)
    local this : i64 = (jnew (deref jcid_TransformTag) (deref jsize_TransformTag))
    (TransformTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformTag__init_1 i64 i64 -> i64
fn TransformTag__init_1 (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (TransformInfoTag__init_1 this (deref l_tagHelperFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformTag__uget_logUtil this) (jgetf_START (TransformTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformTag__new_1 i64 -> i64
fn TransformTag__new_1 (p_tagHelperFactoryInterface)
    returning i64
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    (TransformTag__clinit)
    local this : i64 = (jnew (deref jcid_TransformTag) (deref jsize_TransformTag))
    (TransformTag__init_1 (deref this) p_tagHelperFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformTag__m_view_0 i64 -> i64
fn TransformTag__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_result : i64 = (jm_invoke_2__hUN (jm_getMethod_2__hSN (jr_classNameOf (jm_getHelper_0 this)) (jr_str "view") 0:i64) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformTag__uget_logUtil this) (jgetf_EXCEPTION (TransformTag__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig TransformTag__m_doStartTag_0 i64 -> i64
fn TransformTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformTag__uget_logUtil this) (jr_concat (jr_str "Creating with: \x0A") (jm_toString_0 (jm_getPropertiesHashMap_0 this))) this (jgetf_DO_START_TAG (TransformTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "ViewTag Start For: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AViewFile: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getObjectFile_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (TransformTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (TransformTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setHelper_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_print_1 (jm_getOut_0 (TransformTag__uget_pageContext this)) (jr_strOf (jm_view_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformTag__uget_logUtil this) (jr_str "Tag End") this (jgetf_DO_START_TAG (TransformTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (TransformTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (TransformTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (TransformTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (TransformTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (TransformTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass StoreValidationTransformTag extends ValidationTransformTag
# jfield StoreValidationTransformTag logUtil storeName
global StoreValidationTransformTag__sinit = 0:i64
# jsig StoreValidationTransformTag__clinit -> i64
fn StoreValidationTransformTag__clinit ()
    returning i64
    if ((deref StoreValidationTransformTag__sinit) != 0:i64)
        return 0:i64
    StoreValidationTransformTag__sinit = 1:i64
    (ValidationTransformTag__clinit)
    return 0:i64
# jsig StoreValidationTransformTag__initFields i64 -> i64
fn StoreValidationTransformTag__initFields (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreValidationTransformTag__init_0 i64 -> i64
fn StoreValidationTransformTag__init_0 (this)
    returning i64
    let this = (jI this)
    (ValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreValidationTransformTag__initFields this)
    return 0:i64
# jsig StoreValidationTransformTag__new_0 -> i64
fn StoreValidationTransformTag__new_0 ()
    returning i64
    (StoreValidationTransformTag__clinit)
    local this : i64 = (jnew (deref jcid_StoreValidationTransformTag) (deref jsize_StoreValidationTransformTag))
    (StoreValidationTransformTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreValidationTransformTag__m_setStoreName_1__pS i64 i64 -> i64
fn StoreValidationTransformTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreValidationTransformTag__uset_storeName this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (StoreValidationTransformTag__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreValidationTransformTag__m_doStartTag_0 i64 -> i64
fn StoreValidationTransformTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreValidationTransformTag__uget_logUtil this) (jr_str "Tag Start") this (jgetf_DO_START_TAG (StoreValidationTransformTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (ValidationTransformTag__m_doStartTag_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StoreValidationTransformTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StoreValidationTransformTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


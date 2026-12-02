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
# jclass HelperTag extends PropertiesTag
# jfield HelperTag logUtil tagHelperFactoryInterface anyType
global HelperTag__sinit = 0:i64
# jsig HelperTag__clinit -> i64
fn HelperTag__clinit ()
    returning i64
    if ((deref HelperTag__sinit) != 0:i64)
        return 0:i64
    HelperTag__sinit = 1:i64
    (PropertiesTag__clinit)
    return 0:i64
# jsig HelperTag__initFields i64 -> i64
fn HelperTag__initFields (this)
    returning i64
    let this = (jI this)
    (HelperTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelperTag__init_1 i64 i64 -> i64
fn HelperTag__init_1 (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (PropertiesTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelperTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HelperTag__uget_logUtil this) (jgetf_START (HelperTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (HelperTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (HelperTag__uset_tagHelperFactoryInterface this (deref l_tagHelperFactoryInterface))
    return 0:i64
# jsig HelperTag__new_1 i64 -> i64
fn HelperTag__new_1 (p_tagHelperFactoryInterface)
    returning i64
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    (HelperTag__clinit)
    local this : i64 = (jnew (deref jcid_HelperTag) (deref jsize_HelperTag))
    (HelperTag__init_1 (deref this) p_tagHelperFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HelperTag__m_setHelper_0 i64 -> i64
fn HelperTag__m_setHelper_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((HelperTag__uget_anyType this) == 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (HelperTag__uget_logUtil this) (jr_concat (jr_str "Creating TagHelper with: \x0A") (jm_toString_0 (jm_getPropertiesHashMap_0 this))) this (jr_str "doStartTag"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (HelperTag__uset_anyType this (jm_getInstance_2__hUU (HelperTag__uget_tagHelperFactoryInterface this) (jm_getPropertiesHashMap_0 this) (HelperTag__uget_pageContext this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HelperTag__m_getHelper_0 i64 -> i64
fn HelperTag__m_getHelper_0 (this)
    returning i64
    let this = (jI this)
    return (HelperTag__uget_anyType this)
# jsig HelperTag__m_doEndTag_0 i64 -> i64
fn HelperTag__m_doEndTag_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HelperTag__uget_logUtil this) (jr_str "Tag Ended") this (jr_str "doEndTag"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (HelperTag__uset_anyType this 0:i64)
    return (PropertiesTag__m_doEndTag_0 this)


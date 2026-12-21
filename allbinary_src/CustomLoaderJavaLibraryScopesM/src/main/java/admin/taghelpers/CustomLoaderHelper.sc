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
# jpackage admin.taghelpers
# jclass CustomLoaderHelper extends Object
# jfield CustomLoaderHelper logUtil commonStrings
global CustomLoaderHelper__sinit = 0:i64
# jsig CustomLoaderHelper__clinit -> i64
fn CustomLoaderHelper__clinit ()
    returning i64
    if ((deref CustomLoaderHelper__sinit) != 0:i64)
        return 0:i64
    CustomLoaderHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomLoaderHelper__initFields i64 -> i64
fn CustomLoaderHelper__initFields (this)
    returning i64
    let this = (jI this)
    (CustomLoaderHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomLoaderHelper__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomLoaderHelper__init_2 i64 i64 i64 -> i64
fn CustomLoaderHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomLoaderHelper__initFields this)
    return 0:i64
# jsig CustomLoaderHelper__new_2 i64 i64 -> i64
fn CustomLoaderHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (CustomLoaderHelper__clinit)
    local this : i64 = (jnew (deref jcid_CustomLoaderHelper) (deref jsize_CustomLoaderHelper))
    (CustomLoaderHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomLoaderHelper__init_0 i64 -> i64
fn CustomLoaderHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomLoaderHelper__initFields this)
    return 0:i64
# jsig CustomLoaderHelper__new_0 -> i64
fn CustomLoaderHelper__new_0 ()
    returning i64
    (CustomLoaderHelper__clinit)
    local this : i64 = (jnew (deref jcid_CustomLoaderHelper) (deref jsize_CustomLoaderHelper))
    (CustomLoaderHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomLoaderHelper__m_getWebappPath_0 i64 -> i64
fn CustomLoaderHelper__m_getWebappPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (URLGLOBALS__s_getWebappPath_0)
# jsig CustomLoaderHelper__m_setWebappPath_1__pS i64 i64 -> i64
fn CustomLoaderHelper__m_setWebappPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    loop ()
        local l_urlGlobals : i64 = (AppUrlGlobals__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setWebappPath_1__hS (deref l_urlGlobals) (deref l_path))
        if ((deref jexc) != 0:i64)
            break;
        (URLGLOBALS__s_init_1__hO__xAppUrlGlobals (deref l_urlGlobals))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomLoaderHelper__uget_logUtil this) (jgetf_EXCEPTION (CustomLoaderHelper__uget_commonStrings this)) this (jr_str "setWebappPath()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


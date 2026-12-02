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
# jpackage org.allbinary.business.context
# jclass AbContext extends Object
# jfield AbContext logUtil commonStrings propertiesHashMap pageContext
global AbContext__sinit = 0:i64
# jsig AbContext__clinit -> i64
fn AbContext__clinit ()
    returning i64
    if ((deref AbContext__sinit) != 0:i64)
        return 0:i64
    AbContext__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbContext__initFields i64 -> i64
fn AbContext__initFields (this)
    returning i64
    let this = (jI this)
    (AbContext__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbContext__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbContext__init_2 i64 i64 i64 -> i64
fn AbContext__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbContext__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AbContext__uget_logUtil this) (jr_concat (jr_str "Properties HashMap: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jgetf_CONSTRUCTOR (AbContext__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (AbContext__uset_propertiesHashMap this (deref l_propertiesHashMap))
    (AbContext__uset_pageContext this (deref l_pageContext))
    return 0:i64
# jsig AbContext__new_2 i64 i64 -> i64
fn AbContext__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (AbContext__clinit)
    local this : i64 = (jnew (deref jcid_AbContext) (deref jsize_AbContext))
    (AbContext__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbContext__m_getWeblisketSession_0 i64 -> i64
fn AbContext__m_getWeblisketSession_0 (this)
    returning i64
    let this = (jI this)
    return (WeblisketSession__new_2 (AbContext__uget_propertiesHashMap this) (AbContext__uget_pageContext this))
# jsig AbContext__m_getPageContext_0 i64 -> i64
fn AbContext__m_getPageContext_0 (this)
    returning i64
    let this = (jI this)
    return (AbContext__uget_pageContext this)
# jsig AbContext__m_getPropertiesHashMap_0 i64 -> i64
fn AbContext__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (AbContext__uget_propertiesHashMap this)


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
# jpackage taghelpers
# jclass ViewHelperFactory extends Object implements TagHelperFactoryInterface
global ViewHelperFactory__sinit = 0:i64
global ViewHelperFactory__sv_CLASSNAME = 0:i64
# jsig ViewHelperFactory__sget_CLASSNAME -> i64
fn ViewHelperFactory__sget_CLASSNAME ()
    returning i64
    (ViewHelperFactory__clinit)
    return (deref ViewHelperFactory__sv_CLASSNAME)
# jsig ViewHelperFactory__sset_CLASSNAME i64 -> i64
fn ViewHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (ViewHelperFactory__clinit)
    ViewHelperFactory__sv_CLASSNAME = v
    return v
global ViewHelperFactory__sv_FACTORYNAME = 0:i64
# jsig ViewHelperFactory__sget_FACTORYNAME -> i64
fn ViewHelperFactory__sget_FACTORYNAME ()
    returning i64
    (ViewHelperFactory__clinit)
    return (deref ViewHelperFactory__sv_FACTORYNAME)
# jsig ViewHelperFactory__sset_FACTORYNAME i64 -> i64
fn ViewHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (ViewHelperFactory__clinit)
    ViewHelperFactory__sv_FACTORYNAME = v
    return v
# jsig ViewHelperFactory__clinit -> i64
fn ViewHelperFactory__clinit ()
    returning i64
    if ((deref ViewHelperFactory__sinit) != 0:i64)
        return 0:i64
    ViewHelperFactory__sinit = 1:i64
    (Object__clinit)
    ViewHelperFactory__sv_CLASSNAME = (jr_str "taghelpers.ViewHelper")
    ViewHelperFactory__sv_FACTORYNAME = (jr_str "taghelpers.ViewHelperFactory")
    return 0:i64
# jsig ViewHelperFactory__initFields i64 -> i64
fn ViewHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewHelperFactory__init_0 i64 -> i64
fn ViewHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewHelperFactory__initFields this)
    return 0:i64
# jsig ViewHelperFactory__new_0 -> i64
fn ViewHelperFactory__new_0 ()
    returning i64
    (ViewHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_ViewHelperFactory) (deref jsize_ViewHelperFactory))
    (ViewHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn ViewHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (ViewHelperFactory__uget_FACTORYNAME this) (ViewHelperFactory__uget_CLASSNAME this) (deref l_propertiesHashMap) (deref l_pageContext))


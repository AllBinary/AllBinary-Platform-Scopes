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
# jclass StoreTagWorkFlowHelperFactory extends Object implements TagHelperFactoryInterface
global StoreTagWorkFlowHelperFactory__sinit = 0:i64
global StoreTagWorkFlowHelperFactory__sv_CLASSNAME = 0:i64
# jsig StoreTagWorkFlowHelperFactory__sget_CLASSNAME -> i64
fn StoreTagWorkFlowHelperFactory__sget_CLASSNAME ()
    returning i64
    (StoreTagWorkFlowHelperFactory__clinit)
    return (deref StoreTagWorkFlowHelperFactory__sv_CLASSNAME)
# jsig StoreTagWorkFlowHelperFactory__sset_CLASSNAME i64 -> i64
fn StoreTagWorkFlowHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (StoreTagWorkFlowHelperFactory__clinit)
    StoreTagWorkFlowHelperFactory__sv_CLASSNAME = v
    return v
global StoreTagWorkFlowHelperFactory__sv_FACTORYNAME = 0:i64
# jsig StoreTagWorkFlowHelperFactory__sget_FACTORYNAME -> i64
fn StoreTagWorkFlowHelperFactory__sget_FACTORYNAME ()
    returning i64
    (StoreTagWorkFlowHelperFactory__clinit)
    return (deref StoreTagWorkFlowHelperFactory__sv_FACTORYNAME)
# jsig StoreTagWorkFlowHelperFactory__sset_FACTORYNAME i64 -> i64
fn StoreTagWorkFlowHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (StoreTagWorkFlowHelperFactory__clinit)
    StoreTagWorkFlowHelperFactory__sv_FACTORYNAME = v
    return v
# jsig StoreTagWorkFlowHelperFactory__clinit -> i64
fn StoreTagWorkFlowHelperFactory__clinit ()
    returning i64
    if ((deref StoreTagWorkFlowHelperFactory__sinit) != 0:i64)
        return 0:i64
    StoreTagWorkFlowHelperFactory__sinit = 1:i64
    (Object__clinit)
    StoreTagWorkFlowHelperFactory__sv_CLASSNAME = (jr_str "taghelpers.StoreTagWorkFlowHelper")
    StoreTagWorkFlowHelperFactory__sv_FACTORYNAME = (jr_str "taghelpers.StoreTagWorkFlowHelperFactory")
    return 0:i64
# jsig StoreTagWorkFlowHelperFactory__initFields i64 -> i64
fn StoreTagWorkFlowHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreTagWorkFlowHelperFactory__init_0 i64 -> i64
fn StoreTagWorkFlowHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreTagWorkFlowHelperFactory__initFields this)
    return 0:i64
# jsig StoreTagWorkFlowHelperFactory__new_0 -> i64
fn StoreTagWorkFlowHelperFactory__new_0 ()
    returning i64
    (StoreTagWorkFlowHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreTagWorkFlowHelperFactory) (deref jsize_StoreTagWorkFlowHelperFactory))
    (StoreTagWorkFlowHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreTagWorkFlowHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn StoreTagWorkFlowHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (StoreTagWorkFlowHelperFactory__uget_FACTORYNAME this) (StoreTagWorkFlowHelperFactory__uget_CLASSNAME this) (deref l_propertiesHashMap) (deref l_pageContext))


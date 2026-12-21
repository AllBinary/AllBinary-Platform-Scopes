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
# jclass CustomLoaderHelperFactory extends Object implements TagHelperFactoryInterface
global CustomLoaderHelperFactory__sinit = 0:i64
global CustomLoaderHelperFactory__sv_CLASSNAME = 0:i64
# jsig CustomLoaderHelperFactory__sget_CLASSNAME -> i64
fn CustomLoaderHelperFactory__sget_CLASSNAME ()
    returning i64
    (CustomLoaderHelperFactory__clinit)
    return (deref CustomLoaderHelperFactory__sv_CLASSNAME)
# jsig CustomLoaderHelperFactory__sset_CLASSNAME i64 -> i64
fn CustomLoaderHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (CustomLoaderHelperFactory__clinit)
    CustomLoaderHelperFactory__sv_CLASSNAME = v
    return v
global CustomLoaderHelperFactory__sv_FACTORYNAME = 0:i64
# jsig CustomLoaderHelperFactory__sget_FACTORYNAME -> i64
fn CustomLoaderHelperFactory__sget_FACTORYNAME ()
    returning i64
    (CustomLoaderHelperFactory__clinit)
    return (deref CustomLoaderHelperFactory__sv_FACTORYNAME)
# jsig CustomLoaderHelperFactory__sset_FACTORYNAME i64 -> i64
fn CustomLoaderHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (CustomLoaderHelperFactory__clinit)
    CustomLoaderHelperFactory__sv_FACTORYNAME = v
    return v
# jsig CustomLoaderHelperFactory__clinit -> i64
fn CustomLoaderHelperFactory__clinit ()
    returning i64
    if ((deref CustomLoaderHelperFactory__sinit) != 0:i64)
        return 0:i64
    CustomLoaderHelperFactory__sinit = 1:i64
    (Object__clinit)
    CustomLoaderHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.CustomLoaderHelper")
    CustomLoaderHelperFactory__sv_FACTORYNAME = (jr_str "CustomLoaderHelperFactory")
    return 0:i64
# jsig CustomLoaderHelperFactory__initFields i64 -> i64
fn CustomLoaderHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomLoaderHelperFactory__init_0 i64 -> i64
fn CustomLoaderHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomLoaderHelperFactory__initFields this)
    return 0:i64
# jsig CustomLoaderHelperFactory__new_0 -> i64
fn CustomLoaderHelperFactory__new_0 ()
    returning i64
    (CustomLoaderHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomLoaderHelperFactory) (deref jsize_CustomLoaderHelperFactory))
    (CustomLoaderHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomLoaderHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn CustomLoaderHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    local l_abeClientInformation : i64 = (ServiceClientInformationInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HelperFactory__s_getInstance_5__hOSSOO__xAbeClientInformationInterface_String_String_HashMap_PageContext (deref l_abeClientInformation) (CustomLoaderHelperFactory__uget_FACTORYNAME this) (CustomLoaderHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))
# jsig CustomLoaderHelperFactory__m_getInstance_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn CustomLoaderHelperFactory__m_getInstance_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    return (HelperFactory__s_getInstance_3__hOSS__xAbeClientInformationInterface_String_String (deref l_abeClientInformation) (CustomLoaderHelperFactory__uget_FACTORYNAME this) (CustomLoaderHelperFactory__sget_CLASSNAME))


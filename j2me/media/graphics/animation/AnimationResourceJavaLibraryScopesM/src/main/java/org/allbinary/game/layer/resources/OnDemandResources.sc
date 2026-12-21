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
# jpackage org.allbinary.game.layer.resources
# jclass OnDemandResources extends Object
# jfield OnDemandResources logUtil
global OnDemandResources__sinit = 0:i64
global OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES = 0:i64
# jsig OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES -> i64
fn OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES ()
    returning i64
    (OnDemandResources__clinit)
    return (deref OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES)
# jsig OnDemandResources__sset_NULL_ON_DEMAND_RESOURCES i64 -> i64
fn OnDemandResources__sset_NULL_ON_DEMAND_RESOURCES (v)
    returning i64
    let v = (jI v)
    (OnDemandResources__clinit)
    OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES = v
    return v
# jsig OnDemandResources__clinit -> i64
fn OnDemandResources__clinit ()
    returning i64
    if ((deref OnDemandResources__sinit) != 0:i64)
        return 0:i64
    OnDemandResources__sinit = 1:i64
    (Object__clinit)
    OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES = (OnDemandResources__new_0)
    return 0:i64
# jsig OnDemandResources__initFields i64 -> i64
fn OnDemandResources__initFields (this)
    returning i64
    let this = (jI this)
    (OnDemandResources__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OnDemandResources__init_0 i64 -> i64
fn OnDemandResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OnDemandResources__initFields this)
    return 0:i64
# jsig OnDemandResources__new_0 -> i64
fn OnDemandResources__new_0 ()
    returning i64
    (OnDemandResources__clinit)
    local this : i64 = (jnew (deref jcid_OnDemandResources) (deref jsize_OnDemandResources))
    (OnDemandResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OnDemandResources__m_waitFor_0 i64 -> i64
fn OnDemandResources__m_waitFor_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OnDemandResources__m_init_0 i64 -> i64
fn OnDemandResources__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OnDemandResources__m_initAt_5__pOOISI__xImageCache_BaseResourceAnimationInterfaceFactoryInterfaceFactory_int_String_int i64 i64 i64 i64 i64 i64 -> i64
fn OnDemandResources__m_initAt_5__pOOISI__xImageCache_BaseResourceAnimationInterfaceFactoryInterfaceFactory_int_String_int (this p_imageCache p_resourceAnimationInterfaceFactoryInterfaceFactory p_portion p_loadingString p_index)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_resourceAnimationInterfaceFactoryInterfaceFactory = (jI p_resourceAnimationInterfaceFactoryInterfaceFactory)
    let p_portion = (jI p_portion)
    let p_loadingString = (jI p_loadingString)
    let p_index = (jI p_index)
    local l_imageCache : i64 = p_imageCache
    local l_resourceAnimationInterfaceFactoryInterfaceFactory : i64 = p_resourceAnimationInterfaceFactoryInterfaceFactory
    local l_portion : i64 = p_portion
    local l_loadingString : i64 = p_loadingString
    local l_index : i64 = p_index
    return 0:i64


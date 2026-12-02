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
# jpackage org.allbinary.game.resource
# jclass FeatureResourceInitializationUtil extends Object
# jfield FeatureResourceInitializationUtil logUtil
global FeatureResourceInitializationUtil__sinit = 0:i64
global FeatureResourceInitializationUtil__sv_instance = 0:i64
# jsig FeatureResourceInitializationUtil__sget_instance -> i64
fn FeatureResourceInitializationUtil__sget_instance ()
    returning i64
    (FeatureResourceInitializationUtil__clinit)
    return (deref FeatureResourceInitializationUtil__sv_instance)
# jsig FeatureResourceInitializationUtil__sset_instance i64 -> i64
fn FeatureResourceInitializationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FeatureResourceInitializationUtil__clinit)
    FeatureResourceInitializationUtil__sv_instance = v
    return v
# jsig FeatureResourceInitializationUtil__clinit -> i64
fn FeatureResourceInitializationUtil__clinit ()
    returning i64
    if ((deref FeatureResourceInitializationUtil__sinit) != 0:i64)
        return 0:i64
    FeatureResourceInitializationUtil__sinit = 1:i64
    (Object__clinit)
    FeatureResourceInitializationUtil__sv_instance = (FeatureResourceInitializationUtil__new_0)
    return 0:i64
# jsig FeatureResourceInitializationUtil__initFields i64 -> i64
fn FeatureResourceInitializationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (FeatureResourceInitializationUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeatureResourceInitializationUtil__init_0 i64 -> i64
fn FeatureResourceInitializationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FeatureResourceInitializationUtil__initFields this)
# jsig FeatureResourceInitializationUtil__new_0 -> i64
fn FeatureResourceInitializationUtil__new_0 ()
    returning i64
    (FeatureResourceInitializationUtil__clinit)
    local this : i64 = (jnew (deref jcid_FeatureResourceInitializationUtil) (deref jsize_FeatureResourceInitializationUtil))
    (FeatureResourceInitializationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FeatureResourceInitializationUtil__s_getInstance_0 -> i64
fn FeatureResourceInitializationUtil__s_getInstance_0 ()
    returning i64
    (FeatureResourceInitializationUtil__clinit)
    return (FeatureResourceInitializationUtil__sget_instance)
# jsig FeatureResourceInitializationUtil__m_init_1__pI i64 i64 -> i64
fn FeatureResourceInitializationUtil__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (FeatureResourceInitializationUtil__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_featuredResourceFactory : i64 = (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hI (deref l_featuredResourceFactory) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hI (FeaturedResourceRelativeRelationshipFactory__s_getInstance_0) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


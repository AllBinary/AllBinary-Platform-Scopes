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
# jpackage org.allbinary.android
# jclass AndroidInfoFactory extends Object
# jfield AndroidInfoFactory version
global AndroidInfoFactory__sinit = 0:i64
global AndroidInfoFactory__sv_instance = 0:i64
# jsig AndroidInfoFactory__sget_instance -> i64
fn AndroidInfoFactory__sget_instance ()
    returning i64
    (AndroidInfoFactory__clinit)
    return (deref AndroidInfoFactory__sv_instance)
# jsig AndroidInfoFactory__sset_instance i64 -> i64
fn AndroidInfoFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidInfoFactory__clinit)
    AndroidInfoFactory__sv_instance = v
    return v
# jsig AndroidInfoFactory__clinit -> i64
fn AndroidInfoFactory__clinit ()
    returning i64
    if ((deref AndroidInfoFactory__sinit) != 0:i64)
        return 0:i64
    AndroidInfoFactory__sinit = 1:i64
    (Object__clinit)
    AndroidInfoFactory__sv_instance = (AndroidInfoFactory__new_0)
    return 0:i64
# jsig AndroidInfoFactory__initFields i64 -> i64
fn AndroidInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidInfoFactory__uset_version this (Integer__s_parseInt_1__hU (jgetf_SDK (Build__sget_VERSION))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidInfoFactory__init_0 i64 -> i64
fn AndroidInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidInfoFactory__initFields this)
# jsig AndroidInfoFactory__new_0 -> i64
fn AndroidInfoFactory__new_0 ()
    returning i64
    (AndroidInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_AndroidInfoFactory) (deref jsize_AndroidInfoFactory))
    (AndroidInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidInfoFactory__s_getInstance_0 -> i64
fn AndroidInfoFactory__s_getInstance_0 ()
    returning i64
    (AndroidInfoFactory__clinit)
    return (AndroidInfoFactory__sget_instance)
# jsig AndroidInfoFactory__m_getVersion_0 i64 -> i64
fn AndroidInfoFactory__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (AndroidInfoFactory__uget_version this)


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.osgi.framework
# jclass NullServiceReferenceFactory extends Object
# jfield NullServiceReferenceFactory NULL_SERVICE_REFERENCE
global NullServiceReferenceFactory__sinit = 0:i64
global NullServiceReferenceFactory__sv_instance = 0:i64
# jsig NullServiceReferenceFactory__sget_instance -> i64
fn NullServiceReferenceFactory__sget_instance ()
    returning i64
    (NullServiceReferenceFactory__clinit)
    return (deref NullServiceReferenceFactory__sv_instance)
# jsig NullServiceReferenceFactory__sset_instance i64 -> i64
fn NullServiceReferenceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullServiceReferenceFactory__clinit)
    NullServiceReferenceFactory__sv_instance = v
    return v
# jsig NullServiceReferenceFactory__clinit -> i64
fn NullServiceReferenceFactory__clinit ()
    returning i64
    if ((deref NullServiceReferenceFactory__sinit) != 0:i64)
        return 0:i64
    NullServiceReferenceFactory__sinit = 1:i64
    (Object__clinit)
    NullServiceReferenceFactory__sv_instance = (NullServiceReferenceFactory__new_0)
    return 0:i64
# jsig NullServiceReferenceFactory__initFields i64 -> i64
fn NullServiceReferenceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NullServiceReferenceFactory__uset_NULL_SERVICE_REFERENCE this (NullServiceReference__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullServiceReferenceFactory__init_0 i64 -> i64
fn NullServiceReferenceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullServiceReferenceFactory__initFields this)
# jsig NullServiceReferenceFactory__new_0 -> i64
fn NullServiceReferenceFactory__new_0 ()
    returning i64
    (NullServiceReferenceFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullServiceReferenceFactory) (deref jsize_NullServiceReferenceFactory))
    (NullServiceReferenceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullServiceReferenceFactory__s_getInstance_0 -> i64
fn NullServiceReferenceFactory__s_getInstance_0 ()
    returning i64
    (NullServiceReferenceFactory__clinit)
    return (NullServiceReferenceFactory__sget_instance)


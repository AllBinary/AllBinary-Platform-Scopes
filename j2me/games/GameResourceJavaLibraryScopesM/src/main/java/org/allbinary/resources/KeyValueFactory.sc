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
# jpackage org.allbinary.resources
# jclass KeyValueFactory extends Object
# jfield KeyValueFactory MAP
global KeyValueFactory__sinit = 0:i64
global KeyValueFactory__sv_instance = 0:i64
# jsig KeyValueFactory__sget_instance -> i64
fn KeyValueFactory__sget_instance ()
    returning i64
    (KeyValueFactory__clinit)
    return (deref KeyValueFactory__sv_instance)
# jsig KeyValueFactory__sset_instance i64 -> i64
fn KeyValueFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (KeyValueFactory__clinit)
    KeyValueFactory__sv_instance = v
    return v
# jsig KeyValueFactory__clinit -> i64
fn KeyValueFactory__clinit ()
    returning i64
    if ((deref KeyValueFactory__sinit) != 0:i64)
        return 0:i64
    KeyValueFactory__sinit = 1:i64
    (Object__clinit)
    KeyValueFactory__sv_instance = (KeyValueFactory__new_0)
    return 0:i64
# jsig KeyValueFactory__initFields i64 -> i64
fn KeyValueFactory__initFields (this)
    returning i64
    let this = (jI this)
    (KeyValueFactory__uset_MAP this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValueFactory__init_0 i64 -> i64
fn KeyValueFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (KeyValueFactory__initFields this)
# jsig KeyValueFactory__new_0 -> i64
fn KeyValueFactory__new_0 ()
    returning i64
    (KeyValueFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeyValueFactory) (deref jsize_KeyValueFactory))
    (KeyValueFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyValueFactory__s_getInstance_0 -> i64
fn KeyValueFactory__s_getInstance_0 ()
    returning i64
    (KeyValueFactory__clinit)
    return (KeyValueFactory__sget_instance)
# jsig KeyValueFactory__m_get_1__pS i64 i64 -> i64
fn KeyValueFactory__m_get_1__pS (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jnot (jm_containsKey_1__hO__xAny (KeyValueFactory__uget_MAP this) (deref l_key))))
        return (deref l_key)
    return (jm_get_1__hO__xAny (KeyValueFactory__uget_MAP this) (deref l_key))


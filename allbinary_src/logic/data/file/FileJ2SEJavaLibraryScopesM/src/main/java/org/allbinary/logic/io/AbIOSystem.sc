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
# jpackage org.allbinary.logic.io
# jclass AbIOSystem extends Object
# jfield AbIOSystem type
global AbIOSystem__sinit = 0:i64
global AbIOSystem__sv_instance = 0:i64
# jsig AbIOSystem__sget_instance -> i64
fn AbIOSystem__sget_instance ()
    returning i64
    (AbIOSystem__clinit)
    return (deref AbIOSystem__sv_instance)
# jsig AbIOSystem__sset_instance i64 -> i64
fn AbIOSystem__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbIOSystem__clinit)
    AbIOSystem__sv_instance = v
    return v
# jsig AbIOSystem__clinit -> i64
fn AbIOSystem__clinit ()
    returning i64
    if ((deref AbIOSystem__sinit) != 0:i64)
        return 0:i64
    AbIOSystem__sinit = 1:i64
    (Object__clinit)
    AbIOSystem__sv_instance = (AbIOSystem__new_0)
    return 0:i64
# jsig AbIOSystem__initFields i64 -> i64
fn AbIOSystem__initFields (this)
    returning i64
    let this = (jI this)
    (AbIOSystem__uset_type this (jr_str "java.io"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbIOSystem__init_0 i64 -> i64
fn AbIOSystem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbIOSystem__initFields this)
# jsig AbIOSystem__new_0 -> i64
fn AbIOSystem__new_0 ()
    returning i64
    (AbIOSystem__clinit)
    local this : i64 = (jnew (deref jcid_AbIOSystem) (deref jsize_AbIOSystem))
    (AbIOSystem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbIOSystem__s_getInstance_0 -> i64
fn AbIOSystem__s_getInstance_0 ()
    returning i64
    (AbIOSystem__clinit)
    return (AbIOSystem__sget_instance)
# jsig AbIOSystem__m_getType_0 i64 -> i64
fn AbIOSystem__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (AbIOSystem__uget_type this)
# jsig AbIOSystem__m_isType_1__pS i64 i64 -> i64
fn AbIOSystem__m_isType_1__pS (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    if (jt (jb ((jm_compareTo_1__hS (AbIOSystem__uget_type this) (deref l_type)) == 0:i64)))
        return 1:i64
    else
        return 0:i64


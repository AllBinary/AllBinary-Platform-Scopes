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
# jpackage org.allbinary.business.installer
# jclass Portion extends Object
# jfield Portion current total
global Portion__sinit = 0:i64
# jsig Portion__clinit -> i64
fn Portion__clinit ()
    returning i64
    if ((deref Portion__sinit) != 0:i64)
        return 0:i64
    Portion__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Portion__initFields i64 -> i64
fn Portion__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Portion__init_1 i64 i64 -> i64
fn Portion__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Portion__initFields this)
    (Portion__uset_current this (jm_get_1__hS (deref l_hashMap) (jr_str "current")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Portion__uset_total this (jm_get_1__hS (deref l_hashMap) (jr_str "total")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Portion__new_1 i64 -> i64
fn Portion__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (Portion__clinit)
    local this : i64 = (jnew (deref jcid_Portion) (deref jsize_Portion))
    (Portion__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Portion__m_getCurrent_0 i64 -> i64
fn Portion__m_getCurrent_0 (this)
    returning i64
    let this = (jI this)
    return (Portion__uget_current this)
# jsig Portion__m_getTotal_0 i64 -> i64
fn Portion__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (Portion__uget_total this)


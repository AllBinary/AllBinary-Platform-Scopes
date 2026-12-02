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
# jpackage org.allbinary.business.time
# jclass Time extends Object
# jfield Time timeLong
global Time__sinit = 0:i64
# jsig Time__clinit -> i64
fn Time__clinit ()
    returning i64
    if ((deref Time__sinit) != 0:i64)
        return 0:i64
    Time__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Time__initFields i64 -> i64
fn Time__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Time__init_1 i64 i64 -> i64
fn Time__init_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Time__initFields this)
    (Time__uset_timeLong this (Long__new_1 (deref l_time)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Time__new_1 i64 -> i64
fn Time__new_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (Time__clinit)
    local this : i64 = (jnew (deref jcid_Time) (deref jsize_Time))
    (Time__init_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Time__init_b_1 i64 i64 -> i64
fn Time__init_b_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Time__initFields this)
    (Time__uset_timeLong this (Long__new_1 (deref l_time)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Time__new_b_1 i64 -> i64
fn Time__new_b_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (Time__clinit)
    local this : i64 = (jnew (deref jcid_Time) (deref jsize_Time))
    (Time__init_b_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Time__m_getLong_0 i64 -> i64
fn Time__m_getLong_0 (this)
    returning i64
    let this = (jI this)
    return (Time__uget_timeLong this)
# jsig Time__m_getlong_0 i64 -> i64
fn Time__m_getlong_0 (this)
    returning i64
    let this = (jI this)
    return (jm_longValue_0 (Time__uget_timeLong this))
# jsig Time__m_toString_0 i64 -> i64
fn Time__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getLong_0 this))


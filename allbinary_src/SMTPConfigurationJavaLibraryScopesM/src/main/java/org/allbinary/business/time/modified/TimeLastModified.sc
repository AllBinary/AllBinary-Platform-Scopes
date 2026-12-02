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
# jpackage org.allbinary.business.time.modified
# jclass TimeLastModified extends Time
global TimeLastModified__sinit = 0:i64
# jsig TimeLastModified__clinit -> i64
fn TimeLastModified__clinit ()
    returning i64
    if ((deref TimeLastModified__sinit) != 0:i64)
        return 0:i64
    TimeLastModified__sinit = 1:i64
    (Time__clinit)
    return 0:i64
# jsig TimeLastModified__initFields i64 -> i64
fn TimeLastModified__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeLastModified__init_1 i64 i64 -> i64
fn TimeLastModified__init_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Time__init_1 this (Long__s_parseLong_1__hS (deref l_time)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeLastModified__initFields this)
    return 0:i64
# jsig TimeLastModified__new_1 i64 -> i64
fn TimeLastModified__new_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (TimeLastModified__clinit)
    local this : i64 = (jnew (deref jcid_TimeLastModified) (deref jsize_TimeLastModified))
    (TimeLastModified__init_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeLastModified__init_b_1 i64 i64 -> i64
fn TimeLastModified__init_b_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Time__init_1 this (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeLastModified__initFields this)
    return 0:i64
# jsig TimeLastModified__new_b_1 i64 -> i64
fn TimeLastModified__new_b_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (TimeLastModified__clinit)
    local this : i64 = (jnew (deref jcid_TimeLastModified) (deref jsize_TimeLastModified))
    (TimeLastModified__init_b_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


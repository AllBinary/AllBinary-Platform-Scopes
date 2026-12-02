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
# jpackage org.allbinary.business.time.created
# jclass TimeCreated extends Time
global TimeCreated__sinit = 0:i64
# jsig TimeCreated__clinit -> i64
fn TimeCreated__clinit ()
    returning i64
    if ((deref TimeCreated__sinit) != 0:i64)
        return 0:i64
    TimeCreated__sinit = 1:i64
    (Time__clinit)
    return 0:i64
# jsig TimeCreated__initFields i64 -> i64
fn TimeCreated__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeCreated__init_1 i64 i64 -> i64
fn TimeCreated__init_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Time__init_1 this (Long__s_parseLong_1__hS (deref l_time)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeCreated__initFields this)
    return 0:i64
# jsig TimeCreated__new_1 i64 -> i64
fn TimeCreated__new_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (TimeCreated__clinit)
    local this : i64 = (jnew (deref jcid_TimeCreated) (deref jsize_TimeCreated))
    (TimeCreated__init_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeCreated__init_b_1 i64 i64 -> i64
fn TimeCreated__init_b_1 (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (Time__init_1 this (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeCreated__initFields this)
    return 0:i64
# jsig TimeCreated__new_b_1 i64 -> i64
fn TimeCreated__new_b_1 (p_time)
    returning i64
    let p_time = (jI p_time)
    (TimeCreated__clinit)
    local this : i64 = (jnew (deref jcid_TimeCreated) (deref jsize_TimeCreated))
    (TimeCreated__init_b_1 (deref this) p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


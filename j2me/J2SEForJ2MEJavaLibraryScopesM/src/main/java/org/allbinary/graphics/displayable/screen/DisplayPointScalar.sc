#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.graphics.displayable.screen
# jclass DisplayPointScalar extends Object
global DisplayPointScalar__sinit = 0:i64
global DisplayPointScalar__sv_instance = 0:i64
# jsig DisplayPointScalar__sget_instance -> i64
fn DisplayPointScalar__sget_instance ()
    returning i64
    (DisplayPointScalar__clinit)
    return (deref DisplayPointScalar__sv_instance)
# jsig DisplayPointScalar__sset_instance i64 -> i64
fn DisplayPointScalar__sset_instance (v)
    returning i64
    let v = (jI v)
    (DisplayPointScalar__clinit)
    DisplayPointScalar__sv_instance = v
    return v
# jsig DisplayPointScalar__clinit -> i64
fn DisplayPointScalar__clinit ()
    returning i64
    if ((deref DisplayPointScalar__sinit) != 0:i64)
        return 0:i64
    DisplayPointScalar__sinit = 1:i64
    (Object__clinit)
    DisplayPointScalar__sv_instance = (DisplayPointScalar__new_0)
    return 0:i64
# jsig DisplayPointScalar__initFields i64 -> i64
fn DisplayPointScalar__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplayPointScalar__s_getInstance_0 -> i64
fn DisplayPointScalar__s_getInstance_0 ()
    returning i64
    (DisplayPointScalar__clinit)
    return (DisplayPointScalar__sget_instance)
# jsig DisplayPointScalar__init_0 i64 -> i64
fn DisplayPointScalar__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayPointScalar__initFields this)
    return 0:i64
# jsig DisplayPointScalar__new_0 -> i64
fn DisplayPointScalar__new_0 ()
    returning i64
    (DisplayPointScalar__clinit)
    local this : i64 = (jnew (deref jcid_DisplayPointScalar) (deref jsize_DisplayPointScalar))
    (DisplayPointScalar__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisplayPointScalar__m_processX_1__pI i64 i64 -> i64
fn DisplayPointScalar__m_processX_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (deref l_value)
# jsig DisplayPointScalar__m_processY_1__pI i64 i64 -> i64
fn DisplayPointScalar__m_processY_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (deref l_value)
# jsig DisplayPointScalar__m_process_1__pO__xGPoint i64 i64 -> i64
fn DisplayPointScalar__m_process_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    return (deref l_point)


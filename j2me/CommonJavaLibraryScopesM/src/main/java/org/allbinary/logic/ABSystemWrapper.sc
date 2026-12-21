#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.logic
# jclass ABSystemWrapper extends Object
global ABSystemWrapper__sinit = 0:i64
global ABSystemWrapper__sv_instance = 0:i64
# jsig ABSystemWrapper__sget_instance -> i64
fn ABSystemWrapper__sget_instance ()
    returning i64
    (ABSystemWrapper__clinit)
    return (deref ABSystemWrapper__sv_instance)
# jsig ABSystemWrapper__sset_instance i64 -> i64
fn ABSystemWrapper__sset_instance (v)
    returning i64
    let v = (jI v)
    (ABSystemWrapper__clinit)
    ABSystemWrapper__sv_instance = v
    return v
# jsig ABSystemWrapper__clinit -> i64
fn ABSystemWrapper__clinit ()
    returning i64
    if ((deref ABSystemWrapper__sinit) != 0:i64)
        return 0:i64
    ABSystemWrapper__sinit = 1:i64
    (Object__clinit)
    ABSystemWrapper__sv_instance = (ABSystemWrapper__new_0)
    return 0:i64
# jsig ABSystemWrapper__initFields i64 -> i64
fn ABSystemWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABSystemWrapper__init_0 i64 -> i64
fn ABSystemWrapper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABSystemWrapper__initFields this)
# jsig ABSystemWrapper__new_0 -> i64
fn ABSystemWrapper__new_0 ()
    returning i64
    (ABSystemWrapper__clinit)
    local this : i64 = (jnew (deref jcid_ABSystemWrapper) (deref jsize_ABSystemWrapper))
    (ABSystemWrapper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABSystemWrapper__s_getInstance_0 -> i64
fn ABSystemWrapper__s_getInstance_0 ()
    returning i64
    (ABSystemWrapper__clinit)
    return (ABSystemWrapper__sget_instance)
# jsig ABSystemWrapper__m_arraycopy_5__pOIOII__xAny_int_Any_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ABSystemWrapper__m_arraycopy_5__pOIOII__xAny_int_Any_int_int (this p_src p_srcPos p_dest p_destPos p_length)
    returning i64
    let this = (jI this)
    let p_src = (jI p_src)
    let p_srcPos = (jI p_srcPos)
    let p_dest = (jI p_dest)
    let p_destPos = (jI p_destPos)
    let p_length = (jI p_length)
    local l_src : i64 = p_src
    local l_srcPos : i64 = p_srcPos
    local l_dest : i64 = p_dest
    local l_destPos : i64 = p_destPos
    local l_length : i64 = p_length
    (jr_arraycopy (deref l_src) (deref l_srcPos) (deref l_dest) (deref l_destPos) (deref l_length))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABSystemWrapper__m_currentTimeMillis_0 i64 -> i64
fn ABSystemWrapper__m_currentTimeMillis_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_currentTimeMillis_0)


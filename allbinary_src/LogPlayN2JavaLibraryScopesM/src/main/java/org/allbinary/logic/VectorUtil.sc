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
# jclass VectorUtil extends Object
global VectorUtil__sinit = 0:i64
global VectorUtil__sv_instance = 0:i64
# jsig VectorUtil__sget_instance -> i64
fn VectorUtil__sget_instance ()
    returning i64
    (VectorUtil__clinit)
    return (deref VectorUtil__sv_instance)
# jsig VectorUtil__sset_instance i64 -> i64
fn VectorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (VectorUtil__clinit)
    VectorUtil__sv_instance = v
    return v
# jsig VectorUtil__clinit -> i64
fn VectorUtil__clinit ()
    returning i64
    if ((deref VectorUtil__sinit) != 0:i64)
        return 0:i64
    VectorUtil__sinit = 1:i64
    (Object__clinit)
    VectorUtil__sv_instance = (VectorUtil__new_0)
    return 0:i64
# jsig VectorUtil__initFields i64 -> i64
fn VectorUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorUtil__init_0 i64 -> i64
fn VectorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VectorUtil__initFields this)
# jsig VectorUtil__new_0 -> i64
fn VectorUtil__new_0 ()
    returning i64
    (VectorUtil__clinit)
    local this : i64 = (jnew (deref jcid_VectorUtil) (deref jsize_VectorUtil))
    (VectorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorUtil__s_getInstance_0 -> i64
fn VectorUtil__s_getInstance_0 ()
    returning i64
    (VectorUtil__clinit)
    return (VectorUtil__sget_instance)
# jsig VectorUtil__m_getSize_1__pO__xAny i64 i64 -> i64
fn VectorUtil__m_getSize_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_vector : i64 = (deref l_anyType)
    return (jm_size_0 (deref l_vector))
# jsig VectorUtil__m_elementAt_2__pOI__xAny_int i64 i64 i64 -> i64
fn VectorUtil__m_elementAt_2__pOI__xAny_int (this p_anyType p_index)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_index = (jI p_index)
    local l_anyType : i64 = p_anyType
    local l_index : i64 = p_index
    local l_vector : i64 = (deref l_anyType)
    return (jm_elementAt_1__hI (deref l_vector) (deref l_index))


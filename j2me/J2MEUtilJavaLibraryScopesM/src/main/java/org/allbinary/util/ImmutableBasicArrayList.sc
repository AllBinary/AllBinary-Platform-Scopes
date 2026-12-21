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
# jpackage org.allbinary.util
# jclass ImmutableBasicArrayList extends BasicArrayListS
# jfield ImmutableBasicArrayList name
global ImmutableBasicArrayList__sinit = 0:i64
# jsig ImmutableBasicArrayList__clinit -> i64
fn ImmutableBasicArrayList__clinit ()
    returning i64
    if ((deref ImmutableBasicArrayList__sinit) != 0:i64)
        return 0:i64
    ImmutableBasicArrayList__sinit = 1:i64
    (BasicArrayListS__clinit)
    return 0:i64
# jsig ImmutableBasicArrayList__initFields i64 -> i64
fn ImmutableBasicArrayList__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImmutableBasicArrayList__init_2 i64 i64 i64 -> i64
fn ImmutableBasicArrayList__init_2 (this p_name p_size)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_size = (jI p_size)
    local l_name : i64 = p_name
    local l_size : i64 = p_size
    (BasicArrayListS__init_1 this (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImmutableBasicArrayList__initFields this)
    (ImmutableBasicArrayList__uset_name this (deref l_name))
    return 0:i64
# jsig ImmutableBasicArrayList__new_2 i64 i64 -> i64
fn ImmutableBasicArrayList__new_2 (p_name p_size)
    returning i64
    let p_name = (jI p_name)
    let p_size = (jI p_size)
    (ImmutableBasicArrayList__clinit)
    local this : i64 = (jnew (deref jcid_ImmutableBasicArrayList) (deref jsize_ImmutableBasicArrayList))
    (ImmutableBasicArrayList__init_2 (deref this) p_name p_size)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImmutableBasicArrayList__m_add_1__pO__xAny i64 i64 -> i64
fn ImmutableBasicArrayList__m_add_1__pO__xAny (this p_e)
    returning i64
    let this = (jI this)
    let p_e = (jI p_e)
    local l_e : i64 = p_e
    (ForcedLogUtil__s_log_2__hSO (ImmutableBasicArrayList__uget_name this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig ImmutableBasicArrayList__m_addAt_2__pIO__xint_Any i64 i64 i64 -> i64
fn ImmutableBasicArrayList__m_addAt_2__pIO__xint_Any (this p_index p_element)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_element = (jI p_element)
    local l_index : i64 = p_index
    local l_element : i64 = p_element
    (ForcedLogUtil__s_log_2__hSO (ImmutableBasicArrayList__uget_name this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImmutableBasicArrayList__m_toString_0 i64 -> i64
fn ImmutableBasicArrayList__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (ImmutableBasicArrayList__uget_name this)


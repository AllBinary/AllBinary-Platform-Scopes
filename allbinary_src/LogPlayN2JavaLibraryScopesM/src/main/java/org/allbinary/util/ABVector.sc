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
# jpackage org.allbinary.util
# jclass ABVector extends Vector
global ABVector__sinit = 0:i64
# jsig ABVector__clinit -> i64
fn ABVector__clinit ()
    returning i64
    if ((deref ABVector__sinit) != 0:i64)
        return 0:i64
    ABVector__sinit = 1:i64
    (Vector__clinit)
    return 0:i64
# jsig ABVector__initFields i64 -> i64
fn ABVector__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABVector__init_0 i64 -> i64
fn ABVector__init_0 (this)
    returning i64
    let this = (jI this)
    (Vector__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABVector__initFields this)
# jsig ABVector__new_0 -> i64
fn ABVector__new_0 ()
    returning i64
    (ABVector__clinit)
    local this : i64 = (jnew (deref jcid_ABVector) (deref jsize_ABVector))
    (ABVector__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABVector__m_ensureCapacity_1__pI i64 i64 -> i64
fn ABVector__m_ensureCapacity_1__pI (this p_minCapacity)
    returning i64
    let this = (jI this)
    let p_minCapacity = (jI p_minCapacity)
    local l_minCapacity : i64 = p_minCapacity
    (Vector__m_ensureCapacity_1__hI this (deref l_minCapacity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_capacity_0 i64 -> i64
fn ABVector__m_capacity_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_capacity_0 this)
# jsig ABVector__m_size_0 i64 -> i64
fn ABVector__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_size_0 this)
# jsig ABVector__m_isEmpty_0 i64 -> i64
fn ABVector__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_isEmpty_0 this)
# jsig ABVector__m_contains_1__pO__xAny i64 i64 -> i64
fn ABVector__m_contains_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_contains_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_indexOf_1__pO__xAny i64 i64 -> i64
fn ABVector__m_indexOf_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_indexOf_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_lastIndexOf_1__pO__xAny i64 i64 -> i64
fn ABVector__m_lastIndexOf_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_lastIndexOf_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_elementAt_1__pI i64 i64 -> i64
fn ABVector__m_elementAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (Vector__m_elementAt_1__hI this (deref l_index))
# jsig ABVector__m_firstElement_0 i64 -> i64
fn ABVector__m_firstElement_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_firstElement_0 this)
# jsig ABVector__m_lastElement_0 i64 -> i64
fn ABVector__m_lastElement_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_lastElement_0 this)
# jsig ABVector__m_setElementAt_2__pOI__xE_int i64 i64 i64 -> i64
fn ABVector__m_setElementAt_2__pOI__xE_int (this p_obj p_index)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    let p_index = (jI p_index)
    local l_obj : i64 = p_obj
    local l_index : i64 = p_index
    (Vector__m_setElementAt_2__hOI__xE_int this (deref l_obj) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_removeElementAt_1__pI i64 i64 -> i64
fn ABVector__m_removeElementAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (Vector__m_removeElementAt_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_addElement_1__pO__xE i64 i64 -> i64
fn ABVector__m_addElement_1__pO__xE (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    (Vector__m_addElement_1__hO__xE this (deref l_obj))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_insertElementAt_2__pOI__xE_int i64 i64 i64 -> i64
fn ABVector__m_insertElementAt_2__pOI__xE_int (this p_obj p_index)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    let p_index = (jI p_index)
    local l_obj : i64 = p_obj
    local l_index : i64 = p_index
    (Vector__m_insertElementAt_2__hOI__xE_int this (deref l_obj) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_removeElement_1__pO__xAny i64 i64 -> i64
fn ABVector__m_removeElement_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_removeElement_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_removeAllElements_0 i64 -> i64
fn ABVector__m_removeAllElements_0 (this)
    returning i64
    let this = (jI this)
    (Vector__m_removeAllElements_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_clone_0 i64 -> i64
fn ABVector__m_clone_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_clone_0 this)
# jsig ABVector__m_toArray_0 i64 -> i64
fn ABVector__m_toArray_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_toArray_0 this)
# jsig ABVector__m_set_2__pIO__xint_E i64 i64 i64 -> i64
fn ABVector__m_set_2__pIO__xint_E (this p_index p_element)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_element = (jI p_element)
    local l_index : i64 = p_index
    local l_element : i64 = p_element
    return (Vector__m_set_2__hIO__xint_E this (deref l_index) (deref l_element))
# jsig ABVector__m_add_1__pO__xE i64 i64 -> i64
fn ABVector__m_add_1__pO__xE (this p_element)
    returning i64
    let this = (jI this)
    let p_element = (jI p_element)
    local l_element : i64 = p_element
    return (Vector__m_add_1__hO__xE this (deref l_element))
# jsig ABVector__m_remove_1__pO__xAny i64 i64 -> i64
fn ABVector__m_remove_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_remove_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_add_2__pIO__xint_E i64 i64 i64 -> i64
fn ABVector__m_add_2__pIO__xint_E (this p_index p_element)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_element = (jI p_element)
    local l_index : i64 = p_index
    local l_element : i64 = p_element
    (Vector__m_add_2__hIO__xint_E this (deref l_index) (deref l_element))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_remove_1__pI i64 i64 -> i64
fn ABVector__m_remove_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (Vector__m_remove_1__hI this (deref l_index))
# jsig ABVector__m_clear_0 i64 -> i64
fn ABVector__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (Vector__m_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABVector__m_equals_1__pO__xAny i64 i64 -> i64
fn ABVector__m_equals_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Vector__m_equals_1__hO__xAny this (deref l_obj))
# jsig ABVector__m_hashCode_0 i64 -> i64
fn ABVector__m_hashCode_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_hashCode_0 this)
# jsig ABVector__m_toString_0 i64 -> i64
fn ABVector__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Vector__m_toString_0 this)
# jsig ABVector__m_removeRange_2__pII i64 i64 i64 -> i64
fn ABVector__m_removeRange_2__pII (this p_fromIndex p_toIndex)
    returning i64
    let this = (jI this)
    let p_fromIndex = (jI p_fromIndex)
    let p_toIndex = (jI p_toIndex)
    local l_fromIndex : i64 = p_fromIndex
    local l_toIndex : i64 = p_toIndex
    (Vector__m_removeRange_2__hII this (deref l_fromIndex) (deref l_toIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


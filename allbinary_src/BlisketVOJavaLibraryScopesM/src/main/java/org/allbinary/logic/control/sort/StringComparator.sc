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
# jpackage org.allbinary.logic.control.sort
# jclass StringComparator extends Object implements Comparator
global StringComparator__sinit = 0:i64
# jsig StringComparator__clinit -> i64
fn StringComparator__clinit ()
    returning i64
    if ((deref StringComparator__sinit) != 0:i64)
        return 0:i64
    StringComparator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StringComparator__initFields i64 -> i64
fn StringComparator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StringComparator__init_0 i64 -> i64
fn StringComparator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringComparator__initFields this)
    return 0:i64
# jsig StringComparator__new_0 -> i64
fn StringComparator__new_0 ()
    returning i64
    (StringComparator__clinit)
    local this : i64 = (jnew (deref jcid_StringComparator) (deref jsize_StringComparator))
    (StringComparator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringComparator__m_compare_2__pOO__xAny_Any i64 i64 i64 -> i64
fn StringComparator__m_compare_2__pOO__xAny_Any (this p_anyType p_object2)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_object2 = (jI p_object2)
    local l_anyType : i64 = p_anyType
    local l_object2 : i64 = p_object2
    local l_string : i64 = (deref l_anyType)
    local l_string2 : i64 = (deref l_object2)
    return (jm_compareTo_1__hS (deref l_string) (deref l_string2))


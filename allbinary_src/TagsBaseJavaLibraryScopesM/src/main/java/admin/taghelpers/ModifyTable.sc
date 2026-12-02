#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage admin.taghelpers
# jclass ModifyTable extends Object implements ModifyTableInterface
# jfield ModifyTable commonStrings tagStrings
global ModifyTable__sinit = 0:i64
# jsig ModifyTable__clinit -> i64
fn ModifyTable__clinit ()
    returning i64
    if ((deref ModifyTable__sinit) != 0:i64)
        return 0:i64
    ModifyTable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ModifyTable__initFields i64 -> i64
fn ModifyTable__initFields (this)
    returning i64
    let this = (jI this)
    (ModifyTable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ModifyTable__uset_tagStrings this (TagStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTable__init_0 i64 -> i64
fn ModifyTable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModifyTable__initFields this)
# jsig ModifyTable__new_0 -> i64
fn ModifyTable__new_0 ()
    returning i64
    (ModifyTable__clinit)
    local this : i64 = (jnew (deref jcid_ModifyTable) (deref jsize_ModifyTable))
    (ModifyTable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModifyTable__m_insert_0 i64 -> i64
fn ModifyTable__m_insert_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTable__m_delete_0 i64 -> i64
fn ModifyTable__m_delete_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTable__m_update_0 i64 -> i64
fn ModifyTable__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


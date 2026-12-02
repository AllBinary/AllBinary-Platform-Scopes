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
# jclass Table extends Object implements TableInterface
# jfield Table commonStrings
global Table__sinit = 0:i64
# jsig Table__clinit -> i64
fn Table__clinit ()
    returning i64
    if ((deref Table__sinit) != 0:i64)
        return 0:i64
    Table__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Table__initFields i64 -> i64
fn Table__initFields (this)
    returning i64
    let this = (jI this)
    (Table__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__init_0 i64 -> i64
fn Table__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Table__initFields this)
# jsig Table__new_0 -> i64
fn Table__new_0 ()
    returning i64
    (Table__clinit)
    local this : i64 = (jnew (deref jcid_Table) (deref jsize_Table))
    (Table__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Table__m_drop_0 i64 -> i64
fn Table__m_drop_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_create_0 i64 -> i64
fn Table__m_create_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_restore_0 i64 -> i64
fn Table__m_restore_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_backup_0 i64 -> i64
fn Table__m_backup_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_insert_0 i64 -> i64
fn Table__m_insert_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_delete_0 i64 -> i64
fn Table__m_delete_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Table__m_update_0 i64 -> i64
fn Table__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


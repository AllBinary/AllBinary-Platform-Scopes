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
# jclass BasicTable extends Object implements BasicTableInterface
# jfield BasicTable commonStrings
global BasicTable__sinit = 0:i64
# jsig BasicTable__clinit -> i64
fn BasicTable__clinit ()
    returning i64
    if ((deref BasicTable__sinit) != 0:i64)
        return 0:i64
    BasicTable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicTable__initFields i64 -> i64
fn BasicTable__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTable__init_0 i64 -> i64
fn BasicTable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicTable__initFields this)
# jsig BasicTable__new_0 -> i64
fn BasicTable__new_0 ()
    returning i64
    (BasicTable__clinit)
    local this : i64 = (jnew (deref jcid_BasicTable) (deref jsize_BasicTable))
    (BasicTable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTable__m_drop_0 i64 -> i64
fn BasicTable__m_drop_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTable__m_create_0 i64 -> i64
fn BasicTable__m_create_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTable__m_restore_0 i64 -> i64
fn BasicTable__m_restore_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTable__m_backup_0 i64 -> i64
fn BasicTable__m_backup_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


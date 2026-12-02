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
# jpackage views.generic.inventory
# jclass InventorySearchLoopInfo extends Object
# jfield InventorySearchLoopInfo lastPage currentPage numberOfResultsOnCurrentPage numberOfResults CURRENT NUM LAST
global InventorySearchLoopInfo__sinit = 0:i64
# jsig InventorySearchLoopInfo__clinit -> i64
fn InventorySearchLoopInfo__clinit ()
    returning i64
    if ((deref InventorySearchLoopInfo__sinit) != 0:i64)
        return 0:i64
    InventorySearchLoopInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InventorySearchLoopInfo__initFields i64 -> i64
fn InventorySearchLoopInfo__initFields (this)
    returning i64
    let this = (jI this)
    (InventorySearchLoopInfo__uset_lastPage this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_currentPage this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_numberOfResultsOnCurrentPage this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_numberOfResults this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_CURRENT this (jr_str "current: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_NUM this (jr_str " num: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventorySearchLoopInfo__uset_LAST this (jr_str " last: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventorySearchLoopInfo__init_0 i64 -> i64
fn InventorySearchLoopInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventorySearchLoopInfo__initFields this)
# jsig InventorySearchLoopInfo__new_0 -> i64
fn InventorySearchLoopInfo__new_0 ()
    returning i64
    (InventorySearchLoopInfo__clinit)
    local this : i64 = (jnew (deref jcid_InventorySearchLoopInfo) (deref jsize_InventorySearchLoopInfo))
    (InventorySearchLoopInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventorySearchLoopInfo__m_toString_0 i64 -> i64
fn InventorySearchLoopInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventorySearchLoopInfo__uget_CURRENT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (InventorySearchLoopInfo__uget_currentPage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventorySearchLoopInfo__uget_NUM this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (InventorySearchLoopInfo__uget_numberOfResults this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventorySearchLoopInfo__uget_LAST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (InventorySearchLoopInfo__uget_lastPage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


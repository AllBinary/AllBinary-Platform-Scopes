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
# jpackage org.allbinary.graphics.color
# jclass BasicColorArrayIndexer extends Object
# jfield BasicColorArrayIndexer basicColorArray circularIndexUtil
global BasicColorArrayIndexer__sinit = 0:i64
# jsig BasicColorArrayIndexer__clinit -> i64
fn BasicColorArrayIndexer__clinit ()
    returning i64
    if ((deref BasicColorArrayIndexer__sinit) != 0:i64)
        return 0:i64
    BasicColorArrayIndexer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicColorArrayIndexer__initFields i64 -> i64
fn BasicColorArrayIndexer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicColorArrayIndexer__init_1 i64 i64 -> i64
fn BasicColorArrayIndexer__init_1 (this p_basicColorArray)
    returning i64
    let this = (jI this)
    let p_basicColorArray = (jI p_basicColorArray)
    local l_basicColorArray : i64 = p_basicColorArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorArrayIndexer__initFields this)
    (BasicColorArrayIndexer__uset_basicColorArray this (deref l_basicColorArray))
    (BasicColorArrayIndexer__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (jr_alen (BasicColorArrayIndexer__uget_basicColorArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorArrayIndexer__new_1 i64 -> i64
fn BasicColorArrayIndexer__new_1 (p_basicColorArray)
    returning i64
    let p_basicColorArray = (jI p_basicColorArray)
    (BasicColorArrayIndexer__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorArrayIndexer) (deref jsize_BasicColorArrayIndexer))
    (BasicColorArrayIndexer__init_1 (deref this) p_basicColorArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorArrayIndexer__m_next_0 i64 -> i64
fn BasicColorArrayIndexer__m_next_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (BasicColorArrayIndexer__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorArrayIndexer__m_get_0 i64 -> i64
fn BasicColorArrayIndexer__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (BasicColorArrayIndexer__uget_basicColorArray this) (jm_getIndex_0 (BasicColorArrayIndexer__uget_circularIndexUtil this)))
# jsig BasicColorArrayIndexer__m_getBasicColorArray_0 i64 -> i64
fn BasicColorArrayIndexer__m_getBasicColorArray_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColorArrayIndexer__uget_basicColorArray this)


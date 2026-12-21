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
# jpackage org.allbinary.logic.util.queue
# jclass BasicQueue extends Object
# jfield BasicQueue queueVector
global BasicQueue__sinit = 0:i64
# jsig BasicQueue__clinit -> i64
fn BasicQueue__clinit ()
    returning i64
    if ((deref BasicQueue__sinit) != 0:i64)
        return 0:i64
    BasicQueue__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicQueue__initFields i64 -> i64
fn BasicQueue__initFields (this)
    returning i64
    let this = (jI this)
    (BasicQueue__uset_queueVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicQueue__init_0 i64 -> i64
fn BasicQueue__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicQueue__initFields this)
    return 0:i64
# jsig BasicQueue__new_0 -> i64
fn BasicQueue__new_0 ()
    returning i64
    (BasicQueue__clinit)
    local this : i64 = (jnew (deref jcid_BasicQueue) (deref jsize_BasicQueue))
    (BasicQueue__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicQueue__m_offer_1__pO__xAny i64 i64 -> i64
fn BasicQueue__m_offer_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_add_1__hO__xAny (BasicQueue__uget_queueVector this) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig BasicQueue__m_remove_1__pO__xAny i64 i64 -> i64
fn BasicQueue__m_remove_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_remove_1__hO__xAny (BasicQueue__uget_queueVector this) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicQueue__m_removeLast_0 i64 -> i64
fn BasicQueue__m_removeLast_0 (this)
    returning i64
    let this = (jI this)
    local l_anyType : i64 = (jm_get_1__hI (BasicQueue__uget_queueVector this) (ji ((jm_size_0 (BasicQueue__uget_queueVector this)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xAny (BasicQueue__uget_queueVector this) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_anyType)


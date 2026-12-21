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
# jpackage org.allbinary.business.user.commerce.inventory.order
# jclass OrderProcessorUtil extends Object
# jfield OrderProcessorUtil ORDER_PROCESSED
global OrderProcessorUtil__sinit = 0:i64
global OrderProcessorUtil__sv_instance = 0:i64
# jsig OrderProcessorUtil__sget_instance -> i64
fn OrderProcessorUtil__sget_instance ()
    returning i64
    (OrderProcessorUtil__clinit)
    return (deref OrderProcessorUtil__sv_instance)
# jsig OrderProcessorUtil__sset_instance i64 -> i64
fn OrderProcessorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OrderProcessorUtil__clinit)
    OrderProcessorUtil__sv_instance = v
    return v
# jsig OrderProcessorUtil__clinit -> i64
fn OrderProcessorUtil__clinit ()
    returning i64
    if ((deref OrderProcessorUtil__sinit) != 0:i64)
        return 0:i64
    OrderProcessorUtil__sinit = 1:i64
    (Object__clinit)
    OrderProcessorUtil__sv_instance = (OrderProcessorUtil__new_0)
    return 0:i64
# jsig OrderProcessorUtil__initFields i64 -> i64
fn OrderProcessorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OrderProcessorUtil__uset_ORDER_PROCESSED this (jr_str "Order Processed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderProcessorUtil__init_0 i64 -> i64
fn OrderProcessorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OrderProcessorUtil__initFields this)
# jsig OrderProcessorUtil__new_0 -> i64
fn OrderProcessorUtil__new_0 ()
    returning i64
    (OrderProcessorUtil__clinit)
    local this : i64 = (jnew (deref jcid_OrderProcessorUtil) (deref jsize_OrderProcessorUtil))
    (OrderProcessorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderProcessorUtil__s_getInstance_0 -> i64
fn OrderProcessorUtil__s_getInstance_0 ()
    returning i64
    (OrderProcessorUtil__clinit)
    return (OrderProcessorUtil__sget_instance)
# jsig OrderProcessorUtil__m_process_2__pSO__xString_Order i64 i64 i64 -> i64
fn OrderProcessorUtil__m_process_2__pSO__xString_Order (this p_userName p_order)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_order = (jI p_order)
    local l_userName : i64 = p_userName
    local l_order : i64 = p_order
    local l_orderItems : i64 = (OrderItemsEntity__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHistory : i64 = (OrderHistoryEntity__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setId_1__hS (deref l_order) (jm_getNext_0 (OrderIdGenerator__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_insert_2 (deref l_orderItems) (deref l_userName) (jr_strOf (deref l_order)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_insert_2 (deref l_orderHistory) (deref l_userName) (jr_strOf (deref l_order)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OrderProcessorUtil__uget_ORDER_PROCESSED this)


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
# jpackage admin.taghelpers
# jclass PaymentProcessHelper extends TagHelper
# jfield PaymentProcessHelper paymentProcessorComponent
global PaymentProcessHelper__sinit = 0:i64
# jsig PaymentProcessHelper__clinit -> i64
fn PaymentProcessHelper__clinit ()
    returning i64
    if ((deref PaymentProcessHelper__sinit) != 0:i64)
        return 0:i64
    PaymentProcessHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig PaymentProcessHelper__initFields i64 -> i64
fn PaymentProcessHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentProcessHelper__init_2 i64 i64 i64 -> i64
fn PaymentProcessHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentProcessHelper__initFields this)
    local l_transformInfoInterface : i64 = (TransformInfoHttpFactory__s_getInstance_2__hOO__xHashMap_PageContext (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentProcessHelper__uset_paymentProcessorComponent this (PaymentProcessorComponent__new_1 (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentProcessHelper__new_2 i64 i64 -> i64
fn PaymentProcessHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (PaymentProcessHelper__clinit)
    local this : i64 = (jnew (deref jcid_PaymentProcessHelper) (deref jsize_PaymentProcessHelper))
    (PaymentProcessHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentProcessHelper__m_process_0 i64 -> i64
fn PaymentProcessHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_0 (PaymentProcessHelper__uget_paymentProcessorComponent this))


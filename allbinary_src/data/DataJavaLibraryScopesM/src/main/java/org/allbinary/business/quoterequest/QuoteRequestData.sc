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
# jpackage org.allbinary.business.quoterequest
# jclass QuoteRequestData extends Object
# jfield QuoteRequestData ID PROJECT_INFO CUSTOMER_COMMENTS BUDGET TIMEFRAME COMMENTS
global QuoteRequestData__sinit = 0:i64
global QuoteRequestData__sv_instance = 0:i64
# jsig QuoteRequestData__sget_instance -> i64
fn QuoteRequestData__sget_instance ()
    returning i64
    (QuoteRequestData__clinit)
    return (deref QuoteRequestData__sv_instance)
# jsig QuoteRequestData__sset_instance i64 -> i64
fn QuoteRequestData__sset_instance (v)
    returning i64
    let v = (jI v)
    (QuoteRequestData__clinit)
    QuoteRequestData__sv_instance = v
    return v
# jsig QuoteRequestData__clinit -> i64
fn QuoteRequestData__clinit ()
    returning i64
    if ((deref QuoteRequestData__sinit) != 0:i64)
        return 0:i64
    QuoteRequestData__sinit = 1:i64
    (Object__clinit)
    QuoteRequestData__sv_instance = (QuoteRequestData__new_0)
    return 0:i64
# jsig QuoteRequestData__initFields i64 -> i64
fn QuoteRequestData__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequestData__uset_ID this (jr_str "QUOTEREQUEST_ID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__uset_PROJECT_INFO this (jr_str "QUOTEREQUEST_PROJECT_INFO"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__uset_CUSTOMER_COMMENTS this (jr_str "QUOTEREQUEST_CUSTOMER_COMMENTS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__uset_BUDGET this (jr_str "QUOTEREQUEST_BUDGET"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__uset_TIMEFRAME this (jr_str "QUOTEREQUEST_TIMEFRAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__uset_COMMENTS this (jr_str "QUOTEREQUEST_COMMENTS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestData__s_getInstance_0 -> i64
fn QuoteRequestData__s_getInstance_0 ()
    returning i64
    (QuoteRequestData__clinit)
    return (QuoteRequestData__sget_instance)
# jsig QuoteRequestData__init_0 i64 -> i64
fn QuoteRequestData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestData__initFields this)
    return 0:i64
# jsig QuoteRequestData__new_0 -> i64
fn QuoteRequestData__new_0 ()
    returning i64
    (QuoteRequestData__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequestData) (deref jsize_QuoteRequestData))
    (QuoteRequestData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


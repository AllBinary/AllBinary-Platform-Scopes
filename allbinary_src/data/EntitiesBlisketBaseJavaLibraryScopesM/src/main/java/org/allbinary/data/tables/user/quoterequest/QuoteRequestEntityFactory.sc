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
# jpackage org.allbinary.data.tables.user.quoterequest
# jclass QuoteRequestEntityFactory extends Object
# jfield QuoteRequestEntityFactory logUtil
global QuoteRequestEntityFactory__sinit = 0:i64
global QuoteRequestEntityFactory__sv_instance = 0:i64
# jsig QuoteRequestEntityFactory__sget_instance -> i64
fn QuoteRequestEntityFactory__sget_instance ()
    returning i64
    (QuoteRequestEntityFactory__clinit)
    return (deref QuoteRequestEntityFactory__sv_instance)
# jsig QuoteRequestEntityFactory__sset_instance i64 -> i64
fn QuoteRequestEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (QuoteRequestEntityFactory__clinit)
    QuoteRequestEntityFactory__sv_instance = v
    return v
# jsig QuoteRequestEntityFactory__clinit -> i64
fn QuoteRequestEntityFactory__clinit ()
    returning i64
    if ((deref QuoteRequestEntityFactory__sinit) != 0:i64)
        return 0:i64
    QuoteRequestEntityFactory__sinit = 1:i64
    (Object__clinit)
    QuoteRequestEntityFactory__sv_instance = (QuoteRequestEntityFactory__new_0)
    return 0:i64
# jsig QuoteRequestEntityFactory__initFields i64 -> i64
fn QuoteRequestEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequestEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestEntityFactory__s_getInstance_0 -> i64
fn QuoteRequestEntityFactory__s_getInstance_0 ()
    returning i64
    (QuoteRequestEntityFactory__clinit)
    return (QuoteRequestEntityFactory__sget_instance)
# jsig QuoteRequestEntityFactory__init_0 i64 -> i64
fn QuoteRequestEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestEntityFactory__initFields this)
    return 0:i64
# jsig QuoteRequestEntityFactory__new_0 -> i64
fn QuoteRequestEntityFactory__new_0 ()
    returning i64
    (QuoteRequestEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequestEntityFactory) (deref jsize_QuoteRequestEntityFactory))
    (QuoteRequestEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequestEntityFactory__m_getQuoteRequestEntityInstance_0 i64 -> i64
fn QuoteRequestEntityFactory__m_getQuoteRequestEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (QuoteRequestEntity__new_0)


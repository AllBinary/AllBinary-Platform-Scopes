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
# jpackage org.allbinary.business.init.db
# jclass DbInitInfo extends DbConnectionInfo
global DbInitInfo__sinit = 0:i64
# jsig DbInitInfo__clinit -> i64
fn DbInitInfo__clinit ()
    returning i64
    if ((deref DbInitInfo__sinit) != 0:i64)
        return 0:i64
    DbInitInfo__sinit = 1:i64
    (DbConnectionInfo__clinit)
    return 0:i64
# jsig DbInitInfo__initFields i64 -> i64
fn DbInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DbInitInfo__init_2 i64 i64 i64 -> i64
fn DbInitInfo__init_2 (this p_initFileName p_read)
    returning i64
    let this = (jI this)
    let p_initFileName = (jI p_initFileName)
    let p_read = (jI p_read)
    local l_initFileName : i64 = p_initFileName
    local l_read : i64 = p_read
    (DbConnectionInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__initFields this)
    return 0:i64
# jsig DbInitInfo__new_2 i64 i64 -> i64
fn DbInitInfo__new_2 (p_initFileName p_read)
    returning i64
    let p_initFileName = (jI p_initFileName)
    let p_read = (jI p_read)
    (DbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_DbInitInfo) (deref jsize_DbInitInfo))
    (DbInitInfo__init_2 (deref this) p_initFileName p_read)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DbInitInfo__m_getUrl_0 i64 -> i64
fn DbInitInfo__m_getUrl_0 (this)
    returning i64
    let this = (jI this)
    local l_url : i64 = (DbConnectionInfo__m_getUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Url: ") (deref l_url)) this (jr_str "getUrl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_url)
# jsig DbInitInfo__m_write_0 i64 -> i64
fn DbInitInfo__m_write_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DbInitInfo__m_load_0 i64 -> i64
fn DbInitInfo__m_load_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DbInitInfo__m_setHasRead_1__pZ i64 i64 -> i64
fn DbInitInfo__m_setHasRead_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64


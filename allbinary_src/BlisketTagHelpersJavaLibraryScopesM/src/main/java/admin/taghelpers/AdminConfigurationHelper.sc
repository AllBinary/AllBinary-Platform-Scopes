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
# jclass AdminConfigurationHelper extends BasicTable
# jfield AdminConfigurationHelper logUtil
global AdminConfigurationHelper__sinit = 0:i64
# jsig AdminConfigurationHelper__clinit -> i64
fn AdminConfigurationHelper__clinit ()
    returning i64
    if ((deref AdminConfigurationHelper__sinit) != 0:i64)
        return 0:i64
    AdminConfigurationHelper__sinit = 1:i64
    (BasicTable__clinit)
    return 0:i64
# jsig AdminConfigurationHelper__initFields i64 -> i64
fn AdminConfigurationHelper__initFields (this)
    returning i64
    let this = (jI this)
    (AdminConfigurationHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationHelper__init_2 i64 i64 i64 -> i64
fn AdminConfigurationHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (BasicTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfigurationHelper__initFields this)
    return 0:i64
# jsig AdminConfigurationHelper__new_2 i64 i64 -> i64
fn AdminConfigurationHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (AdminConfigurationHelper__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfigurationHelper) (deref jsize_AdminConfigurationHelper))
    (AdminConfigurationHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminConfigurationHelper__m_create_0 i64 -> i64
fn AdminConfigurationHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "No Imp")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationHelper__m_drop_0 i64 -> i64
fn AdminConfigurationHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "No Imp")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (AdminConfigurationHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationHelper__uget_commonStrings this)) this (jgetf_DROP (AdminConfigurationHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationHelper__m_restore_0 i64 -> i64
fn AdminConfigurationHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "No Imp")
        return (deref l_success)
# jsig AdminConfigurationHelper__m_backup_0 i64 -> i64
fn AdminConfigurationHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Backup Successful")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass AdminConfigurationRequestHelper extends ModifyTable
# jfield AdminConfigurationRequestHelper logUtil request
global AdminConfigurationRequestHelper__sinit = 0:i64
# jsig AdminConfigurationRequestHelper__clinit -> i64
fn AdminConfigurationRequestHelper__clinit ()
    returning i64
    if ((deref AdminConfigurationRequestHelper__sinit) != 0:i64)
        return 0:i64
    AdminConfigurationRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig AdminConfigurationRequestHelper__initFields i64 -> i64
fn AdminConfigurationRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (AdminConfigurationRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationRequestHelper__init_2 i64 i64 i64 -> i64
fn AdminConfigurationRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfigurationRequestHelper__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AdminConfigurationRequestHelper__uget_logUtil this) (jgetf_CONSTRUCTOR (AdminConfigurationRequestHelper__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AdminConfigurationRequestHelper__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (AdminConfigurationRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationRequestHelper__new_2 i64 i64 -> i64
fn AdminConfigurationRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (AdminConfigurationRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfigurationRequestHelper) (deref jsize_AdminConfigurationRequestHelper))
    (AdminConfigurationRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminConfigurationRequestHelper__m_insert_0 i64 -> i64
fn AdminConfigurationRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationRequestHelper__uget_logUtil this) (jgetf_START (AdminConfigurationRequestHelper__uget_commonStrings this)) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_success : i64 = (jr_str "Successfully inserted AdminConfiguration")
        local l_adminConfigurationInterface : i64 = (AdminConfiguration__new_1 (AdminConfigurationRequestHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_0 (deref l_adminConfigurationInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to created AdminConfiguration")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationRequestHelper__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationRequestHelper__m_delete_0 i64 -> i64
fn AdminConfigurationRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully deleted AdminConfiguration")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfigurationRequestHelper__m_update_0 i64 -> i64
fn AdminConfigurationRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Updated AdminConfiguration Successful")
        local l_adminConfigurationInterface : i64 = (AdminConfiguration__new_1 (AdminConfigurationRequestHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminConfigurationRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdminConfigurationRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (AdminConfigurationRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


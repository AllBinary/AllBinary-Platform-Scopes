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
# jpackage taghelpers.transform.info
# jclass TransformInfoHelper extends BasicTable
# jfield TransformInfoHelper logUtil portion
global TransformInfoHelper__sinit = 0:i64
# jsig TransformInfoHelper__clinit -> i64
fn TransformInfoHelper__clinit ()
    returning i64
    if ((deref TransformInfoHelper__sinit) != 0:i64)
        return 0:i64
    TransformInfoHelper__sinit = 1:i64
    (BasicTable__clinit)
    return 0:i64
# jsig TransformInfoHelper__initFields i64 -> i64
fn TransformInfoHelper__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHelper__init_2 i64 i64 i64 -> i64
fn TransformInfoHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (BasicTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHelper__initFields this)
    (TransformInfoHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHelper__new_2 i64 i64 -> i64
fn TransformInfoHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHelper__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHelper) (deref jsize_TransformInfoHelper))
    (TransformInfoHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHelper__m_drop_0 i64 -> i64
fn TransformInfoHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_dropTable_0 (TransformInfoEntityBuilder__s_getInstance_0))
# jsig TransformInfoHelper__m_create_0 i64 -> i64
fn TransformInfoHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_createTable_0 (TransformInfoEntityBuilder__s_getInstance_0))
# jsig TransformInfoHelper__m_restore_0 i64 -> i64
fn TransformInfoHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (TransformInfoEntityBuilder__s_getInstance_0) (TransformInfoHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoHelper__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHelper__m_backup_0 i64 -> i64
fn TransformInfoHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Backup Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (TransformInfoEntityBuilder__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoHelper__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


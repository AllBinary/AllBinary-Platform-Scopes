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
# jclass UserHelper extends Table
# jfield UserHelper logUtil hashMap pageContext request path portion
global UserHelper__sinit = 0:i64
# jsig UserHelper__clinit -> i64
fn UserHelper__clinit ()
    returning i64
    if ((deref UserHelper__sinit) != 0:i64)
        return 0:i64
    UserHelper__sinit = 1:i64
    (Table__clinit)
    return 0:i64
# jsig UserHelper__initFields i64 -> i64
fn UserHelper__initFields (this)
    returning i64
    let this = (jI this)
    (UserHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__init_2 i64 i64 i64 -> i64
fn UserHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Table__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserHelper__initFields this)
    (UserHelper__uset_hashMap this (deref l_hashMap))
    (UserHelper__uset_pageContext this (deref l_pageContext))
    (UserHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserHelper__uset_path this (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__new_2 i64 i64 -> i64
fn UserHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (UserHelper__clinit)
    local this : i64 = (jnew (deref jcid_UserHelper) (deref jsize_UserHelper))
    (UserHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserHelper__m_delete_0 i64 -> i64
fn UserHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_requestHashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (UserHelper__uget_request this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_userName : i64 = (UserName__new_1 (deref l_requestHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_deleteWhere_2__hSS (UserEntityFactory__s_getInstance_0) (UserData__sget_USERNAME) (jm_get_0 (deref l_userName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Successfully Removed the user with "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_USERNAME))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "="))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_get_0 (deref l_userName)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " from to the user table"))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to remove user with ") (UserData__sget_USERNAME)) (jr_str " from User table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_insert_0 i64 -> i64
fn UserHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_userInterface : i64 = (NewUserFactory__s_getInstance_2__hOO (UserHelper__uget_request this) (UserHelper__uget_hashMap this))
        if ((deref jexc) != 0:i64)
            break;
        local l_enable : i64 = (jm_get_1__hS (UserHelper__uget_hashMap this) (jgetf_ENABLE (EntryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_enable))))
            (jm_setEnable_1__hS (deref l_userInterface) (deref l_enable))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_values : i64 = (jm_toVector_0 (deref l_userInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (UserEntityFactory__s_getInstance_0) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "New User Successfully added to the Users Table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "add()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add User")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "add()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_update_0 i64 -> i64
fn UserHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_user : i64 = (NewUserFactory__s_getInstance_2__hOO (UserHelper__uget_request this) (UserHelper__uget_hashMap this))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (jm_toHashMap_0 (deref l_user))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_2__hSO__xString_HashMap (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (deref l_user)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "New User Successfully added to the Users Table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add User")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_drop_0 i64 -> i64
fn UserHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_dropTable_0 (UserEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (UserHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop user table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jgetf_DROP (UserHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_create_0 i64 -> i64
fn UserHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_createTable_0 (UserEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create user table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_restore_0 i64 -> i64
fn UserHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (UserEntityFactory__s_getInstance_0) (UserHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserHelper__m_backup_0 i64 -> i64
fn UserHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (UserEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserHelper__uget_logUtil this) (jgetf_EXCEPTION (UserHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


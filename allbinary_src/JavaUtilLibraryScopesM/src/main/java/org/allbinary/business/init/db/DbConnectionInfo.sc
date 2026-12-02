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
# jclass DbConnectionInfo extends Object implements DatabaseConnectionInfoInterface
# jfield DbConnectionInfo jdbcDriver name userName password schema server port url host SCHEMA_SEP USER_NAME_KEY PASSWORD_KEY
global DbConnectionInfo__sinit = 0:i64
# jsig DbConnectionInfo__clinit -> i64
fn DbConnectionInfo__clinit ()
    returning i64
    if ((deref DbConnectionInfo__sinit) != 0:i64)
        return 0:i64
    DbConnectionInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DbConnectionInfo__initFields i64 -> i64
fn DbConnectionInfo__initFields (this)
    returning i64
    let this = (jI this)
    (DbConnectionInfo__uset_SCHEMA_SEP this (jr_str "://"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbConnectionInfo__uset_USER_NAME_KEY this (jr_str "?user="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbConnectionInfo__uset_PASSWORD_KEY this (jr_str "&password="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__init_0 i64 -> i64
fn DbConnectionInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbConnectionInfo__initFields this)
    return 0:i64
# jsig DbConnectionInfo__new_0 -> i64
fn DbConnectionInfo__new_0 ()
    returning i64
    (DbConnectionInfo__clinit)
    local this : i64 = (jnew (deref jcid_DbConnectionInfo) (deref jsize_DbConnectionInfo))
    (DbConnectionInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DbConnectionInfo__m_updateUrl_0 i64 -> i64
fn DbConnectionInfo__m_updateUrl_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateHost_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getHost_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getUserNameKey_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getUserName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getPasswordKey_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getPassword_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbConnectionInfo__uset_url this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_getUrl_0 i64 -> i64
fn DbConnectionInfo__m_getUrl_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_url this)
# jsig DbConnectionInfo__m_getJdbcDriver_0 i64 -> i64
fn DbConnectionInfo__m_getJdbcDriver_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_jdbcDriver this)
# jsig DbConnectionInfo__m_getName_0 i64 -> i64
fn DbConnectionInfo__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_name this)
# jsig DbConnectionInfo__m_getUserName_0 i64 -> i64
fn DbConnectionInfo__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_userName this)
# jsig DbConnectionInfo__m_getPassword_0 i64 -> i64
fn DbConnectionInfo__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_password this)
# jsig DbConnectionInfo__m_updateHost_0 i64 -> i64
fn DbConnectionInfo__m_updateHost_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getSchema_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DbConnectionInfo__uget_SCHEMA_SEP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getServer_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getPort_0 this) != 0:i64))) and (jt (jb ((jm_length_0 (jm_getPort_0 this)) > 1:i64))))))
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getPort_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbConnectionInfo__uset_host this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_getHost_0 i64 -> i64
fn DbConnectionInfo__m_getHost_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_host this)
# jsig DbConnectionInfo__m_getSchema_0 i64 -> i64
fn DbConnectionInfo__m_getSchema_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_schema this)
# jsig DbConnectionInfo__m_getServer_0 i64 -> i64
fn DbConnectionInfo__m_getServer_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_server this)
# jsig DbConnectionInfo__m_getPort_0 i64 -> i64
fn DbConnectionInfo__m_getPort_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_port this)
# jsig DbConnectionInfo__m_setJdbcDriver_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setJdbcDriver_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_jdbcDriver this (deref l_value))
    return 0:i64
# jsig DbConnectionInfo__m_setName_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_name this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_setUserName_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_userName this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_setPassword_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_password this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_setSchema_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setSchema_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_schema this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_setServer_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setServer_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_server this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_setPort_1__pS i64 i64 -> i64
fn DbConnectionInfo__m_setPort_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbConnectionInfo__uset_port this (deref l_value))
    (jm_updateUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbConnectionInfo__m_getUserNameKey_0 i64 -> i64
fn DbConnectionInfo__m_getUserNameKey_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_USER_NAME_KEY this)
# jsig DbConnectionInfo__m_getPasswordKey_0 i64 -> i64
fn DbConnectionInfo__m_getPasswordKey_0 (this)
    returning i64
    let this = (jI this)
    return (DbConnectionInfo__uget_PASSWORD_KEY this)


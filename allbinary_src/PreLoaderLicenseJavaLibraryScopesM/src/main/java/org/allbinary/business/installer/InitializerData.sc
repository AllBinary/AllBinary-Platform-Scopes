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
# jpackage org.allbinary.business.installer
# jclass InitializerData extends Object
# jfield InitializerData DBUSER DBPASSWORD ADMINJDBCDRIVER ADMINSCHEMA ADMINSERVER ADMINPORT CUSTOMERJDBCDRIVER CUSTOMERNAME CUSTOMERUSERNAME CUSTOMERPASSWORD CUSTOMERSCHEMA CUSTOMERSERVER CUSTOMERPORT HISTORYJDBCDRIVER HISTORYNAME HISTORYUSERNAME HISTORYPASSWORD HISTORYSCHEMA HISTORYSERVER HISTORYPORT LOGJDBCDRIVER LOGNAME LOGUSERNAME LOGPASSWORD LOGSCHEMA LOGSERVER LOGPORT INVENTORYJDBCDRIVER INVENTORYNAME INVENTORYUSERNAME INVENTORYPASSWORD INVENTORYSCHEMA INVENTORYSERVER INVENTORYPORT STATICPAGESJDBCDRIVER STATICPAGESNAME STATICPAGESUSERNAME STATICPAGESPASSWORD STATICPAGESSCHEMA STATICPAGESSERVER STATICPAGESPORT
global InitializerData__sinit = 0:i64
global InitializerData__sv_instance = 0:i64
# jsig InitializerData__sget_instance -> i64
fn InitializerData__sget_instance ()
    returning i64
    (InitializerData__clinit)
    return (deref InitializerData__sv_instance)
# jsig InitializerData__sset_instance i64 -> i64
fn InitializerData__sset_instance (v)
    returning i64
    let v = (jI v)
    (InitializerData__clinit)
    InitializerData__sv_instance = v
    return v
# jsig InitializerData__clinit -> i64
fn InitializerData__clinit ()
    returning i64
    if ((deref InitializerData__sinit) != 0:i64)
        return 0:i64
    InitializerData__sinit = 1:i64
    (Object__clinit)
    InitializerData__sv_instance = (InitializerData__new_0)
    return 0:i64
# jsig InitializerData__initFields i64 -> i64
fn InitializerData__initFields (this)
    returning i64
    let this = (jI this)
    (InitializerData__uset_DBUSER this (jr_str "DBUSER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_DBPASSWORD this (jr_str "DBPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_ADMINJDBCDRIVER this (jr_str "ADMIN_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_ADMINSCHEMA this (jr_str "ADMINSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_ADMINSERVER this (jr_str "ADMINSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_ADMINPORT this (jr_str "ADMINPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERJDBCDRIVER this (jr_str "CUSTOMER_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERNAME this (jr_str "CUSTOMERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERUSERNAME this (jr_str "CUSTOMERUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERPASSWORD this (jr_str "CUSTOMERPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERSCHEMA this (jr_str "CUSTOMERSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERSERVER this (jr_str "CUSTOMERSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_CUSTOMERPORT this (jr_str "CUSTOMERPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYJDBCDRIVER this (jr_str "HISTORY_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYNAME this (jr_str "HISTORYNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYUSERNAME this (jr_str "HISTORYUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYPASSWORD this (jr_str "HISTORYPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYSCHEMA this (jr_str "HISTORYSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYSERVER this (jr_str "HISTORYSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_HISTORYPORT this (jr_str "HISTORYPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGJDBCDRIVER this (jr_str "LOG_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGNAME this (jr_str "LOGNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGUSERNAME this (jr_str "LOGUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGPASSWORD this (jr_str "LOGPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGSCHEMA this (jr_str "LOGSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGSERVER this (jr_str "LOGSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_LOGPORT this (jr_str "LOGPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYJDBCDRIVER this (jr_str "INVENTORY_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYNAME this (jr_str "INVENTORYNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYUSERNAME this (jr_str "INVENTORYUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYPASSWORD this (jr_str "INVENTORYPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYSCHEMA this (jr_str "INVENTORYSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYSERVER this (jr_str "INVENTORYSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_INVENTORYPORT this (jr_str "INVENTORYPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESJDBCDRIVER this (jr_str "STATICPAGES_JDBCDRIVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESNAME this (jr_str "STATICPAGESNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESUSERNAME this (jr_str "STATICPAGESUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESPASSWORD this (jr_str "STATICPAGESPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESSCHEMA this (jr_str "STATICPAGESSCHEMA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESSERVER this (jr_str "STATICPAGESSERVER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerData__uset_STATICPAGESPORT this (jr_str "STATICPAGESPORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerData__init_0 i64 -> i64
fn InitializerData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InitializerData__initFields this)
# jsig InitializerData__new_0 -> i64
fn InitializerData__new_0 ()
    returning i64
    (InitializerData__clinit)
    local this : i64 = (jnew (deref jcid_InitializerData) (deref jsize_InitializerData))
    (InitializerData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitializerData__s_getInstance_0 -> i64
fn InitializerData__s_getInstance_0 ()
    returning i64
    (InitializerData__clinit)
    return (InitializerData__sget_instance)
# jsig InitializerData__m_getJdbcDriverSolutionInfo_0 i64 -> i64
fn InitializerData__m_getJdbcDriverSolutionInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "The following describes the possible problems and solutions regarding the Jdbc Driver error(s):<p/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "1. A JDBC driver you specified is not in your classpath.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 1: Move the JDBC driver into any directory specified in the existing classpath. <br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 2: Add the directory that contains the JDBC driver to the classpath.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 3: Add the JDBC driver to the WEB-INF/lib directory where you installed this webapp.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "2. The JDBC driver you specified does not exit.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution: Get a JDBC driver. <br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "3. The JDBC driver you specified is not valid.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution: Use a valid JDBC driver.<p/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


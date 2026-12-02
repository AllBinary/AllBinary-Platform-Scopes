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
# jpackage org.allbinary.globals
# jclass FREEBLISKET_PATH_GLOBALS extends Object
# jfield FREEBLISKET_PATH_GLOBALS INSTALLPATH XSLPATH TEMPLATEPATH STYLEPATH THEMEPATH DBINITPATH LINEDATAPATH CONFIGURATIONPATH USERCONFIGURATIONPATH CONTEXTCONFIGURATIONPATH LICENSEERRORPAGE ERRORPAGE
global FREEBLISKET_PATH_GLOBALS__sinit = 0:i64
global FREEBLISKET_PATH_GLOBALS__sv_instance = 0:i64
# jsig FREEBLISKET_PATH_GLOBALS__sget_instance -> i64
fn FREEBLISKET_PATH_GLOBALS__sget_instance ()
    returning i64
    (FREEBLISKET_PATH_GLOBALS__clinit)
    return (deref FREEBLISKET_PATH_GLOBALS__sv_instance)
# jsig FREEBLISKET_PATH_GLOBALS__sset_instance i64 -> i64
fn FREEBLISKET_PATH_GLOBALS__sset_instance (v)
    returning i64
    let v = (jI v)
    (FREEBLISKET_PATH_GLOBALS__clinit)
    FREEBLISKET_PATH_GLOBALS__sv_instance = v
    return v
# jsig FREEBLISKET_PATH_GLOBALS__clinit -> i64
fn FREEBLISKET_PATH_GLOBALS__clinit ()
    returning i64
    if ((deref FREEBLISKET_PATH_GLOBALS__sinit) != 0:i64)
        return 0:i64
    FREEBLISKET_PATH_GLOBALS__sinit = 1:i64
    (Object__clinit)
    FREEBLISKET_PATH_GLOBALS__sv_instance = (FREEBLISKET_PATH_GLOBALS__new_0)
    return 0:i64
# jsig FREEBLISKET_PATH_GLOBALS__initFields i64 -> i64
fn FREEBLISKET_PATH_GLOBALS__initFields (this)
    returning i64
    let this = (jI this)
    (FREEBLISKET_PATH_GLOBALS__uset_TEMPLATEPATH this (jr_concat (jr_str "template") (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_STYLEPATH this (jr_concat (jr_concat (FREEBLISKET_PATH_GLOBALS__uget_TEMPLATEPATH this) (jr_str "style")) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_THEMEPATH this (jr_concat (jr_concat (FREEBLISKET_PATH_GLOBALS__uget_STYLEPATH this) (jr_str "theme")) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_DBINITPATH this (jr_concat (jr_concat (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)) (jr_str "db")) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_LINEDATAPATH this (jr_concat (jr_concat (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)) (jr_str "lineData")) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_LICENSEERRORPAGE this (jr_str "LicensingError.jsp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_ERRORPAGE this (jr_str "Error.jsp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FREEBLISKET_PATH_GLOBALS__s_getInstance_0 -> i64
fn FREEBLISKET_PATH_GLOBALS__s_getInstance_0 ()
    returning i64
    (FREEBLISKET_PATH_GLOBALS__clinit)
    return (FREEBLISKET_PATH_GLOBALS__sget_instance)
# jsig FREEBLISKET_PATH_GLOBALS__init_0 i64 -> i64
fn FREEBLISKET_PATH_GLOBALS__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "install"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_INSTALLPATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "views"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_XSLPATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (FREEBLISKET_PATH_GLOBALS__uget_XSLPATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "configuration"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_CONFIGURATIONPATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (FREEBLISKET_PATH_GLOBALS__uget_CONFIGURATIONPATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "user"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_USERCONFIGURATIONPATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (FREEBLISKET_PATH_GLOBALS__uget_CONFIGURATIONPATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "context"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FREEBLISKET_PATH_GLOBALS__uset_CONTEXTCONFIGURATIONPATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FREEBLISKET_PATH_GLOBALS__new_0 -> i64
fn FREEBLISKET_PATH_GLOBALS__new_0 ()
    returning i64
    (FREEBLISKET_PATH_GLOBALS__clinit)
    local this : i64 = (jnew (deref jcid_FREEBLISKET_PATH_GLOBALS) (deref jsize_FREEBLISKET_PATH_GLOBALS))
    (FREEBLISKET_PATH_GLOBALS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


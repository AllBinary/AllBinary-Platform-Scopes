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
# jclass PATH_GLOBALS extends Object
# jfield PATH_GLOBALS DATA_PATH INIT_PATH VIEWS_PATH LOG_PATH BACKUP_PATH
global PATH_GLOBALS__sinit = 0:i64
global PATH_GLOBALS__sv_instance = 0:i64
# jsig PATH_GLOBALS__sget_instance -> i64
fn PATH_GLOBALS__sget_instance ()
    returning i64
    (PATH_GLOBALS__clinit)
    return (deref PATH_GLOBALS__sv_instance)
# jsig PATH_GLOBALS__sset_instance i64 -> i64
fn PATH_GLOBALS__sset_instance (v)
    returning i64
    let v = (jI v)
    (PATH_GLOBALS__clinit)
    PATH_GLOBALS__sv_instance = v
    return v
# jsig PATH_GLOBALS__clinit -> i64
fn PATH_GLOBALS__clinit ()
    returning i64
    if ((deref PATH_GLOBALS__sinit) != 0:i64)
        return 0:i64
    PATH_GLOBALS__sinit = 1:i64
    (Object__clinit)
    PATH_GLOBALS__sv_instance = (PATH_GLOBALS__new_0)
    return 0:i64
# jsig PATH_GLOBALS__initFields i64 -> i64
fn PATH_GLOBALS__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PATH_GLOBALS__s_getInstance_0 -> i64
fn PATH_GLOBALS__s_getInstance_0 ()
    returning i64
    (PATH_GLOBALS__clinit)
    return (PATH_GLOBALS__sget_instance)
# jsig PATH_GLOBALS__init_0 i64 -> i64
fn PATH_GLOBALS__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "data"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__uset_DATA_PATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PATH_GLOBALS__uget_DATA_PATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT (CommonStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__uset_INIT_PATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PATH_GLOBALS__uget_DATA_PATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__uset_LOG_PATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PATH_GLOBALS__uget_DATA_PATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "backup"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__uset_BACKUP_PATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PATH_GLOBALS__uget_INIT_PATH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "views"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PATH_GLOBALS__uset_VIEWS_PATH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PATH_GLOBALS__new_0 -> i64
fn PATH_GLOBALS__new_0 ()
    returning i64
    (PATH_GLOBALS__clinit)
    local this : i64 = (jnew (deref jcid_PATH_GLOBALS) (deref jsize_PATH_GLOBALS))
    (PATH_GLOBALS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


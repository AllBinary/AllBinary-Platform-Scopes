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
# jpackage org.allbinary.business.init
# jclass WeblisketFinder extends Object
# jfield WeblisketFinder logUtil commonStrings subDirectory
global WeblisketFinder__sinit = 0:i64
global WeblisketFinder__sv_instance = 0:i64
# jsig WeblisketFinder__sget_instance -> i64
fn WeblisketFinder__sget_instance ()
    returning i64
    (WeblisketFinder__clinit)
    return (deref WeblisketFinder__sv_instance)
# jsig WeblisketFinder__sset_instance i64 -> i64
fn WeblisketFinder__sset_instance (v)
    returning i64
    let v = (jI v)
    (WeblisketFinder__clinit)
    WeblisketFinder__sv_instance = v
    return v
global WeblisketFinder__sv_KEY = 0:i64
# jsig WeblisketFinder__sget_KEY -> i64
fn WeblisketFinder__sget_KEY ()
    returning i64
    (WeblisketFinder__clinit)
    return (deref WeblisketFinder__sv_KEY)
# jsig WeblisketFinder__sset_KEY i64 -> i64
fn WeblisketFinder__sset_KEY (v)
    returning i64
    let v = (jI v)
    (WeblisketFinder__clinit)
    WeblisketFinder__sv_KEY = v
    return v
# jsig WeblisketFinder__clinit -> i64
fn WeblisketFinder__clinit ()
    returning i64
    if ((deref WeblisketFinder__sinit) != 0:i64)
        return 0:i64
    WeblisketFinder__sinit = 1:i64
    (Object__clinit)
    WeblisketFinder__sv_instance = (WeblisketFinder__new_0)
    WeblisketFinder__sv_KEY = (jr_str "installerdata.dat")
    return 0:i64
# jsig WeblisketFinder__initFields i64 -> i64
fn WeblisketFinder__initFields (this)
    returning i64
    let this = (jI this)
    (WeblisketFinder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeblisketFinder__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeblisketFinder__uset_subDirectory this (SubDirectory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketFinder__s_getInstance_0 -> i64
fn WeblisketFinder__s_getInstance_0 ()
    returning i64
    (WeblisketFinder__clinit)
    return (WeblisketFinder__sget_instance)
# jsig WeblisketFinder__init_0 i64 -> i64
fn WeblisketFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeblisketFinder__initFields this)
    return 0:i64
# jsig WeblisketFinder__new_0 -> i64
fn WeblisketFinder__new_0 ()
    returning i64
    (WeblisketFinder__clinit)
    local this : i64 = (jnew (deref jcid_WeblisketFinder) (deref jsize_WeblisketFinder))
    (WeblisketFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeblisketFinder__m_findAll_1__pS i64 i64 -> i64
fn WeblisketFinder__m_findAll_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    loop ()
        (jm_putF_3__hSOS (WeblisketFinder__uget_logUtil this) (jgetf_START (WeblisketFinder__uget_commonStrings this)) this (jr_str "findAll"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_search_2__hSU (WeblisketFinder__uget_subDirectory this) (WeblisketFinder__sget_KEY) (AbFile__s_createAbFile_1__hS (deref l_path)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WeblisketFinder__uget_logUtil this) (jgetf_EXCEPTION (WeblisketFinder__uget_commonStrings this)) this (jr_str "findAll") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WeblisketFinder__uget_logUtil this) (jgetf_EXCEPTION (WeblisketFinder__uget_commonStrings this)) this (jr_str "findAll") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketFinder__m_getInstallationPath_1__pO__xAbFile i64 i64 -> i64
fn WeblisketFinder__m_getInstallationPath_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    loop ()
        local l_filePath : i64 = (jm_getPath_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_end : i64 = (jm_indexOf_1__hS (deref l_filePath) (WeblisketFinder__uget_KEY this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_end) < 0:i64)))
            return 0:i64
        return (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_end))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WeblisketFinder__uget_logUtil this) (jgetf_EXCEPTION (WeblisketFinder__uget_commonStrings this)) this (jr_str "getInstallationPath") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketFinder__s_main_1__pA i64 -> i64
fn WeblisketFinder__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (WeblisketFinder__clinit)
    local l_args : i64 = p_args
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_findAll_1__hS (WeblisketFinder__s_getInstance_0) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jr_strOfLong (jm_size_0 (deref l_vector))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


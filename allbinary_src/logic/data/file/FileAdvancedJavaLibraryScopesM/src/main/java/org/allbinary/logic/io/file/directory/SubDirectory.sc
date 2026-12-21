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
# jpackage org.allbinary.logic.io.file.directory
# jclass SubDirectory extends Object
# jfield SubDirectory directory
global SubDirectory__sinit = 0:i64
global SubDirectory__sv_instance = 0:i64
# jsig SubDirectory__sget_instance -> i64
fn SubDirectory__sget_instance ()
    returning i64
    (SubDirectory__clinit)
    return (deref SubDirectory__sv_instance)
# jsig SubDirectory__sset_instance i64 -> i64
fn SubDirectory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SubDirectory__clinit)
    SubDirectory__sv_instance = v
    return v
# jsig SubDirectory__clinit -> i64
fn SubDirectory__clinit ()
    returning i64
    if ((deref SubDirectory__sinit) != 0:i64)
        return 0:i64
    SubDirectory__sinit = 1:i64
    (Object__clinit)
    SubDirectory__sv_instance = (SubDirectory__new_0)
    return 0:i64
# jsig SubDirectory__initFields i64 -> i64
fn SubDirectory__initFields (this)
    returning i64
    let this = (jI this)
    (SubDirectory__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SubDirectory__s_getInstance_0 -> i64
fn SubDirectory__s_getInstance_0 ()
    returning i64
    (SubDirectory__clinit)
    return (SubDirectory__sget_instance)
# jsig SubDirectory__init_0 i64 -> i64
fn SubDirectory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SubDirectory__initFields this)
    return 0:i64
# jsig SubDirectory__new_0 -> i64
fn SubDirectory__new_0 ()
    returning i64
    (SubDirectory__clinit)
    local this : i64 = (jnew (deref jcid_SubDirectory) (deref jsize_SubDirectory))
    (SubDirectory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SubDirectory__m_search_2__pOO__xFileFilter_AbFile i64 i64 i64 -> i64
fn SubDirectory__m_search_2__pOO__xFileFilter_AbFile (this p_fileFilter p_file)
    returning i64
    let this = (jI this)
    let p_fileFilter = (jI p_fileFilter)
    let p_file = (jI p_file)
    local l_fileFilter : i64 = p_fileFilter
    local l_file : i64 = p_file
    return (jm_search_3__hOOZ__xFileFilter_AbFile_boolean (SubDirectory__uget_directory this) (deref l_fileFilter) (deref l_file) 1:i64)
# jsig SubDirectory__m_search_1__pO__xAbFile i64 i64 -> i64
fn SubDirectory__m_search_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    return (jm_search_2__hOZ__xAbFile_boolean (SubDirectory__uget_directory this) (deref l_file) 1:i64)
# jsig SubDirectory__m_search_2__pSO__xString_AbFile i64 i64 i64 -> i64
fn SubDirectory__m_search_2__pSO__xString_AbFile (this p_searchValue p_file)
    returning i64
    let this = (jI this)
    let p_searchValue = (jI p_searchValue)
    let p_file = (jI p_file)
    local l_searchValue : i64 = p_searchValue
    local l_file : i64 = p_file
    return (jm_search_3__hSOZ__xString_AbFile_boolean (SubDirectory__uget_directory this) (deref l_searchValue) (deref l_file) 1:i64)
# jsig SubDirectory__m_search_2__pIO__xint_AbFile i64 i64 i64 -> i64
fn SubDirectory__m_search_2__pIO__xint_AbFile (this p_level p_file)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    let p_file = (jI p_file)
    local l_level : i64 = p_level
    local l_file : i64 = p_file
    return (jm_search_3__hIOZ__xint_AbFile_boolean (SubDirectory__uget_directory this) (deref l_level) (deref l_file) 1:i64)
# jsig SubDirectory__s_toString_1__pO i64 -> i64
fn SubDirectory__s_toString_1__pO (p_files)
    returning i64
    let p_files = (jI p_files)
    (SubDirectory__clinit)
    local l_files : i64 = p_files
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_NEW_LINE : i64 = (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_files))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68567 : bool = true
    loop ()
        if (not (deref jfirst_N68567))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68567 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_file : i64 = (jm_get_1__hI (deref l_files) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_NEW_LINE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


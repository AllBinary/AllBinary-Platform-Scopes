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
# jpackage org.allbinary.logic.io.file
# jclass FileListFetcher extends Object
# jfield FileListFetcher subDirectory
global FileListFetcher__sinit = 0:i64
global FileListFetcher__sv_instance = 0:i64
# jsig FileListFetcher__sget_instance -> i64
fn FileListFetcher__sget_instance ()
    returning i64
    (FileListFetcher__clinit)
    return (deref FileListFetcher__sv_instance)
# jsig FileListFetcher__sset_instance i64 -> i64
fn FileListFetcher__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileListFetcher__clinit)
    FileListFetcher__sv_instance = v
    return v
# jsig FileListFetcher__clinit -> i64
fn FileListFetcher__clinit ()
    returning i64
    if ((deref FileListFetcher__sinit) != 0:i64)
        return 0:i64
    FileListFetcher__sinit = 1:i64
    (Object__clinit)
    FileListFetcher__sv_instance = (FileListFetcher__new_0)
    return 0:i64
# jsig FileListFetcher__initFields i64 -> i64
fn FileListFetcher__initFields (this)
    returning i64
    let this = (jI this)
    (FileListFetcher__uset_subDirectory this (SubDirectory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__init_0 i64 -> i64
fn FileListFetcher__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileListFetcher__initFields this)
# jsig FileListFetcher__new_0 -> i64
fn FileListFetcher__new_0 ()
    returning i64
    (FileListFetcher__clinit)
    local this : i64 = (jnew (deref jcid_FileListFetcher) (deref jsize_FileListFetcher))
    (FileListFetcher__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileListFetcher__s_getInstance_0 -> i64
fn FileListFetcher__s_getInstance_0 ()
    returning i64
    (FileListFetcher__clinit)
    return (FileListFetcher__sget_instance)
# jsig FileListFetcher__m_getFiles_1__pS i64 i64 -> i64
fn FileListFetcher__m_getFiles_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    loop ()
        local l_files : i64 = (jm_search_1__hU (FileListFetcher__uget_subDirectory this) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getFiles_2__pSA__xString_StringA i64 i64 i64 -> i64
fn FileListFetcher__m_getFiles_2__pSA__xString_StringA (this p_path p_includeExtensions)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_includeExtensions = (jI p_includeExtensions)
    local l_path : i64 = p_path
    local l_includeExtensions : i64 = p_includeExtensions
    loop ()
        local l_includeExtensionBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_includeExtensions))
        local l_index : i64 = 0:i64
        local jfirst_N69323 : bool = true
        loop ()
            if (not (deref jfirst_N69323))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69323 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_add_1__hS (deref l_includeExtensionBasicArrayList) (jr_aget (deref l_includeExtensions) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1 (deref l_includeExtensionBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getFiles_2__pSS i64 i64 i64 -> i64
fn FileListFetcher__m_getFiles_2__pSS (this p_path p_includeExtension)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_includeExtension = (jI p_includeExtension)
    local l_path : i64 = p_path
    local l_includeExtension : i64 = p_includeExtension
    loop ()
        local l_includeExtensionBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_includeExtensionBasicArrayList) (deref l_includeExtension))
        if ((deref jexc) != 0:i64)
            break;
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1 (deref l_includeExtensionBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getFiles_3__pSSS i64 i64 i64 i64 -> i64
fn FileListFetcher__m_getFiles_3__pSSS (this p_path p_pathIncludes p_includeExtension)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_pathIncludes = (jI p_pathIncludes)
    let p_includeExtension = (jI p_includeExtension)
    local l_path : i64 = p_path
    local l_pathIncludes : i64 = p_pathIncludes
    local l_includeExtension : i64 = p_includeExtension
    loop ()
        local l_includeExtensionBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_includeExtensionBasicArrayList) (deref l_includeExtension))
        if ((deref jexc) != 0:i64)
            break;
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_2 (deref l_includeExtensionBasicArrayList) (deref l_pathIncludes)))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getTrackedFiles_2__pSA__xString_StringA i64 i64 i64 -> i64
fn FileListFetcher__m_getTrackedFiles_2__pSA__xString_StringA (this p_path p_includeExtensions)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_includeExtensions = (jI p_includeExtensions)
    local l_path : i64 = p_path
    local l_includeExtensions : i64 = p_includeExtensions
    loop ()
        local l_includeExtensionBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_includeExtensions))
        local l_index : i64 = 0:i64
        local jfirst_N70932 : bool = true
        loop ()
            if (not (deref jfirst_N70932))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70932 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_add_1__hS (deref l_includeExtensionBasicArrayList) (jr_aget (deref l_includeExtensions) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1 (deref l_includeExtensionBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getTrackedFiles_2__pSS i64 i64 i64 -> i64
fn FileListFetcher__m_getTrackedFiles_2__pSS (this p_path p_includeExtension)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_includeExtension = (jI p_includeExtension)
    local l_path : i64 = p_path
    local l_includeExtension : i64 = p_includeExtension
    loop ()
        local l_includeExtensionBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_includeExtensionBasicArrayList) (deref l_includeExtension))
        if ((deref jexc) != 0:i64)
            break;
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1 (deref l_includeExtensionBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileListFetcher__m_getDirectories_1__pS i64 i64 -> i64
fn FileListFetcher__m_getDirectories_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    loop ()
        local l_visitorFileFilter : i64 = (VisitorFileFilter__new_1 (DirectoryBooleanFileVisitor__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_search_2__hOU (FileListFetcher__uget_subDirectory this) (deref l_visitorFileFilter) (AbFile__s_createAbFile_1__hS (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_files)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_println (jr_concat (jr_concat (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))) (jr_str "\x0AMsg: ")) (jm_getMessage_0 (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


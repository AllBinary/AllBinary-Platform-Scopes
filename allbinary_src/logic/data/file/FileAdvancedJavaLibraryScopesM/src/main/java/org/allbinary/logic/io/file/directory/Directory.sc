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
# jclass Directory extends Object
global Directory__sinit = 0:i64
global Directory__sv_instance = 0:i64
# jsig Directory__sget_instance -> i64
fn Directory__sget_instance ()
    returning i64
    (Directory__clinit)
    return (deref Directory__sv_instance)
# jsig Directory__sset_instance i64 -> i64
fn Directory__sset_instance (v)
    returning i64
    let v = (jI v)
    (Directory__clinit)
    Directory__sv_instance = v
    return v
# jsig Directory__clinit -> i64
fn Directory__clinit ()
    returning i64
    if ((deref Directory__sinit) != 0:i64)
        return 0:i64
    Directory__sinit = 1:i64
    (Object__clinit)
    Directory__sv_instance = (Directory__new_0)
    return 0:i64
# jsig Directory__initFields i64 -> i64
fn Directory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Directory__s_getInstance_0 -> i64
fn Directory__s_getInstance_0 ()
    returning i64
    (Directory__clinit)
    return (Directory__sget_instance)
# jsig Directory__init_0 i64 -> i64
fn Directory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Directory__initFields this)
    return 0:i64
# jsig Directory__new_0 -> i64
fn Directory__new_0 ()
    returning i64
    (Directory__clinit)
    local this : i64 = (jnew (deref jcid_Directory) (deref jsize_Directory))
    (Directory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Directory__m_create_1__pO__xAbPath i64 i64 -> i64
fn Directory__m_create_1__pO__xAbPath (this p_directoryAbPath)
    returning i64
    let this = (jI this)
    let p_directoryAbPath = (jI p_directoryAbPath)
    local l_directoryAbPath : i64 = p_directoryAbPath
    return (jm_create_1__hS this (jm_toFileSystemString_0 (deref l_directoryAbPath)))
# jsig Directory__m_remove_1__pO__xAbPath i64 i64 -> i64
fn Directory__m_remove_1__pO__xAbPath (this p_existingDirectoryAbPath)
    returning i64
    let this = (jI this)
    let p_existingDirectoryAbPath = (jI p_existingDirectoryAbPath)
    local l_existingDirectoryAbPath : i64 = p_existingDirectoryAbPath
    (jm_remove_1__hS this (jm_toFileSystemString_0 (deref l_existingDirectoryAbPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Directory__m_create_1__pS i64 i64 -> i64
fn Directory__m_create_1__pS (this p_directory)
    returning i64
    let this = (jI this)
    let p_directory = (jI p_directory)
    local l_directory : i64 = p_directory
    loop ()
        local l_directoryFile : i64 = (jm_getInstance_1__hS (FileFactory__s_getInstance_0) (deref l_directory))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDirectory_0 (deref l_directoryFile))))
            (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Creating Directories: ") (deref l_directory)) this (jr_str "create"))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_mkdirs_0 (deref l_directoryFile))))
                return 0:i64
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_concat (jr_str "Error Creating Directories: ") (deref l_directory)) this (jr_str "create") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Directory__m_remove_1__pS i64 i64 -> i64
fn Directory__m_remove_1__pS (this p_existingDirectory)
    returning i64
    let this = (jI this)
    let p_existingDirectory = (jI p_existingDirectory)
    local l_existingDirectory : i64 = p_existingDirectory
    local l_existingDirectoryFile : i64 = (jm_getInstance_1__hS (FileFactory__s_getInstance_0) (deref l_existingDirectory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDirectory_0 (deref l_existingDirectoryFile)))
        if (jt (jb ((jr_alen (jm_list_0 (deref l_existingDirectoryFile))) > 0:i64)))
            (jthrow (Exception__new_1 (jr_concat (jr_concat (jr_str "Did not remove category: ") (deref l_existingDirectory)) (jr_str " because files exist"))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_delete_0 (deref l_existingDirectoryFile)))
                (PreLogUtil__s_put_3__hSSS (jr_concat (jr_str "Successfully Removed: ") (deref l_existingDirectory)) (jr_str "Directory") (jr_str "remove"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        (jthrow (Exception__new_1 (jr_concat (jr_str "Category Directory Is Missing:") (deref l_existingDirectory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Directory__m_search_2__pOO__xFileFilter_AbFile i64 i64 i64 -> i64
fn Directory__m_search_2__pOO__xFileFilter_AbFile (this p_fileFilter p_file)
    returning i64
    let this = (jI this)
    let p_fileFilter = (jI p_fileFilter)
    let p_file = (jI p_file)
    local l_fileFilter : i64 = p_fileFilter
    local l_file : i64 = p_file
    return (jm_search_3__hOOZ__xFileFilter_AbFile_boolean this (deref l_fileFilter) (deref l_file) 0:i64)
# jsig Directory__m_search_3__pOOZ__xFileFilter_AbFile_boolean i64 i64 i64 i64 -> i64
fn Directory__m_search_3__pOOZ__xFileFilter_AbFile_boolean (this p_fileFilter p_file p_isRecursiveSearch)
    returning i64
    let this = (jI this)
    let p_fileFilter = (jI p_fileFilter)
    let p_file = (jI p_file)
    let p_isRecursiveSearch = (jI p_isRecursiveSearch)
    local l_fileFilter : i64 = p_fileFilter
    local l_file : i64 = p_file
    local l_isRecursiveSearch : i64 = p_isRecursiveSearch
    local l_fileList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_recursiveFileList : i64 = 0:i64
    if (jt (jm_isDirectory_0 (deref l_file)))
        local l_fileArray : i64 = (jm_listFilesFileFilter_1__hO__xFileFilter (deref l_file) (deref l_fileFilter))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_fileArray) == 0:i64)))
            return (deref l_fileList)
        local l_files : i64 = (FileWrapperUtil__s_wrapFiles_1__hA__xAnyA (deref l_fileArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_files) == 0:i64)))
            return (deref l_fileList)
        local l_size : i64 = (jr_alen (deref l_files))
        local l_index : i64 = 0:i64
        local jfirst_N69992 : bool = true
        loop ()
            if (not (deref jfirst_N69992))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69992 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_add_1__hO (deref l_fileList) (jr_aget (deref l_files) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (deref l_isRecursiveSearch))
                l_recursiveFileList = (jm_search_3__hOOZ this (deref l_fileFilter) (jr_aget (deref l_files) (deref l_index)) (deref l_isRecursiveSearch))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addAllList_1__hO__xBasicArrayList (deref l_fileList) (deref l_recursiveFileList))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_fileList)
# jsig Directory__m_search_1__pO__xAbFile i64 i64 -> i64
fn Directory__m_search_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    return (jm_search_2__hOZ__xAbFile_boolean this (deref l_file) 0:i64)
# jsig Directory__m_search_2__pOZ__xAbFile_boolean i64 i64 i64 -> i64
fn Directory__m_search_2__pOZ__xAbFile_boolean (this p_file p_isRecursiveSearch)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_isRecursiveSearch = (jI p_isRecursiveSearch)
    local l_file : i64 = p_file
    local l_isRecursiveSearch : i64 = p_isRecursiveSearch
    local l_fileList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_recursiveFileList : i64 = 0:i64
    if (jt (jm_isDirectory_0 (deref l_file)))
        local l_fileArray : i64 = (jm_listFiles_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_fileArray) == 0:i64)))
            return (deref l_fileList)
        local l_files : i64 = (FileWrapperUtil__s_wrapFiles_1__hA__xAnyA (deref l_fileArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_files) == 0:i64)))
            return (deref l_fileList)
        local l_index : i64 = 0:i64
        local jfirst_N70729 : bool = true
        loop ()
            if (not (deref jfirst_N70729))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70729 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_files))))))
                break;
            (jm_add_1__hO (deref l_fileList) (jr_aget (deref l_files) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (deref l_isRecursiveSearch))
                l_recursiveFileList = (jm_search_2__hOZ this (jr_aget (deref l_files) (deref l_index)) (deref l_isRecursiveSearch))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addAllList_1__hO__xBasicArrayList (deref l_fileList) (deref l_recursiveFileList))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_fileList)
# jsig Directory__m_search_2__pSO__xString_AbFile i64 i64 i64 -> i64
fn Directory__m_search_2__pSO__xString_AbFile (this p_searchValue p_file)
    returning i64
    let this = (jI this)
    let p_searchValue = (jI p_searchValue)
    let p_file = (jI p_file)
    local l_searchValue : i64 = p_searchValue
    local l_file : i64 = p_file
    return (jm_search_3__hSOZ__xString_AbFile_boolean this (deref l_searchValue) (deref l_file) 0:i64)
# jsig Directory__m_search_3__pSOZ__xString_AbFile_boolean i64 i64 i64 i64 -> i64
fn Directory__m_search_3__pSOZ__xString_AbFile_boolean (this p_searchValue p_file p_isRecursiveSearch)
    returning i64
    let this = (jI this)
    let p_searchValue = (jI p_searchValue)
    let p_file = (jI p_file)
    let p_isRecursiveSearch = (jI p_isRecursiveSearch)
    local l_searchValue : i64 = p_searchValue
    local l_file : i64 = p_file
    local l_isRecursiveSearch : i64 = p_isRecursiveSearch
    local l_fileList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_recursiveFileList : i64 = 0:i64
    if (jt (jm_isDirectory_0 (deref l_file)))
        local l_fileArray : i64 = (jm_listFiles_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_fileArray) == 0:i64)))
            return (deref l_fileList)
        local l_files : i64 = (FileWrapperUtil__s_wrapFiles_1__hA__xAnyA (deref l_fileArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_files) == 0:i64)))
            return (deref l_fileList)
        local l_index : i64 = 0:i64
        local jfirst_N71474 : bool = true
        loop ()
            if (not (deref jfirst_N71474))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71474 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_files))))))
                break;
            if (jt (jb ((jm_indexOf_1__hS (jm_getPath_0 (jr_aget (deref l_files) (deref l_index))) (deref l_searchValue)) >= 0:i64)))
                (jm_add_1__hO (deref l_fileList) (jr_aget (deref l_files) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (deref l_isRecursiveSearch))
                l_recursiveFileList = (jm_search_3__hSOZ this (deref l_searchValue) (jr_aget (deref l_files) (deref l_index)) (deref l_isRecursiveSearch))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addAllList_1__hO__xBasicArrayList (deref l_fileList) (deref l_recursiveFileList))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_fileList)
# jsig Directory__m_search_2__pIO__xint_AbFile i64 i64 i64 -> i64
fn Directory__m_search_2__pIO__xint_AbFile (this p_level p_file)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    let p_file = (jI p_file)
    local l_level : i64 = p_level
    local l_file : i64 = p_file
    return (jm_search_3__hIOZ__xint_AbFile_boolean this (deref l_level) (deref l_file) 0:i64)
# jsig Directory__m_search_3__pIOZ__xint_AbFile_boolean i64 i64 i64 i64 -> i64
fn Directory__m_search_3__pIOZ__xint_AbFile_boolean (this p_level p_file p_isRecursiveSearch)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    let p_file = (jI p_file)
    let p_isRecursiveSearch = (jI p_isRecursiveSearch)
    local l_level : i64 = p_level
    local l_file : i64 = p_file
    local l_isRecursiveSearch : i64 = p_isRecursiveSearch
    local l_fileList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_recursiveFileList : i64 = 0:i64
    if (jt (jm_isDirectory_0 (deref l_file)))
        local l_fileArray : i64 = (jm_listFiles_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_fileArray) == 0:i64)))
            return (deref l_fileList)
        local l_files : i64 = (FileWrapperUtil__s_wrapFiles_1__hA__xAnyA (deref l_fileArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_files) == 0:i64)))
            return (deref l_fileList)
        local l_index : i64 = 0:i64
        local jfirst_N72314 : bool = true
        loop ()
            if (not (deref jfirst_N72314))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72314 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_files))))))
                break;
            (jm_add_1__hO (deref l_fileList) (jr_aget (deref l_files) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_level) <= 0:i64)))
                return (deref l_fileList)
            l_recursiveFileList = (jm_search_3__hIOZ this (ji ((deref l_level) - 1:i64)) (jr_aget (deref l_files) (deref l_index)) (deref l_isRecursiveSearch))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addAllList_1__hO__xBasicArrayList (deref l_fileList) (deref l_recursiveFileList))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_fileList)


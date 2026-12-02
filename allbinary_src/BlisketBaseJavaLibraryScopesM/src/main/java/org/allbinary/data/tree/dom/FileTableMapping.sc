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
# jpackage org.allbinary.data.tree.dom
# jclass FileTableMapping extends Object implements TableMappingInterface
# jfield FileTableMapping file
global FileTableMapping__sinit = 0:i64
# jsig FileTableMapping__clinit -> i64
fn FileTableMapping__clinit ()
    returning i64
    if ((deref FileTableMapping__sinit) != 0:i64)
        return 0:i64
    FileTableMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FileTableMapping__initFields i64 -> i64
fn FileTableMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileTableMapping__init_1 i64 i64 -> i64
fn FileTableMapping__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileTableMapping__initFields this)
    (FileTableMapping__uset_file this (deref l_file))
    return 0:i64
# jsig FileTableMapping__new_1 i64 -> i64
fn FileTableMapping__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (FileTableMapping__clinit)
    local this : i64 = (jnew (deref jcid_FileTableMapping) (deref jsize_FileTableMapping))
    (FileTableMapping__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileTableMapping__m_getKey_0 i64 -> i64
fn FileTableMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPath_0 (FileTableMapping__uget_file this))
# jsig FileTableMapping__m_toVector_0 i64 -> i64
fn FileTableMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_filePropertyVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_filePropertyVector) (jm_getAbsolutePath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_filePropertyVector) (jm_getCanonicalPath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_filePropertyVector) (jm_getName_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_filePropertyVector) (jm_getParent_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_filePropertyVector) (jm_getPath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_filePropertyVector)
# jsig FileTableMapping__m_toHashMap_0 i64 -> i64
fn FileTableMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_filePropertyHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathUtil : i64 = (PathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rootFileName : i64 = (jm_getNameFromPath_1__hS (deref l_pathData) (jm_getWithoutExtension_1__hS (deref l_pathUtil) (jm_getPath_0 (FileTableMapping__uget_file this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileData : i64 = (FileData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ROOT_NAME (deref l_fileData)) (deref l_rootFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ISFILE (deref l_fileData)) (jm_toString_0 (Boolean__s_valueOf_1__hZ (jm_isFile_0 (FileTableMapping__uget_file this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ISDIRECTORY (deref l_fileData)) (jm_toString_0 (Boolean__s_valueOf_1__hZ (jm_isDirectory_0 (FileTableMapping__uget_file this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ISHIDDEN (deref l_fileData)) (jm_toString_0 (Boolean__s_valueOf_1__hZ (jm_isHidden_0 (FileTableMapping__uget_file this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ISABSOLUTE (deref l_fileData)) (jm_toString_0 (Boolean__s_valueOf_1__hZ (jm_isAbsolute_0 (FileTableMapping__uget_file this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_ABSOLUTE_PATH (deref l_fileData)) (jm_getAbsolutePath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_CANONICAL_PATH (deref l_fileData)) (jm_getCanonicalPath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_NAME (deref l_fileData)) (jm_getName_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_PARENT (deref l_fileData)) (jm_getParent_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_filePropertyHashMap) (jgetf_PATH (deref l_fileData)) (jm_getPath_0 (FileTableMapping__uget_file this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_filePropertyHashMap)


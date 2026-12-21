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
# jclass DirectoryOrIncludeFileExtensionBooleanFileVisitor extends IncludeFileExtensionsBooleanFileVisitor
# jfield DirectoryOrIncludeFileExtensionBooleanFileVisitor includesString
global DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit = 0:i64
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit ()
    returning i64
    if ((deref DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit) != 0:i64)
        return 0:i64
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit = 1:i64
    (IncludeFileExtensionsBooleanFileVisitor__clinit)
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_1 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_1 (this p_filterStringBasicArrayList)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    (IncludeFileExtensionsBooleanFileVisitor__init_1 this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields this)
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__uset_includesString this 0:i64)
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1 i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1 (p_filterStringBasicArrayList)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryOrIncludeFileExtensionBooleanFileVisitor) (deref jsize_DirectoryOrIncludeFileExtensionBooleanFileVisitor))
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_1 (deref this) p_filterStringBasicArrayList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_2 i64 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_2 (this p_filterStringBasicArrayList p_includesString)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    let p_includesString = (jI p_includesString)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    local l_includesString : i64 = p_includesString
    (IncludeFileExtensionsBooleanFileVisitor__init_1 this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields this)
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__uset_includesString this (deref l_includesString))
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_2 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_2 (p_filterStringBasicArrayList p_includesString)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    let p_includesString = (jI p_includesString)
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryOrIncludeFileExtensionBooleanFileVisitor) (deref jsize_DirectoryOrIncludeFileExtensionBooleanFileVisitor))
    (DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_2 (deref this) p_filterStringBasicArrayList p_includesString)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryOrIncludeFileExtensionBooleanFileVisitor__m_visit_1__pO__xAbFile i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionBooleanFileVisitor__m_visit_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    if (jt (jm_isDirectory_0 (deref l_file)))
        return 1:i64
    if (jt (jb ((jt (jb ((DirectoryOrIncludeFileExtensionBooleanFileVisitor__uget_includesString this) == 0:i64))) or (jt (jb ((jm_indexOf_1__hS (jm_getAbsolutePath_0 (deref l_file)) (DirectoryOrIncludeFileExtensionBooleanFileVisitor__uget_includesString this)) >= 0:i64))))))
        return (IncludeFileExtensionsBooleanFileVisitor__m_visit_1__hO__xAbFile this (deref l_file))
    else
        return 0:i64


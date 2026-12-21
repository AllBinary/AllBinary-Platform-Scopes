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
# jpackage org.allbinary.logic.io.file.visitor
# jclass IncludeFileExtensionsBooleanFileVisitor extends BooleanFileVisitor
global IncludeFileExtensionsBooleanFileVisitor__sinit = 0:i64
# jsig IncludeFileExtensionsBooleanFileVisitor__clinit -> i64
fn IncludeFileExtensionsBooleanFileVisitor__clinit ()
    returning i64
    if ((deref IncludeFileExtensionsBooleanFileVisitor__sinit) != 0:i64)
        return 0:i64
    IncludeFileExtensionsBooleanFileVisitor__sinit = 1:i64
    (BooleanFileVisitor__clinit)
    return 0:i64
# jsig IncludeFileExtensionsBooleanFileVisitor__initFields i64 -> i64
fn IncludeFileExtensionsBooleanFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IncludeFileExtensionsBooleanFileVisitor__init_1 i64 i64 -> i64
fn IncludeFileExtensionsBooleanFileVisitor__init_1 (this p_filterStringBasicArrayList)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    (BooleanFileVisitor__init_1 this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IncludeFileExtensionsBooleanFileVisitor__initFields this)
    return 0:i64
# jsig IncludeFileExtensionsBooleanFileVisitor__new_1 i64 -> i64
fn IncludeFileExtensionsBooleanFileVisitor__new_1 (p_filterStringBasicArrayList)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    (IncludeFileExtensionsBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_IncludeFileExtensionsBooleanFileVisitor) (deref jsize_IncludeFileExtensionsBooleanFileVisitor))
    (IncludeFileExtensionsBooleanFileVisitor__init_1 (deref this) p_filterStringBasicArrayList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IncludeFileExtensionsBooleanFileVisitor__m_visit_1__pO__xAbFile i64 i64 -> i64
fn IncludeFileExtensionsBooleanFileVisitor__m_visit_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    if (jt (jb ((jm_size_0 (jm_getFilterStringBasicArrayList_0 this)) == 0:i64)))
        return 0:i64
    return (BooleanFileVisitor__m_visit_1__hO__xAbFile this (deref l_file))
# jsig IncludeFileExtensionsBooleanFileVisitor__m_visit_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn IncludeFileExtensionsBooleanFileVisitor__m_visit_2__pOS__xAbFile_String (this p_file p_fileNameString)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_fileNameString = (jI p_fileNameString)
    local l_file : i64 = p_file
    local l_fileNameString : i64 = p_fileNameString
    local l_fileNameAndExtension : i64 = (jm_getPath_0 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_length_0 (deref l_fileNameAndExtension)) > (jm_length_0 (deref l_fileNameString)))))
        local l_startIndex : i64 = (ji ((jm_length_0 (deref l_fileNameAndExtension)) - (jm_length_0 (deref l_fileNameString))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_fileName : i64 = (jm_substring_1__hI (deref l_fileNameAndExtension) (deref l_startIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (deref l_fileName) (deref l_fileNameString)) == 0:i64)))
            return 1:i64
        _;
    return 0:i64


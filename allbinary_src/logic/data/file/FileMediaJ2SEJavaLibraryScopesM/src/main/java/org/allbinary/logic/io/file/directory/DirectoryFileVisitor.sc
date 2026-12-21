#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jclass DirectoryFileVisitor extends Object implements VisitorInterface FileFilter
global DirectoryFileVisitor__sinit = 0:i64
# jsig DirectoryFileVisitor__clinit -> i64
fn DirectoryFileVisitor__clinit ()
    returning i64
    if ((deref DirectoryFileVisitor__sinit) != 0:i64)
        return 0:i64
    DirectoryFileVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DirectoryFileVisitor__initFields i64 -> i64
fn DirectoryFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DirectoryFileVisitor__init_0 i64 -> i64
fn DirectoryFileVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryFileVisitor__initFields this)
    return 0:i64
# jsig DirectoryFileVisitor__new_0 -> i64
fn DirectoryFileVisitor__new_0 ()
    returning i64
    (DirectoryFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryFileVisitor) (deref jsize_DirectoryFileVisitor))
    (DirectoryFileVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryFileVisitor__m_accept_1__pO__xFile i64 i64 -> i64
fn DirectoryFileVisitor__m_accept_1__pO__xFile (this p_arg0)
    returning i64
    let this = (jI this)
    let p_arg0 = (jI p_arg0)
    local l_arg0 : i64 = p_arg0
    return (jm_booleanValue_0 (jm_visit_1__hO__xAny this (deref l_arg0)))
# jsig DirectoryFileVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn DirectoryFileVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_file : i64 = (deref l_anyType)
    local l_index : i64 = 1:i64
    local l_aFile : i64 = (jm_getParentFile_0 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((do (l_aFile = (jm_getParentFile_0 (deref l_aFile))) (deref l_aFile)) != 0:i64)))
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isDirectory_0 (deref l_file))) and (jt (jb ((deref l_index) < 5:i64))))))
        return 1:i64
    return 0:i64


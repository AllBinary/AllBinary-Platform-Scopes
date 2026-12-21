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
# jclass DirectoryBooleanFileVisitor extends Object implements VisitorInterface
global DirectoryBooleanFileVisitor__sinit = 0:i64
# jsig DirectoryBooleanFileVisitor__clinit -> i64
fn DirectoryBooleanFileVisitor__clinit ()
    returning i64
    if ((deref DirectoryBooleanFileVisitor__sinit) != 0:i64)
        return 0:i64
    DirectoryBooleanFileVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DirectoryBooleanFileVisitor__initFields i64 -> i64
fn DirectoryBooleanFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DirectoryBooleanFileVisitor__init_0 i64 -> i64
fn DirectoryBooleanFileVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryBooleanFileVisitor__initFields this)
    return 0:i64
# jsig DirectoryBooleanFileVisitor__new_0 -> i64
fn DirectoryBooleanFileVisitor__new_0 ()
    returning i64
    (DirectoryBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryBooleanFileVisitor) (deref jsize_DirectoryBooleanFileVisitor))
    (DirectoryBooleanFileVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryBooleanFileVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn DirectoryBooleanFileVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_visit_1__hO__xAbFile this (deref l_anyType))
# jsig DirectoryBooleanFileVisitor__m_visit_1__pO__xAbFile i64 i64 -> i64
fn DirectoryBooleanFileVisitor__m_visit_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    if (jt (jm_isDirectory_0 (deref l_file)))
        return 1:i64
    return 0:i64


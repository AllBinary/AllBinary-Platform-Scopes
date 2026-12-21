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
# jpackage org.allbinary.logic.io.file.filter
# jclass VisitorFileFilter extends Object implements FileFilter
# jfield VisitorFileFilter booleanVisitorInterface
global VisitorFileFilter__sinit = 0:i64
# jsig VisitorFileFilter__clinit -> i64
fn VisitorFileFilter__clinit ()
    returning i64
    if ((deref VisitorFileFilter__sinit) != 0:i64)
        return 0:i64
    VisitorFileFilter__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VisitorFileFilter__initFields i64 -> i64
fn VisitorFileFilter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VisitorFileFilter__init_1 i64 i64 -> i64
fn VisitorFileFilter__init_1 (this p_booleanVisitorInterface)
    returning i64
    let this = (jI this)
    let p_booleanVisitorInterface = (jI p_booleanVisitorInterface)
    local l_booleanVisitorInterface : i64 = p_booleanVisitorInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisitorFileFilter__initFields this)
    (VisitorFileFilter__uset_booleanVisitorInterface this (deref l_booleanVisitorInterface))
    return 0:i64
# jsig VisitorFileFilter__new_1 i64 -> i64
fn VisitorFileFilter__new_1 (p_booleanVisitorInterface)
    returning i64
    let p_booleanVisitorInterface = (jI p_booleanVisitorInterface)
    (VisitorFileFilter__clinit)
    local this : i64 = (jnew (deref jcid_VisitorFileFilter) (deref jsize_VisitorFileFilter))
    (VisitorFileFilter__init_1 (deref this) p_booleanVisitorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VisitorFileFilter__m_accept_1__pO__xFile i64 i64 -> i64
fn VisitorFileFilter__m_accept_1__pO__xFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_abFile : i64 = (FileWrapperUtil__s_wrapFile_1__hO__xFile (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isFileAcceptable : i64 = (jm_booleanValue_0 (jm_visit_1__hO__xAbFile (VisitorFileFilter__uget_booleanVisitorInterface this) (deref l_abFile)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((jt (deref l_isFileAcceptable)) or (jt (jm_isDirectory_0 (deref l_file)))))
# jsig VisitorFileFilter__m_accept_1__pO__xAbFile i64 i64 -> i64
fn VisitorFileFilter__m_accept_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_isFileAcceptable : i64 = (jm_booleanValue_0 (jm_visit_1__hO__xAbFile (VisitorFileFilter__uget_booleanVisitorInterface this) (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((jt (deref l_isFileAcceptable)) or (jt (jm_isDirectory_0 (deref l_file)))))


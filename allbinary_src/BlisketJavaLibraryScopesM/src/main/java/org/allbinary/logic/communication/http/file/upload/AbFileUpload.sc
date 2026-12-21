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
# jpackage org.allbinary.logic.communication.http.file.upload
# jclass AbFileUpload extends FileUpload
global AbFileUpload__sinit = 0:i64
# jsig AbFileUpload__clinit -> i64
fn AbFileUpload__clinit ()
    returning i64
    if ((deref AbFileUpload__sinit) != 0:i64)
        return 0:i64
    AbFileUpload__sinit = 1:i64
    (FileUpload__clinit)
    return 0:i64
# jsig AbFileUpload__initFields i64 -> i64
fn AbFileUpload__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileUpload__init_1 i64 i64 -> i64
fn AbFileUpload__init_1 (this p_fileItemFactory)
    returning i64
    let this = (jI this)
    let p_fileItemFactory = (jI p_fileItemFactory)
    local l_fileItemFactory : i64 = p_fileItemFactory
    (FileUpload__init_1 this (deref l_fileItemFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileUpload__initFields this)
    return 0:i64
# jsig AbFileUpload__new_1 i64 -> i64
fn AbFileUpload__new_1 (p_fileItemFactory)
    returning i64
    let p_fileItemFactory = (jI p_fileItemFactory)
    (AbFileUpload__clinit)
    local this : i64 = (jnew (deref jcid_AbFileUpload) (deref jsize_AbFileUpload))
    (AbFileUpload__init_1 (deref this) p_fileItemFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileUpload__m_getItemIterator_1__pO__xHttpServletRequest i64 i64 -> i64
fn AbFileUpload__m_getItemIterator_1__pO__xHttpServletRequest (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    return (FileUpload__m_getItemIterator_1__hO__xServletRequestContext this (ServletRequestContext__new_1 (deref l_request)))


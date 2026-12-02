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
# jpackage org.allbinary.logic.communication.http.request
# jclass NameSpaceRequestParamData extends Object
global NameSpaceRequestParamData__sinit = 0:i64
global NameSpaceRequestParamData__sv_NAME = 0:i64
# jsig NameSpaceRequestParamData__sget_NAME -> i64
fn NameSpaceRequestParamData__sget_NAME ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_NAME)
# jsig NameSpaceRequestParamData__sset_NAME i64 -> i64
fn NameSpaceRequestParamData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_NAME = v
    return v
global NameSpaceRequestParamData__sv_VALUE = 0:i64
# jsig NameSpaceRequestParamData__sget_VALUE -> i64
fn NameSpaceRequestParamData__sget_VALUE ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_VALUE)
# jsig NameSpaceRequestParamData__sset_VALUE i64 -> i64
fn NameSpaceRequestParamData__sset_VALUE (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_VALUE = v
    return v
global NameSpaceRequestParamData__sv_PROPERTIES = 0:i64
# jsig NameSpaceRequestParamData__sget_PROPERTIES -> i64
fn NameSpaceRequestParamData__sget_PROPERTIES ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_PROPERTIES)
# jsig NameSpaceRequestParamData__sset_PROPERTIES i64 -> i64
fn NameSpaceRequestParamData__sset_PROPERTIES (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_PROPERTIES = v
    return v
global NameSpaceRequestParamData__sv_SEP = 0:i64
# jsig NameSpaceRequestParamData__sget_SEP -> i64
fn NameSpaceRequestParamData__sget_SEP ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_SEP)
# jsig NameSpaceRequestParamData__sset_SEP i64 -> i64
fn NameSpaceRequestParamData__sset_SEP (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_SEP = v
    return v
global NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR = 0:i64
# jsig NameSpaceRequestParamData__sget_PROPERTIESSEPARATOR -> i64
fn NameSpaceRequestParamData__sget_PROPERTIESSEPARATOR ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR)
# jsig NameSpaceRequestParamData__sset_PROPERTIESSEPARATOR i64 -> i64
fn NameSpaceRequestParamData__sset_PROPERTIESSEPARATOR (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR = v
    return v
global NameSpaceRequestParamData__sv_DOCUMENT = 0:i64
# jsig NameSpaceRequestParamData__sget_DOCUMENT -> i64
fn NameSpaceRequestParamData__sget_DOCUMENT ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    return (deref NameSpaceRequestParamData__sv_DOCUMENT)
# jsig NameSpaceRequestParamData__sset_DOCUMENT i64 -> i64
fn NameSpaceRequestParamData__sset_DOCUMENT (v)
    returning i64
    let v = (jI v)
    (NameSpaceRequestParamData__clinit)
    NameSpaceRequestParamData__sv_DOCUMENT = v
    return v
# jsig NameSpaceRequestParamData__clinit -> i64
fn NameSpaceRequestParamData__clinit ()
    returning i64
    if ((deref NameSpaceRequestParamData__sinit) != 0:i64)
        return 0:i64
    NameSpaceRequestParamData__sinit = 1:i64
    (Object__clinit)
    NameSpaceRequestParamData__sv_NAME = (jr_str "NAMESPACE_REQUESTDATA_NAME")
    NameSpaceRequestParamData__sv_VALUE = (jr_str "INPUT_VALUE")
    NameSpaceRequestParamData__sv_PROPERTIES = (jr_str "_PROPERTIES_")
    NameSpaceRequestParamData__sv_SEP = (jr_str "_DOT_")
    NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR = (jr_str "_PROPDOT_")
    NameSpaceRequestParamData__sv_DOCUMENT = (jr_str "NAMESPACE_REQUESTDATA_DOCUMENT")
    return 0:i64
# jsig NameSpaceRequestParamData__initFields i64 -> i64
fn NameSpaceRequestParamData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NameSpaceRequestParamData__init_0 i64 -> i64
fn NameSpaceRequestParamData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParamData__initFields this)
    return 0:i64
# jsig NameSpaceRequestParamData__new_0 -> i64
fn NameSpaceRequestParamData__new_0 ()
    returning i64
    (NameSpaceRequestParamData__clinit)
    local this : i64 = (jnew (deref jcid_NameSpaceRequestParamData) (deref jsize_NameSpaceRequestParamData))
    (NameSpaceRequestParamData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


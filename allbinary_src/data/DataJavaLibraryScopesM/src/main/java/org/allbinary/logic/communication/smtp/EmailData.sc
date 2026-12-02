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
# jpackage org.allbinary.logic.communication.smtp
# jclass EmailData extends Object
global EmailData__sinit = 0:i64
global EmailData__sv_SERVER = 0:i64
# jsig EmailData__sget_SERVER -> i64
fn EmailData__sget_SERVER ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_SERVER)
# jsig EmailData__sset_SERVER i64 -> i64
fn EmailData__sset_SERVER (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_SERVER = v
    return v
global EmailData__sv_NAME = 0:i64
# jsig EmailData__sget_NAME -> i64
fn EmailData__sget_NAME ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_NAME)
# jsig EmailData__sset_NAME i64 -> i64
fn EmailData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_NAME = v
    return v
global EmailData__sv_FROM = 0:i64
# jsig EmailData__sget_FROM -> i64
fn EmailData__sget_FROM ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_FROM)
# jsig EmailData__sset_FROM i64 -> i64
fn EmailData__sset_FROM (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_FROM = v
    return v
global EmailData__sv_TO = 0:i64
# jsig EmailData__sget_TO -> i64
fn EmailData__sget_TO ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_TO)
# jsig EmailData__sset_TO i64 -> i64
fn EmailData__sset_TO (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_TO = v
    return v
global EmailData__sv_CC = 0:i64
# jsig EmailData__sget_CC -> i64
fn EmailData__sget_CC ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_CC)
# jsig EmailData__sset_CC i64 -> i64
fn EmailData__sset_CC (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_CC = v
    return v
global EmailData__sv_BCC = 0:i64
# jsig EmailData__sget_BCC -> i64
fn EmailData__sget_BCC ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_BCC)
# jsig EmailData__sset_BCC i64 -> i64
fn EmailData__sset_BCC (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_BCC = v
    return v
global EmailData__sv_SUBJECT = 0:i64
# jsig EmailData__sget_SUBJECT -> i64
fn EmailData__sget_SUBJECT ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_SUBJECT)
# jsig EmailData__sset_SUBJECT i64 -> i64
fn EmailData__sset_SUBJECT (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_SUBJECT = v
    return v
global EmailData__sv_CONTENT = 0:i64
# jsig EmailData__sget_CONTENT -> i64
fn EmailData__sget_CONTENT ()
    returning i64
    (EmailData__clinit)
    return (deref EmailData__sv_CONTENT)
# jsig EmailData__sset_CONTENT i64 -> i64
fn EmailData__sset_CONTENT (v)
    returning i64
    let v = (jI v)
    (EmailData__clinit)
    EmailData__sv_CONTENT = v
    return v
# jsig EmailData__clinit -> i64
fn EmailData__clinit ()
    returning i64
    if ((deref EmailData__sinit) != 0:i64)
        return 0:i64
    EmailData__sinit = 1:i64
    (Object__clinit)
    EmailData__sv_SERVER = (jr_str "EMAIL_SERVER")
    EmailData__sv_NAME = (jr_str "EMAIL_NAME")
    EmailData__sv_FROM = (jr_str "EMAIL_FROM")
    EmailData__sv_TO = (jr_str "EMAIL_TO")
    EmailData__sv_CC = (jr_str "EMAIL_CC")
    EmailData__sv_BCC = (jr_str "EMAIL_BCC")
    EmailData__sv_SUBJECT = (jr_str "EMAIL_SUBJECT")
    EmailData__sv_CONTENT = (jr_str "EMAIL_CONTENT")
    return 0:i64
# jsig EmailData__initFields i64 -> i64
fn EmailData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailData__init_0 i64 -> i64
fn EmailData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailData__initFields this)
    return 0:i64
# jsig EmailData__new_0 -> i64
fn EmailData__new_0 ()
    returning i64
    (EmailData__clinit)
    local this : i64 = (jnew (deref jcid_EmailData) (deref jsize_EmailData))
    (EmailData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


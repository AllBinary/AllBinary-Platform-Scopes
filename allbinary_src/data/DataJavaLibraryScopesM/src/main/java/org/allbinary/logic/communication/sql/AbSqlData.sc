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
# jpackage org.allbinary.logic.communication.sql
# jclass AbSqlData extends Object
global AbSqlData__sinit = 0:i64
global AbSqlData__sv_ANYSINGLECHARACTERMATCH = 0:i64
# jsig AbSqlData__sget_ANYSINGLECHARACTERMATCH -> i64
fn AbSqlData__sget_ANYSINGLECHARACTERMATCH ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_ANYSINGLECHARACTERMATCH)
# jsig AbSqlData__sset_ANYSINGLECHARACTERMATCH i64 -> i64
fn AbSqlData__sset_ANYSINGLECHARACTERMATCH (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_ANYSINGLECHARACTERMATCH = v
    return v
global AbSqlData__sv_ANYMULTICHARACTERMATCH = 0:i64
# jsig AbSqlData__sget_ANYMULTICHARACTERMATCH -> i64
fn AbSqlData__sget_ANYMULTICHARACTERMATCH ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_ANYMULTICHARACTERMATCH)
# jsig AbSqlData__sset_ANYMULTICHARACTERMATCH i64 -> i64
fn AbSqlData__sset_ANYMULTICHARACTERMATCH (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_ANYMULTICHARACTERMATCH = v
    return v
global AbSqlData__sv_MAXNUM = 0:i64
# jsig AbSqlData__sget_MAXNUM -> i64
fn AbSqlData__sget_MAXNUM ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_MAXNUM)
# jsig AbSqlData__sset_MAXNUM i64 -> i64
fn AbSqlData__sset_MAXNUM (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_MAXNUM = v
    return v
global AbSqlData__sv_MINSTRING = 0:i64
# jsig AbSqlData__sget_MINSTRING -> i64
fn AbSqlData__sget_MINSTRING ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_MINSTRING)
# jsig AbSqlData__sset_MINSTRING i64 -> i64
fn AbSqlData__sset_MINSTRING (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_MINSTRING = v
    return v
global AbSqlData__sv_MAXSTRING = 0:i64
# jsig AbSqlData__sget_MAXSTRING -> i64
fn AbSqlData__sget_MAXSTRING ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_MAXSTRING)
# jsig AbSqlData__sset_MAXSTRING i64 -> i64
fn AbSqlData__sset_MAXSTRING (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_MAXSTRING = v
    return v
global AbSqlData__sv_MAXBLOB = 0:i64
# jsig AbSqlData__sget_MAXBLOB -> i64
fn AbSqlData__sget_MAXBLOB ()
    returning i64
    (AbSqlData__clinit)
    return (deref AbSqlData__sv_MAXBLOB)
# jsig AbSqlData__sset_MAXBLOB i64 -> i64
fn AbSqlData__sset_MAXBLOB (v)
    returning i64
    let v = (jI v)
    (AbSqlData__clinit)
    AbSqlData__sv_MAXBLOB = v
    return v
# jsig AbSqlData__clinit -> i64
fn AbSqlData__clinit ()
    returning i64
    if ((deref AbSqlData__sinit) != 0:i64)
        return 0:i64
    AbSqlData__sinit = 1:i64
    (Object__clinit)
    AbSqlData__sv_ANYSINGLECHARACTERMATCH = (jr_str "_")
    AbSqlData__sv_ANYMULTICHARACTERMATCH = (jr_str "%")
    AbSqlData__sv_MAXNUM = 19:i64
    AbSqlData__sv_MINSTRING = 1:i64
    AbSqlData__sv_MAXSTRING = 255:i64
    AbSqlData__sv_MAXBLOB = 32000:i64
    return 0:i64
# jsig AbSqlData__initFields i64 -> i64
fn AbSqlData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbSqlData__init_0 i64 -> i64
fn AbSqlData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlData__initFields this)
    return 0:i64
# jsig AbSqlData__new_0 -> i64
fn AbSqlData__new_0 ()
    returning i64
    (AbSqlData__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlData) (deref jsize_AbSqlData))
    (AbSqlData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


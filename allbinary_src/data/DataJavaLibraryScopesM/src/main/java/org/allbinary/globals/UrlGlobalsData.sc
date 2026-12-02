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
# jpackage org.allbinary.globals
# jclass UrlGlobalsData extends Object
global UrlGlobalsData__sinit = 0:i64
global UrlGlobalsData__sv_NAME = 0:i64
# jsig UrlGlobalsData__sget_NAME -> i64
fn UrlGlobalsData__sget_NAME ()
    returning i64
    (UrlGlobalsData__clinit)
    return (deref UrlGlobalsData__sv_NAME)
# jsig UrlGlobalsData__sset_NAME i64 -> i64
fn UrlGlobalsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UrlGlobalsData__clinit)
    UrlGlobalsData__sv_NAME = v
    return v
global UrlGlobalsData__sv_WEBAPPPATH = 0:i64
# jsig UrlGlobalsData__sget_WEBAPPPATH -> i64
fn UrlGlobalsData__sget_WEBAPPPATH ()
    returning i64
    (UrlGlobalsData__clinit)
    return (deref UrlGlobalsData__sv_WEBAPPPATH)
# jsig UrlGlobalsData__sset_WEBAPPPATH i64 -> i64
fn UrlGlobalsData__sset_WEBAPPPATH (v)
    returning i64
    let v = (jI v)
    (UrlGlobalsData__clinit)
    UrlGlobalsData__sv_WEBAPPPATH = v
    return v
global UrlGlobalsData__sv_TESTINGMODE = 0:i64
# jsig UrlGlobalsData__sget_TESTINGMODE -> i64
fn UrlGlobalsData__sget_TESTINGMODE ()
    returning i64
    (UrlGlobalsData__clinit)
    return (deref UrlGlobalsData__sv_TESTINGMODE)
# jsig UrlGlobalsData__sset_TESTINGMODE i64 -> i64
fn UrlGlobalsData__sset_TESTINGMODE (v)
    returning i64
    let v = (jI v)
    (UrlGlobalsData__clinit)
    UrlGlobalsData__sv_TESTINGMODE = v
    return v
global UrlGlobalsData__sv_TESTINGHTMLPATH = 0:i64
# jsig UrlGlobalsData__sget_TESTINGHTMLPATH -> i64
fn UrlGlobalsData__sget_TESTINGHTMLPATH ()
    returning i64
    (UrlGlobalsData__clinit)
    return (deref UrlGlobalsData__sv_TESTINGHTMLPATH)
# jsig UrlGlobalsData__sset_TESTINGHTMLPATH i64 -> i64
fn UrlGlobalsData__sset_TESTINGHTMLPATH (v)
    returning i64
    let v = (jI v)
    (UrlGlobalsData__clinit)
    UrlGlobalsData__sv_TESTINGHTMLPATH = v
    return v
global UrlGlobalsData__sv_MAINPATH = 0:i64
# jsig UrlGlobalsData__sget_MAINPATH -> i64
fn UrlGlobalsData__sget_MAINPATH ()
    returning i64
    (UrlGlobalsData__clinit)
    return (deref UrlGlobalsData__sv_MAINPATH)
# jsig UrlGlobalsData__sset_MAINPATH i64 -> i64
fn UrlGlobalsData__sset_MAINPATH (v)
    returning i64
    let v = (jI v)
    (UrlGlobalsData__clinit)
    UrlGlobalsData__sv_MAINPATH = v
    return v
# jsig UrlGlobalsData__clinit -> i64
fn UrlGlobalsData__clinit ()
    returning i64
    if ((deref UrlGlobalsData__sinit) != 0:i64)
        return 0:i64
    UrlGlobalsData__sinit = 1:i64
    (Object__clinit)
    UrlGlobalsData__sv_NAME = (jr_str "URLGLOBALS_NAME")
    UrlGlobalsData__sv_WEBAPPPATH = (jr_str "URLGLOBALS_WEBAPPPATH")
    UrlGlobalsData__sv_TESTINGMODE = (jr_str "URLGLOBALS_TESTINGMODE")
    UrlGlobalsData__sv_TESTINGHTMLPATH = (jr_str "URLGLOBALS_TESTINGHTMLPATH")
    UrlGlobalsData__sv_MAINPATH = (jr_str "URLGLOBALS_MAINPATH")
    return 0:i64
# jsig UrlGlobalsData__initFields i64 -> i64
fn UrlGlobalsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UrlGlobalsData__init_0 i64 -> i64
fn UrlGlobalsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UrlGlobalsData__initFields this)
    return 0:i64
# jsig UrlGlobalsData__new_0 -> i64
fn UrlGlobalsData__new_0 ()
    returning i64
    (UrlGlobalsData__clinit)
    local this : i64 = (jnew (deref jcid_UrlGlobalsData) (deref jsize_UrlGlobalsData))
    (UrlGlobalsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


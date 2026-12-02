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
# jpackage org.allbinary.logic.visual.dhtml.html.input
# jclass HtmlInputData extends Object
# jfield HtmlInputData TEXT RADIO CHECKBOX HIDDEN IMAGE PASSWORD RESET SUBMIT TYPES
global HtmlInputData__sinit = 0:i64
global HtmlInputData__sv_instance = 0:i64
# jsig HtmlInputData__sget_instance -> i64
fn HtmlInputData__sget_instance ()
    returning i64
    (HtmlInputData__clinit)
    return (deref HtmlInputData__sv_instance)
# jsig HtmlInputData__sset_instance i64 -> i64
fn HtmlInputData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlInputData__clinit)
    HtmlInputData__sv_instance = v
    return v
# jsig HtmlInputData__clinit -> i64
fn HtmlInputData__clinit ()
    returning i64
    if ((deref HtmlInputData__sinit) != 0:i64)
        return 0:i64
    HtmlInputData__sinit = 1:i64
    (Object__clinit)
    HtmlInputData__sv_instance = (HtmlInputData__new_0)
    return 0:i64
# jsig HtmlInputData__initFields i64 -> i64
fn HtmlInputData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlInputData__uset_TEXT this (jr_str "text"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_RADIO this (jr_str "radio"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_CHECKBOX this (jr_str "checkbox"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_HIDDEN this (jr_str "hidden"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_IMAGE this (jr_str "image"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_PASSWORD this (jr_str "password"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_RESET this (jr_str "reset"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_SUBMIT this (jr_str "submit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInputData__uset_TYPES this (do (let ja1 = (jr_newArray 9:i64)) (jr_aput ja1 0:i64 (HtmlInputData__uget_TEXT this)) (jr_aput ja1 1:i64 (HtmlInputData__uget_RADIO this)) (jr_aput ja1 2:i64 (HtmlInputData__uget_CHECKBOX this)) (jr_aput ja1 3:i64 (HtmlInputData__uget_HIDDEN this)) (jr_aput ja1 4:i64 (HtmlInputData__uget_IMAGE this)) (jr_aput ja1 5:i64 (HtmlInputData__uget_PASSWORD this)) (jr_aput ja1 6:i64 (HtmlInputData__uget_RADIO this)) (jr_aput ja1 7:i64 (HtmlInputData__uget_RESET this)) (jr_aput ja1 8:i64 (HtmlInputData__uget_SUBMIT this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlInputData__init_0 i64 -> i64
fn HtmlInputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HtmlInputData__initFields this)
# jsig HtmlInputData__new_0 -> i64
fn HtmlInputData__new_0 ()
    returning i64
    (HtmlInputData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlInputData) (deref jsize_HtmlInputData))
    (HtmlInputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlInputData__s_getInstance_0 -> i64
fn HtmlInputData__s_getInstance_0 ()
    returning i64
    (HtmlInputData__clinit)
    return (HtmlInputData__sget_instance)


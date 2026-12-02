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
# jpackage org.allbinary.logic.visual.dhtml.html.table
# jclass HtmlTableData extends Object
# jfield HtmlTableData LEFT RIGHT NONE TOP BOTTOM TOPBOT SIDES ALL BORDERED BASIC ROWS FRAMES
global HtmlTableData__sinit = 0:i64
global HtmlTableData__sv_instance = 0:i64
# jsig HtmlTableData__sget_instance -> i64
fn HtmlTableData__sget_instance ()
    returning i64
    (HtmlTableData__clinit)
    return (deref HtmlTableData__sv_instance)
# jsig HtmlTableData__sset_instance i64 -> i64
fn HtmlTableData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlTableData__clinit)
    HtmlTableData__sv_instance = v
    return v
# jsig HtmlTableData__clinit -> i64
fn HtmlTableData__clinit ()
    returning i64
    if ((deref HtmlTableData__sinit) != 0:i64)
        return 0:i64
    HtmlTableData__sinit = 1:i64
    (Object__clinit)
    HtmlTableData__sv_instance = (HtmlTableData__new_0)
    return 0:i64
# jsig HtmlTableData__initFields i64 -> i64
fn HtmlTableData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlTableData__uset_LEFT this (jgetf_LEFT (CommonStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_RIGHT this (jgetf_RIGHT (CommonStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_NONE this (jr_str "none"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_TOP this (jr_str "top"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_BOTTOM this (jr_str "bottom"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_TOPBOT this (jr_str "topbot"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_SIDES this (jr_str "sides"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_ALL this (jr_str "all"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_BORDERED this (jr_str "border"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_BASIC this (jr_str "basic"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_ROWS this (jr_str "rows"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTableData__uset_FRAMES this (do (let ja1 = (jr_newArray 7:i64)) (jr_aput ja1 0:i64 (HtmlTableData__uget_NONE this)) (jr_aput ja1 1:i64 (HtmlTableData__uget_TOP this)) (jr_aput ja1 2:i64 (HtmlTableData__uget_BOTTOM this)) (jr_aput ja1 3:i64 (HtmlTableData__uget_TOPBOT this)) (jr_aput ja1 4:i64 (HtmlTableData__uget_SIDES this)) (jr_aput ja1 5:i64 (HtmlTableData__uget_ALL this)) (jr_aput ja1 6:i64 (HtmlTableData__uget_BORDERED this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlTableData__init_0 i64 -> i64
fn HtmlTableData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HtmlTableData__initFields this)
# jsig HtmlTableData__new_0 -> i64
fn HtmlTableData__new_0 ()
    returning i64
    (HtmlTableData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlTableData) (deref jsize_HtmlTableData))
    (HtmlTableData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlTableData__s_getInstance_0 -> i64
fn HtmlTableData__s_getInstance_0 ()
    returning i64
    (HtmlTableData__clinit)
    return (HtmlTableData__sget_instance)


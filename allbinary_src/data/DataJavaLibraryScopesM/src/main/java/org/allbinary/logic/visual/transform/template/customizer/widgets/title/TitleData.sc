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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
# jclass TitleData extends Object
# jfield TitleData NAME TEXT VIEWNAMEKEY MAXLEN
global TitleData__sinit = 0:i64
global TitleData__sv_instance = 0:i64
# jsig TitleData__sget_instance -> i64
fn TitleData__sget_instance ()
    returning i64
    (TitleData__clinit)
    return (deref TitleData__sv_instance)
# jsig TitleData__sset_instance i64 -> i64
fn TitleData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TitleData__clinit)
    TitleData__sv_instance = v
    return v
# jsig TitleData__clinit -> i64
fn TitleData__clinit ()
    returning i64
    if ((deref TitleData__sinit) != 0:i64)
        return 0:i64
    TitleData__sinit = 1:i64
    (Object__clinit)
    TitleData__sv_instance = (TitleData__new_0)
    return 0:i64
# jsig TitleData__initFields i64 -> i64
fn TitleData__initFields (this)
    returning i64
    let this = (jI this)
    (TitleData__uset_NAME this (jr_str "TITLE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleData__uset_TEXT this (jr_str "TITLE_TEXT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleData__uset_VIEWNAMEKEY this (jr_str "Title"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleData__uset_MAXLEN this 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleData__s_getInstance_0 -> i64
fn TitleData__s_getInstance_0 ()
    returning i64
    (TitleData__clinit)
    return (TitleData__sget_instance)
# jsig TitleData__init_0 i64 -> i64
fn TitleData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleData__initFields this)
    return 0:i64
# jsig TitleData__new_0 -> i64
fn TitleData__new_0 ()
    returning i64
    (TitleData__clinit)
    local this : i64 = (jnew (deref jcid_TitleData) (deref jsize_TitleData))
    (TitleData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


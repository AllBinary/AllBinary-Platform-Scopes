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
# jpackage org.allbinary.logic.visual.theme
# jclass ThemeData extends Object
# jfield ThemeData NAME PATH PREVIEW_IMAGE_NAME PREVIEW_IMAGE_PATH
global ThemeData__sinit = 0:i64
global ThemeData__sv_instance = 0:i64
# jsig ThemeData__sget_instance -> i64
fn ThemeData__sget_instance ()
    returning i64
    (ThemeData__clinit)
    return (deref ThemeData__sv_instance)
# jsig ThemeData__sset_instance i64 -> i64
fn ThemeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThemeData__clinit)
    ThemeData__sv_instance = v
    return v
# jsig ThemeData__clinit -> i64
fn ThemeData__clinit ()
    returning i64
    if ((deref ThemeData__sinit) != 0:i64)
        return 0:i64
    ThemeData__sinit = 1:i64
    (Object__clinit)
    ThemeData__sv_instance = (ThemeData__new_0)
    return 0:i64
# jsig ThemeData__initFields i64 -> i64
fn ThemeData__initFields (this)
    returning i64
    let this = (jI this)
    (ThemeData__uset_NAME this (jr_str "THEME_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeData__uset_PATH this (jr_str "THEME_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeData__uset_PREVIEW_IMAGE_NAME this (jr_str "THEME_PREVIEW_IMAGE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeData__uset_PREVIEW_IMAGE_PATH this (jr_str "THEME_PREVIEW_IMAGE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeData__s_getInstance_0 -> i64
fn ThemeData__s_getInstance_0 ()
    returning i64
    (ThemeData__clinit)
    return (ThemeData__sget_instance)
# jsig ThemeData__init_0 i64 -> i64
fn ThemeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeData__initFields this)
    return 0:i64
# jsig ThemeData__new_0 -> i64
fn ThemeData__new_0 ()
    returning i64
    (ThemeData__clinit)
    local this : i64 = (jnew (deref jcid_ThemeData) (deref jsize_ThemeData))
    (ThemeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jclass ThemesData extends Object
# jfield ThemesData NAME
global ThemesData__sinit = 0:i64
global ThemesData__sv_instance = 0:i64
# jsig ThemesData__sget_instance -> i64
fn ThemesData__sget_instance ()
    returning i64
    (ThemesData__clinit)
    return (deref ThemesData__sv_instance)
# jsig ThemesData__sset_instance i64 -> i64
fn ThemesData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThemesData__clinit)
    ThemesData__sv_instance = v
    return v
# jsig ThemesData__clinit -> i64
fn ThemesData__clinit ()
    returning i64
    if ((deref ThemesData__sinit) != 0:i64)
        return 0:i64
    ThemesData__sinit = 1:i64
    (Object__clinit)
    ThemesData__sv_instance = (ThemesData__new_0)
    return 0:i64
# jsig ThemesData__initFields i64 -> i64
fn ThemesData__initFields (this)
    returning i64
    let this = (jI this)
    (ThemesData__uset_NAME this (jr_str "THEMES_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemesData__s_getInstance_0 -> i64
fn ThemesData__s_getInstance_0 ()
    returning i64
    (ThemesData__clinit)
    return (ThemesData__sget_instance)
# jsig ThemesData__init_0 i64 -> i64
fn ThemesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemesData__initFields this)
    return 0:i64
# jsig ThemesData__new_0 -> i64
fn ThemesData__new_0 ()
    returning i64
    (ThemesData__clinit)
    local this : i64 = (jnew (deref jcid_ThemesData) (deref jsize_ThemesData))
    (ThemesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


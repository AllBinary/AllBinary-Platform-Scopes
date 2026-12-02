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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
# jclass FontFamilyData extends Object
# jfield FontFamilyData NAME VALUE
global FontFamilyData__sinit = 0:i64
global FontFamilyData__sv_instance = 0:i64
# jsig FontFamilyData__sget_instance -> i64
fn FontFamilyData__sget_instance ()
    returning i64
    (FontFamilyData__clinit)
    return (deref FontFamilyData__sv_instance)
# jsig FontFamilyData__sset_instance i64 -> i64
fn FontFamilyData__sset_instance (v)
    returning i64
    let v = (jI v)
    (FontFamilyData__clinit)
    FontFamilyData__sv_instance = v
    return v
# jsig FontFamilyData__clinit -> i64
fn FontFamilyData__clinit ()
    returning i64
    if ((deref FontFamilyData__sinit) != 0:i64)
        return 0:i64
    FontFamilyData__sinit = 1:i64
    (Object__clinit)
    FontFamilyData__sv_instance = (FontFamilyData__new_0)
    return 0:i64
# jsig FontFamilyData__initFields i64 -> i64
fn FontFamilyData__initFields (this)
    returning i64
    let this = (jI this)
    (FontFamilyData__uset_NAME this (jr_str "FONT_FAMILY_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyData__uset_VALUE this (jr_str "font-family"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FontFamilyData__s_getInstance_0 -> i64
fn FontFamilyData__s_getInstance_0 ()
    returning i64
    (FontFamilyData__clinit)
    return (FontFamilyData__sget_instance)
# jsig FontFamilyData__init_0 i64 -> i64
fn FontFamilyData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyData__initFields this)
    return 0:i64
# jsig FontFamilyData__new_0 -> i64
fn FontFamilyData__new_0 ()
    returning i64
    (FontFamilyData__clinit)
    local this : i64 = (jnew (deref jcid_FontFamilyData) (deref jsize_FontFamilyData))
    (FontFamilyData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


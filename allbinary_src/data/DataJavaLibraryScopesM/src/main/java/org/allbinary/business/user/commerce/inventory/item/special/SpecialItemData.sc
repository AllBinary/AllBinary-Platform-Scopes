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
# jpackage org.allbinary.business.user.commerce.inventory.item.special
# jclass SpecialItemData extends Object
global SpecialItemData__sinit = 0:i64
global SpecialItemData__sv_START_TIME = 0:i64
# jsig SpecialItemData__sget_START_TIME -> i64
fn SpecialItemData__sget_START_TIME ()
    returning i64
    (SpecialItemData__clinit)
    return (deref SpecialItemData__sv_START_TIME)
# jsig SpecialItemData__sset_START_TIME i64 -> i64
fn SpecialItemData__sset_START_TIME (v)
    returning i64
    let v = (jI v)
    (SpecialItemData__clinit)
    SpecialItemData__sv_START_TIME = v
    return v
global SpecialItemData__sv_END_TIME = 0:i64
# jsig SpecialItemData__sget_END_TIME -> i64
fn SpecialItemData__sget_END_TIME ()
    returning i64
    (SpecialItemData__clinit)
    return (deref SpecialItemData__sv_END_TIME)
# jsig SpecialItemData__sset_END_TIME i64 -> i64
fn SpecialItemData__sset_END_TIME (v)
    returning i64
    let v = (jI v)
    (SpecialItemData__clinit)
    SpecialItemData__sv_END_TIME = v
    return v
# jsig SpecialItemData__clinit -> i64
fn SpecialItemData__clinit ()
    returning i64
    if ((deref SpecialItemData__sinit) != 0:i64)
        return 0:i64
    SpecialItemData__sinit = 1:i64
    (Object__clinit)
    SpecialItemData__sv_START_TIME = (jr_str "SPECIALITEM_START_TIME")
    SpecialItemData__sv_END_TIME = (jr_str "SPECIALITEM_END_TIME")
    return 0:i64
# jsig SpecialItemData__initFields i64 -> i64
fn SpecialItemData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialItemData__init_0 i64 -> i64
fn SpecialItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpecialItemData__initFields this)
# jsig SpecialItemData__new_0 -> i64
fn SpecialItemData__new_0 ()
    returning i64
    (SpecialItemData__clinit)
    local this : i64 = (jnew (deref jcid_SpecialItemData) (deref jsize_SpecialItemData))
    (SpecialItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


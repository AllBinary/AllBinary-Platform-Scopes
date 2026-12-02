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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.special
# jclass SpecialItemsEntityFactory extends Object
# jfield SpecialItemsEntityFactory logUtil
global SpecialItemsEntityFactory__sinit = 0:i64
global SpecialItemsEntityFactory__sv_instance = 0:i64
# jsig SpecialItemsEntityFactory__sget_instance -> i64
fn SpecialItemsEntityFactory__sget_instance ()
    returning i64
    (SpecialItemsEntityFactory__clinit)
    return (deref SpecialItemsEntityFactory__sv_instance)
# jsig SpecialItemsEntityFactory__sset_instance i64 -> i64
fn SpecialItemsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SpecialItemsEntityFactory__clinit)
    SpecialItemsEntityFactory__sv_instance = v
    return v
# jsig SpecialItemsEntityFactory__clinit -> i64
fn SpecialItemsEntityFactory__clinit ()
    returning i64
    if ((deref SpecialItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    SpecialItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    SpecialItemsEntityFactory__sv_instance = (SpecialItemsEntityFactory__new_0)
    return 0:i64
# jsig SpecialItemsEntityFactory__initFields i64 -> i64
fn SpecialItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SpecialItemsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpecialItemsEntityFactory__s_getInstance_0 -> i64
fn SpecialItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (SpecialItemsEntityFactory__clinit)
    return (SpecialItemsEntityFactory__sget_instance)
# jsig SpecialItemsEntityFactory__init_0 i64 -> i64
fn SpecialItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialItemsEntityFactory__initFields this)
    return 0:i64
# jsig SpecialItemsEntityFactory__new_0 -> i64
fn SpecialItemsEntityFactory__new_0 ()
    returning i64
    (SpecialItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_SpecialItemsEntityFactory) (deref jsize_SpecialItemsEntityFactory))
    (SpecialItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialItemsEntityFactory__m_getSpecialItemsEntityInstance_0 i64 -> i64
fn SpecialItemsEntityFactory__m_getSpecialItemsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (SpecialItemsEntity__new_0)


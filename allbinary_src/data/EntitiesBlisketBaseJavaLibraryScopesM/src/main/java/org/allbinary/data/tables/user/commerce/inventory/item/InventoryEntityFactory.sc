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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item
# jclass InventoryEntityFactory extends Object
# jfield InventoryEntityFactory logUtil
global InventoryEntityFactory__sinit = 0:i64
global InventoryEntityFactory__sv_instance = 0:i64
# jsig InventoryEntityFactory__sget_instance -> i64
fn InventoryEntityFactory__sget_instance ()
    returning i64
    (InventoryEntityFactory__clinit)
    return (deref InventoryEntityFactory__sv_instance)
# jsig InventoryEntityFactory__sset_instance i64 -> i64
fn InventoryEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InventoryEntityFactory__clinit)
    InventoryEntityFactory__sv_instance = v
    return v
# jsig InventoryEntityFactory__clinit -> i64
fn InventoryEntityFactory__clinit ()
    returning i64
    if ((deref InventoryEntityFactory__sinit) != 0:i64)
        return 0:i64
    InventoryEntityFactory__sinit = 1:i64
    (Object__clinit)
    InventoryEntityFactory__sv_instance = (InventoryEntityFactory__new_0)
    return 0:i64
# jsig InventoryEntityFactory__initFields i64 -> i64
fn InventoryEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntityFactory__s_getInstance_0 -> i64
fn InventoryEntityFactory__s_getInstance_0 ()
    returning i64
    (InventoryEntityFactory__clinit)
    return (InventoryEntityFactory__sget_instance)
# jsig InventoryEntityFactory__init_0 i64 -> i64
fn InventoryEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryEntityFactory__initFields this)
    return 0:i64
# jsig InventoryEntityFactory__new_0 -> i64
fn InventoryEntityFactory__new_0 ()
    returning i64
    (InventoryEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_InventoryEntityFactory) (deref jsize_InventoryEntityFactory))
    (InventoryEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryEntityFactory__m_getInventoryEntityInstance_0 i64 -> i64
fn InventoryEntityFactory__m_getInventoryEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (InventoryEntity__new_0)


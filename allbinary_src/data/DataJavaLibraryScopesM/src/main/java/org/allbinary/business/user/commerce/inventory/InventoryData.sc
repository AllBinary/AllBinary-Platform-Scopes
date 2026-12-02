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
# jpackage org.allbinary.business.user.commerce.inventory
# jclass InventoryData extends Object
global InventoryData__sinit = 0:i64
global InventoryData__sv_INVENTORY = 0:i64
# jsig InventoryData__sget_INVENTORY -> i64
fn InventoryData__sget_INVENTORY ()
    returning i64
    (InventoryData__clinit)
    return (deref InventoryData__sv_INVENTORY)
# jsig InventoryData__sset_INVENTORY i64 -> i64
fn InventoryData__sset_INVENTORY (v)
    returning i64
    let v = (jI v)
    (InventoryData__clinit)
    InventoryData__sv_INVENTORY = v
    return v
# jsig InventoryData__clinit -> i64
fn InventoryData__clinit ()
    returning i64
    if ((deref InventoryData__sinit) != 0:i64)
        return 0:i64
    InventoryData__sinit = 1:i64
    (Object__clinit)
    InventoryData__sv_INVENTORY = (jr_str "INVENTORY")
    return 0:i64
# jsig InventoryData__initFields i64 -> i64
fn InventoryData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InventoryData__init_0 i64 -> i64
fn InventoryData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventoryData__initFields this)
# jsig InventoryData__new_0 -> i64
fn InventoryData__new_0 ()
    returning i64
    (InventoryData__clinit)
    local this : i64 = (jnew (deref jcid_InventoryData) (deref jsize_InventoryData))
    (InventoryData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


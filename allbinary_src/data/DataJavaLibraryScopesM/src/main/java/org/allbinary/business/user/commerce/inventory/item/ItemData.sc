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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass ItemData extends Object
global ItemData__sinit = 0:i64
global ItemData__sv_ITEM = 0:i64
# jsig ItemData__sget_ITEM -> i64
fn ItemData__sget_ITEM ()
    returning i64
    (ItemData__clinit)
    return (deref ItemData__sv_ITEM)
# jsig ItemData__sset_ITEM i64 -> i64
fn ItemData__sset_ITEM (v)
    returning i64
    let v = (jI v)
    (ItemData__clinit)
    ItemData__sv_ITEM = v
    return v
# jsig ItemData__clinit -> i64
fn ItemData__clinit ()
    returning i64
    if ((deref ItemData__sinit) != 0:i64)
        return 0:i64
    ItemData__sinit = 1:i64
    (Object__clinit)
    ItemData__sv_ITEM = (jr_str "ITEM")
    return 0:i64
# jsig ItemData__initFields i64 -> i64
fn ItemData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemData__init_0 i64 -> i64
fn ItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemData__initFields this)
# jsig ItemData__new_0 -> i64
fn ItemData__new_0 ()
    returning i64
    (ItemData__clinit)
    local this : i64 = (jnew (deref jcid_ItemData) (deref jsize_ItemData))
    (ItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


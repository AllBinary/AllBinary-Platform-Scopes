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
# jclass ItemInfo extends Object
# jfield ItemInfo type view data creationDate lastModified
global ItemInfo__sinit = 0:i64
# jsig ItemInfo__clinit -> i64
fn ItemInfo__clinit ()
    returning i64
    if ((deref ItemInfo__sinit) != 0:i64)
        return 0:i64
    ItemInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ItemInfo__initFields i64 -> i64
fn ItemInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemInfo__init_0 i64 -> i64
fn ItemInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ItemInfo__initFields this)
    return 0:i64
# jsig ItemInfo__new_0 -> i64
fn ItemInfo__new_0 ()
    returning i64
    (ItemInfo__clinit)
    local this : i64 = (jnew (deref jcid_ItemInfo) (deref jsize_ItemInfo))
    (ItemInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


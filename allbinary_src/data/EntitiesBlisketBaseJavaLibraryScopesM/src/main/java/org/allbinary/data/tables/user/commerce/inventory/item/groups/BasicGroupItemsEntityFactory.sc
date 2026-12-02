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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.groups
# jclass BasicGroupItemsEntityFactory extends Object
# jfield BasicGroupItemsEntityFactory logUtil
global BasicGroupItemsEntityFactory__sinit = 0:i64
global BasicGroupItemsEntityFactory__sv_instance = 0:i64
# jsig BasicGroupItemsEntityFactory__sget_instance -> i64
fn BasicGroupItemsEntityFactory__sget_instance ()
    returning i64
    (BasicGroupItemsEntityFactory__clinit)
    return (deref BasicGroupItemsEntityFactory__sv_instance)
# jsig BasicGroupItemsEntityFactory__sset_instance i64 -> i64
fn BasicGroupItemsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicGroupItemsEntityFactory__clinit)
    BasicGroupItemsEntityFactory__sv_instance = v
    return v
# jsig BasicGroupItemsEntityFactory__clinit -> i64
fn BasicGroupItemsEntityFactory__clinit ()
    returning i64
    if ((deref BasicGroupItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    BasicGroupItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    BasicGroupItemsEntityFactory__sv_instance = (BasicGroupItemsEntityFactory__new_0)
    return 0:i64
# jsig BasicGroupItemsEntityFactory__initFields i64 -> i64
fn BasicGroupItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGroupItemsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntityFactory__s_getInstance_0 -> i64
fn BasicGroupItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (BasicGroupItemsEntityFactory__clinit)
    return (BasicGroupItemsEntityFactory__sget_instance)
# jsig BasicGroupItemsEntityFactory__init_0 i64 -> i64
fn BasicGroupItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsEntityFactory__initFields this)
    return 0:i64
# jsig BasicGroupItemsEntityFactory__new_0 -> i64
fn BasicGroupItemsEntityFactory__new_0 ()
    returning i64
    (BasicGroupItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGroupItemsEntityFactory) (deref jsize_BasicGroupItemsEntityFactory))
    (BasicGroupItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGroupItemsEntityFactory__m_getBasicGroupItemsEntityInstance_0 i64 -> i64
fn BasicGroupItemsEntityFactory__m_getBasicGroupItemsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (BasicGroupItemsEntity__new_0)


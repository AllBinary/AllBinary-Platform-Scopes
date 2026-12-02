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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.customs
# jclass CustomItemsEntityFactory extends Object
# jfield CustomItemsEntityFactory logUtil
global CustomItemsEntityFactory__sinit = 0:i64
global CustomItemsEntityFactory__sv_instance = 0:i64
# jsig CustomItemsEntityFactory__sget_instance -> i64
fn CustomItemsEntityFactory__sget_instance ()
    returning i64
    (CustomItemsEntityFactory__clinit)
    return (deref CustomItemsEntityFactory__sv_instance)
# jsig CustomItemsEntityFactory__sset_instance i64 -> i64
fn CustomItemsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CustomItemsEntityFactory__clinit)
    CustomItemsEntityFactory__sv_instance = v
    return v
# jsig CustomItemsEntityFactory__clinit -> i64
fn CustomItemsEntityFactory__clinit ()
    returning i64
    if ((deref CustomItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    CustomItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    CustomItemsEntityFactory__sv_instance = (CustomItemsEntityFactory__new_0)
    return 0:i64
# jsig CustomItemsEntityFactory__initFields i64 -> i64
fn CustomItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CustomItemsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsEntityFactory__s_getInstance_0 -> i64
fn CustomItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (CustomItemsEntityFactory__clinit)
    return (CustomItemsEntityFactory__sget_instance)
# jsig CustomItemsEntityFactory__init_0 i64 -> i64
fn CustomItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsEntityFactory__initFields this)
    return 0:i64
# jsig CustomItemsEntityFactory__new_0 -> i64
fn CustomItemsEntityFactory__new_0 ()
    returning i64
    (CustomItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomItemsEntityFactory) (deref jsize_CustomItemsEntityFactory))
    (CustomItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomItemsEntityFactory__m_getCustomItemsEntityInstance_0 i64 -> i64
fn CustomItemsEntityFactory__m_getCustomItemsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (CustomItemsEntity__new_0)


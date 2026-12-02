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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.options
# jclass XmlOptionItemsEntityFactory extends Object
# jfield XmlOptionItemsEntityFactory logUtil
global XmlOptionItemsEntityFactory__sinit = 0:i64
global XmlOptionItemsEntityFactory__sv_instance = 0:i64
# jsig XmlOptionItemsEntityFactory__sget_instance -> i64
fn XmlOptionItemsEntityFactory__sget_instance ()
    returning i64
    (XmlOptionItemsEntityFactory__clinit)
    return (deref XmlOptionItemsEntityFactory__sv_instance)
# jsig XmlOptionItemsEntityFactory__sset_instance i64 -> i64
fn XmlOptionItemsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemsEntityFactory__clinit)
    XmlOptionItemsEntityFactory__sv_instance = v
    return v
# jsig XmlOptionItemsEntityFactory__clinit -> i64
fn XmlOptionItemsEntityFactory__clinit ()
    returning i64
    if ((deref XmlOptionItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    XmlOptionItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    XmlOptionItemsEntityFactory__sv_instance = (XmlOptionItemsEntityFactory__new_0)
    return 0:i64
# jsig XmlOptionItemsEntityFactory__initFields i64 -> i64
fn XmlOptionItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (XmlOptionItemsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsEntityFactory__s_getInstance_0 -> i64
fn XmlOptionItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (XmlOptionItemsEntityFactory__clinit)
    return (XmlOptionItemsEntityFactory__sget_instance)
# jsig XmlOptionItemsEntityFactory__init_0 i64 -> i64
fn XmlOptionItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsEntityFactory__initFields this)
    return 0:i64
# jsig XmlOptionItemsEntityFactory__new_0 -> i64
fn XmlOptionItemsEntityFactory__new_0 ()
    returning i64
    (XmlOptionItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_XmlOptionItemsEntityFactory) (deref jsize_XmlOptionItemsEntityFactory))
    (XmlOptionItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlOptionItemsEntityFactory__m_getXmlOptionItemsEntityInstance_0 i64 -> i64
fn XmlOptionItemsEntityFactory__m_getXmlOptionItemsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (XmlOptionItemsEntity__new_0)


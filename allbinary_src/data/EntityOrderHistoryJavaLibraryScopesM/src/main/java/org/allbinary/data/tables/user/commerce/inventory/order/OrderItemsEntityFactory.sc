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
# jpackage org.allbinary.data.tables.user.commerce.inventory.order
# jclass OrderItemsEntityFactory extends Object
global OrderItemsEntityFactory__sinit = 0:i64
# jsig OrderItemsEntityFactory__clinit -> i64
fn OrderItemsEntityFactory__clinit ()
    returning i64
    if ((deref OrderItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    OrderItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OrderItemsEntityFactory__initFields i64 -> i64
fn OrderItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrderItemsEntityFactory__init_0 i64 -> i64
fn OrderItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsEntityFactory__initFields this)
    return 0:i64
# jsig OrderItemsEntityFactory__new_0 -> i64
fn OrderItemsEntityFactory__new_0 ()
    returning i64
    (OrderItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_OrderItemsEntityFactory) (deref jsize_OrderItemsEntityFactory))
    (OrderItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderItemsEntityFactory__s_getInstance_0 -> i64
fn OrderItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (OrderItemsEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (OrderItemsEntity__new_0)


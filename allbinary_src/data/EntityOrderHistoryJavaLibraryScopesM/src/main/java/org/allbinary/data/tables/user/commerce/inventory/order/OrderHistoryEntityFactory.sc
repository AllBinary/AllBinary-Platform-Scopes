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
# jclass OrderHistoryEntityFactory extends Object
global OrderHistoryEntityFactory__sinit = 0:i64
# jsig OrderHistoryEntityFactory__clinit -> i64
fn OrderHistoryEntityFactory__clinit ()
    returning i64
    if ((deref OrderHistoryEntityFactory__sinit) != 0:i64)
        return 0:i64
    OrderHistoryEntityFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OrderHistoryEntityFactory__initFields i64 -> i64
fn OrderHistoryEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrderHistoryEntityFactory__init_0 i64 -> i64
fn OrderHistoryEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryEntityFactory__initFields this)
    return 0:i64
# jsig OrderHistoryEntityFactory__new_0 -> i64
fn OrderHistoryEntityFactory__new_0 ()
    returning i64
    (OrderHistoryEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryEntityFactory) (deref jsize_OrderHistoryEntityFactory))
    (OrderHistoryEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistoryEntityFactory__s_getInstance_0 -> i64
fn OrderHistoryEntityFactory__s_getInstance_0 ()
    returning i64
    (OrderHistoryEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (OrderHistoryEntity__new_0)


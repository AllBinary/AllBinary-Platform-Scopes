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
# jpackage admin.tags
# jclass BasicGroupItemsTag extends TableTag
# jfield BasicGroupItemsTag propertiesHashMap
global BasicGroupItemsTag__sinit = 0:i64
# jsig BasicGroupItemsTag__clinit -> i64
fn BasicGroupItemsTag__clinit ()
    returning i64
    if ((deref BasicGroupItemsTag__sinit) != 0:i64)
        return 0:i64
    BasicGroupItemsTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig BasicGroupItemsTag__initFields i64 -> i64
fn BasicGroupItemsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGroupItemsTag__init_0 i64 -> i64
fn BasicGroupItemsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xBasicGroupItemsHelperFactory this (BasicGroupItemsHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xBasicGroupItemsRequestHelperFactory this (BasicGroupItemsRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsTag__new_0 -> i64
fn BasicGroupItemsTag__new_0 ()
    returning i64
    (BasicGroupItemsTag__clinit)
    local this : i64 = (jnew (deref jcid_BasicGroupItemsTag) (deref jsize_BasicGroupItemsTag))
    (BasicGroupItemsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


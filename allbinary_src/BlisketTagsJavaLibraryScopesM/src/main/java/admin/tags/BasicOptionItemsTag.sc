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
# jclass BasicOptionItemsTag extends TableTag
# jfield BasicOptionItemsTag propertiesHashMap
global BasicOptionItemsTag__sinit = 0:i64
# jsig BasicOptionItemsTag__clinit -> i64
fn BasicOptionItemsTag__clinit ()
    returning i64
    if ((deref BasicOptionItemsTag__sinit) != 0:i64)
        return 0:i64
    BasicOptionItemsTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig BasicOptionItemsTag__initFields i64 -> i64
fn BasicOptionItemsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicOptionItemsTag__init_0 i64 -> i64
fn BasicOptionItemsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xBasicOptionItemsHelperFactory this (BasicOptionItemsHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xBasicOptionItemsRequestHelperFactory this (BasicOptionItemsRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsTag__new_0 -> i64
fn BasicOptionItemsTag__new_0 ()
    returning i64
    (BasicOptionItemsTag__clinit)
    local this : i64 = (jnew (deref jcid_BasicOptionItemsTag) (deref jsize_BasicOptionItemsTag))
    (BasicOptionItemsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


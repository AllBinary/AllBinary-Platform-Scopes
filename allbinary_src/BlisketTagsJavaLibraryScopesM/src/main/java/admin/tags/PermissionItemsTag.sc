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
# jclass PermissionItemsTag extends TableTag
global PermissionItemsTag__sinit = 0:i64
# jsig PermissionItemsTag__clinit -> i64
fn PermissionItemsTag__clinit ()
    returning i64
    if ((deref PermissionItemsTag__sinit) != 0:i64)
        return 0:i64
    PermissionItemsTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig PermissionItemsTag__initFields i64 -> i64
fn PermissionItemsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PermissionItemsTag__init_0 i64 -> i64
fn PermissionItemsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xPermissionItemsHelperFactory this (PermissionItemsHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xPermissionItemsRequestHelperFactory this (PermissionItemsRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsTag__new_0 -> i64
fn PermissionItemsTag__new_0 ()
    returning i64
    (PermissionItemsTag__clinit)
    local this : i64 = (jnew (deref jcid_PermissionItemsTag) (deref jsize_PermissionItemsTag))
    (PermissionItemsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


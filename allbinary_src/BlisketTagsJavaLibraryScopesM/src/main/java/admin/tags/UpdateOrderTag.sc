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
# jclass UpdateOrderTag extends TableTag
global UpdateOrderTag__sinit = 0:i64
# jsig UpdateOrderTag__clinit -> i64
fn UpdateOrderTag__clinit ()
    returning i64
    if ((deref UpdateOrderTag__sinit) != 0:i64)
        return 0:i64
    UpdateOrderTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig UpdateOrderTag__initFields i64 -> i64
fn UpdateOrderTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UpdateOrderTag__init_0 i64 -> i64
fn UpdateOrderTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xUpdateOrderHelperFactory this (UpdateOrderHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xUpdateOrderHelperFactory this (UpdateOrderHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateOrderTag__new_0 -> i64
fn UpdateOrderTag__new_0 ()
    returning i64
    (UpdateOrderTag__clinit)
    local this : i64 = (jnew (deref jcid_UpdateOrderTag) (deref jsize_UpdateOrderTag))
    (UpdateOrderTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


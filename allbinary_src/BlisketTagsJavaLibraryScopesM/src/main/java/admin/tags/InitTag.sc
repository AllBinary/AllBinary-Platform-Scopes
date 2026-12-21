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
# jclass InitTag extends TableTag
global InitTag__sinit = 0:i64
# jsig InitTag__clinit -> i64
fn InitTag__clinit ()
    returning i64
    if ((deref InitTag__sinit) != 0:i64)
        return 0:i64
    InitTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig InitTag__initFields i64 -> i64
fn InitTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InitTag__init_0 i64 -> i64
fn InitTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xInitHelperFactory this (InitHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xInitHelperFactory this (InitHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitTag__new_0 -> i64
fn InitTag__new_0 ()
    returning i64
    (InitTag__clinit)
    local this : i64 = (jnew (deref jcid_InitTag) (deref jsize_InitTag))
    (InitTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


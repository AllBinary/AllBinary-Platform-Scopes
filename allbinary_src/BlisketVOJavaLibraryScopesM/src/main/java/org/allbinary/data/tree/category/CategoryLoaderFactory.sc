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
# jpackage org.allbinary.data.tree.category
# jclass CategoryLoaderFactory extends Object
global CategoryLoaderFactory__sinit = 0:i64
# jsig CategoryLoaderFactory__clinit -> i64
fn CategoryLoaderFactory__clinit ()
    returning i64
    if ((deref CategoryLoaderFactory__sinit) != 0:i64)
        return 0:i64
    CategoryLoaderFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryLoaderFactory__initFields i64 -> i64
fn CategoryLoaderFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryLoaderFactory__init_0 i64 -> i64
fn CategoryLoaderFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryLoaderFactory__initFields this)
    return 0:i64
# jsig CategoryLoaderFactory__new_0 -> i64
fn CategoryLoaderFactory__new_0 ()
    returning i64
    (CategoryLoaderFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryLoaderFactory) (deref jsize_CategoryLoaderFactory))
    (CategoryLoaderFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryLoaderFactory__s_getInstance_1__pO i64 -> i64
fn CategoryLoaderFactory__s_getInstance_1__pO (p_categoryFactoryInterface)
    returning i64
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    (CategoryLoaderFactory__clinit)
    local l_categoryFactoryInterface : i64 = p_categoryFactoryInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (CategoryLoader__new_1 (deref l_categoryFactoryInterface))


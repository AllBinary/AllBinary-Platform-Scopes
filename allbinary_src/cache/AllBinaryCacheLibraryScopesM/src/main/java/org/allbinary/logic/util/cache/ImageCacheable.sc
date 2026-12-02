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
# jpackage org.allbinary.logic.util.cache
# jclass ImageCacheable extends Object
# jfield ImageCacheable name
global ImageCacheable__sinit = 0:i64
# jsig ImageCacheable__clinit -> i64
fn ImageCacheable__clinit ()
    returning i64
    if ((deref ImageCacheable__sinit) != 0:i64)
        return 0:i64
    ImageCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageCacheable__initFields i64 -> i64
fn ImageCacheable__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCacheable__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheable__init_2 i64 i64 i64 -> i64
fn ImageCacheable__init_2 (this p_name p_anyType)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_anyType = (jI p_anyType)
    local l_name : i64 = p_name
    local l_anyType : i64 = p_anyType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheable__initFields this)
    return 0:i64
# jsig ImageCacheable__new_2 i64 i64 -> i64
fn ImageCacheable__new_2 (p_name p_anyType)
    returning i64
    let p_name = (jI p_name)
    let p_anyType = (jI p_anyType)
    (ImageCacheable__clinit)
    local this : i64 = (jnew (deref jcid_ImageCacheable) (deref jsize_ImageCacheable))
    (ImageCacheable__init_2 (deref this) p_name p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCacheable__m_getKey_0 i64 -> i64
fn ImageCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (ImageCacheable__uget_name this)
# jsig ImageCacheable__m_toString_0 i64 -> i64
fn ImageCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (ImageCacheable__uget_name this)


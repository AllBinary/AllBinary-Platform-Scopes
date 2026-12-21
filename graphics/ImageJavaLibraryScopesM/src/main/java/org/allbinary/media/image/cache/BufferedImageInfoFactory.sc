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
# jpackage org.allbinary.media.image.cache
# jclass BufferedImageInfoFactory extends Object
global BufferedImageInfoFactory__sinit = 0:i64
global BufferedImageInfoFactory__sv_hashMap = 0:i64
# jsig BufferedImageInfoFactory__sget_hashMap -> i64
fn BufferedImageInfoFactory__sget_hashMap ()
    returning i64
    (BufferedImageInfoFactory__clinit)
    return (deref BufferedImageInfoFactory__sv_hashMap)
# jsig BufferedImageInfoFactory__sset_hashMap i64 -> i64
fn BufferedImageInfoFactory__sset_hashMap (v)
    returning i64
    let v = (jI v)
    (BufferedImageInfoFactory__clinit)
    BufferedImageInfoFactory__sv_hashMap = v
    return v
# jsig BufferedImageInfoFactory__clinit -> i64
fn BufferedImageInfoFactory__clinit ()
    returning i64
    if ((deref BufferedImageInfoFactory__sinit) != 0:i64)
        return 0:i64
    BufferedImageInfoFactory__sinit = 1:i64
    (Object__clinit)
    BufferedImageInfoFactory__sv_hashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig BufferedImageInfoFactory__initFields i64 -> i64
fn BufferedImageInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedImageInfoFactory__init_0 i64 -> i64
fn BufferedImageInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedImageInfoFactory__initFields this)
    return 0:i64
# jsig BufferedImageInfoFactory__new_0 -> i64
fn BufferedImageInfoFactory__new_0 ()
    returning i64
    (BufferedImageInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImageInfoFactory) (deref jsize_BufferedImageInfoFactory))
    (BufferedImageInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImageInfoFactory__s_getInstance_3__pIII i64 i64 i64 -> i64
fn BufferedImageInfoFactory__s_getInstance_3__pIII (p_width p_height p_type)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_type = (jI p_type)
    (BufferedImageInfoFactory__clinit)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_type : i64 = p_type
    local l_stringbuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringbuffer) (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringbuffer) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringbuffer) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_key : i64 = (jm_toString_0 (deref l_stringbuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageInfo : i64 = (jm_get_1__hS (BufferedImageInfoFactory__sget_hashMap) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_bufferedImageInfo) == 0:i64)))
        l_bufferedImageInfo = (BufferedImageInfo__new_3 (deref l_width) (deref l_height) (deref l_type))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSO__xString_BufferedImageInfo (BufferedImageInfoFactory__sget_hashMap) (deref l_key) (deref l_bufferedImageInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_bufferedImageInfo)


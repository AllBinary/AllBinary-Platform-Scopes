#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage javax.microedition.lcdui
# jclass NullImage extends Object
global NullImage__sinit = 0:i64
global NullImage__sv_NULL_IMAGE_ARRAY = 0:i64
# jsig NullImage__sget_NULL_IMAGE_ARRAY -> i64
fn NullImage__sget_NULL_IMAGE_ARRAY ()
    returning i64
    (NullImage__clinit)
    return (deref NullImage__sv_NULL_IMAGE_ARRAY)
# jsig NullImage__sset_NULL_IMAGE_ARRAY i64 -> i64
fn NullImage__sset_NULL_IMAGE_ARRAY (v)
    returning i64
    let v = (jI v)
    (NullImage__clinit)
    NullImage__sv_NULL_IMAGE_ARRAY = v
    return v
global NullImage__sv_NULL_IMAGE = 0:i64
# jsig NullImage__sget_NULL_IMAGE -> i64
fn NullImage__sget_NULL_IMAGE ()
    returning i64
    (NullImage__clinit)
    return (deref NullImage__sv_NULL_IMAGE)
# jsig NullImage__sset_NULL_IMAGE i64 -> i64
fn NullImage__sset_NULL_IMAGE (v)
    returning i64
    let v = (jI v)
    (NullImage__clinit)
    NullImage__sv_NULL_IMAGE = v
    return v
# jsig NullImage__clinit -> i64
fn NullImage__clinit ()
    returning i64
    if ((deref NullImage__sinit) != 0:i64)
        return 0:i64
    NullImage__sinit = 1:i64
    (Object__clinit)
    NullImage__sv_NULL_IMAGE_ARRAY = (jr_newArray 0:i64)
    NullImage__sv_NULL_IMAGE = (Image__new_0)
    return 0:i64
# jsig NullImage__initFields i64 -> i64
fn NullImage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullImage__init_0 i64 -> i64
fn NullImage__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullImage__initFields this)
# jsig NullImage__new_0 -> i64
fn NullImage__new_0 ()
    returning i64
    (NullImage__clinit)
    local this : i64 = (jnew (deref jcid_NullImage) (deref jsize_NullImage))
    (NullImage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


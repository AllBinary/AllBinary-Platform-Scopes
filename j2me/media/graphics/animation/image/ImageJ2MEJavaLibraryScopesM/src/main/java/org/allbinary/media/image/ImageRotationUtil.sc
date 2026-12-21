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
# jpackage org.allbinary.media.image
# jclass ImageRotationUtil extends Object
# jfield ImageRotationUtil anchor
global ImageRotationUtil__sinit = 0:i64
global ImageRotationUtil__sv_instance = 0:i64
# jsig ImageRotationUtil__sget_instance -> i64
fn ImageRotationUtil__sget_instance ()
    returning i64
    (ImageRotationUtil__clinit)
    return (deref ImageRotationUtil__sv_instance)
# jsig ImageRotationUtil__sset_instance i64 -> i64
fn ImageRotationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageRotationUtil__clinit)
    ImageRotationUtil__sv_instance = v
    return v
# jsig ImageRotationUtil__clinit -> i64
fn ImageRotationUtil__clinit ()
    returning i64
    if ((deref ImageRotationUtil__sinit) != 0:i64)
        return 0:i64
    ImageRotationUtil__sinit = 1:i64
    (Object__clinit)
    ImageRotationUtil__sv_instance = (ImageRotationUtil__new_0)
    return 0:i64
# jsig ImageRotationUtil__initFields i64 -> i64
fn ImageRotationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageRotationUtil__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageRotationUtil__s_getInstance_0 -> i64
fn ImageRotationUtil__s_getInstance_0 ()
    returning i64
    (ImageRotationUtil__clinit)
    return (ImageRotationUtil__sget_instance)
# jsig ImageRotationUtil__init_0 i64 -> i64
fn ImageRotationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageRotationUtil__initFields this)
    return 0:i64
# jsig ImageRotationUtil__new_0 -> i64
fn ImageRotationUtil__new_0 ()
    returning i64
    (ImageRotationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageRotationUtil) (deref jsize_ImageRotationUtil))
    (ImageRotationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageRotationUtil__m_createRotatedImage_2__pOI__xImage_int i64 i64 i64 -> i64
fn ImageRotationUtil__m_createRotatedImage_2__pOI__xImage_int (this p_originalImage p_rotationInDegrees)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_rotationInDegrees = (jI p_rotationInDegrees)
    local l_originalImage : i64 = p_originalImage
    local l_rotationInDegrees : i64 = p_rotationInDegrees
    return (deref l_originalImage)


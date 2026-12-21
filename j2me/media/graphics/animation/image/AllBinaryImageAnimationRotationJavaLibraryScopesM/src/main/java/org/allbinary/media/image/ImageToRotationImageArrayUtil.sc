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
# jclass ImageToRotationImageArrayUtil extends Object
global ImageToRotationImageArrayUtil__sinit = 0:i64
global ImageToRotationImageArrayUtil__sv_instance = 0:i64
# jsig ImageToRotationImageArrayUtil__sget_instance -> i64
fn ImageToRotationImageArrayUtil__sget_instance ()
    returning i64
    (ImageToRotationImageArrayUtil__clinit)
    return (deref ImageToRotationImageArrayUtil__sv_instance)
# jsig ImageToRotationImageArrayUtil__sset_instance i64 -> i64
fn ImageToRotationImageArrayUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageToRotationImageArrayUtil__clinit)
    ImageToRotationImageArrayUtil__sv_instance = v
    return v
# jsig ImageToRotationImageArrayUtil__clinit -> i64
fn ImageToRotationImageArrayUtil__clinit ()
    returning i64
    if ((deref ImageToRotationImageArrayUtil__sinit) != 0:i64)
        return 0:i64
    ImageToRotationImageArrayUtil__sinit = 1:i64
    (Object__clinit)
    ImageToRotationImageArrayUtil__sv_instance = (ImageToRotationImageArrayUtil__new_0)
    return 0:i64
# jsig ImageToRotationImageArrayUtil__initFields i64 -> i64
fn ImageToRotationImageArrayUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToRotationImageArrayUtil__s_getInstance_0 -> i64
fn ImageToRotationImageArrayUtil__s_getInstance_0 ()
    returning i64
    (ImageToRotationImageArrayUtil__clinit)
    return (ImageToRotationImageArrayUtil__sget_instance)
# jsig ImageToRotationImageArrayUtil__init_0 i64 -> i64
fn ImageToRotationImageArrayUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToRotationImageArrayUtil__initFields this)
    return 0:i64
# jsig ImageToRotationImageArrayUtil__new_0 -> i64
fn ImageToRotationImageArrayUtil__new_0 ()
    returning i64
    (ImageToRotationImageArrayUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageToRotationImageArrayUtil) (deref jsize_ImageToRotationImageArrayUtil))
    (ImageToRotationImageArrayUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToRotationImageArrayUtil__m_generate_3__pOII__xImage_int_int i64 i64 i64 i64 -> i64
fn ImageToRotationImageArrayUtil__m_generate_3__pOII__xImage_int_int (this p_image p_angleIncrement p_totalAngle)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_totalAngle = (jI p_totalAngle)
    local l_image : i64 = p_image
    local l_angleIncrement : i64 = p_angleIncrement
    local l_totalAngle : i64 = p_totalAngle
    local l_imageRotationUtil : i64 = (ImageRotationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalFrames : i64 = (jidiv (deref l_totalAngle) (deref l_angleIncrement))
    local l_imageArray : i64 = (jr_newArray (deref l_totalFrames))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_imageArray) 0:i64 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N70842 : bool = true
    loop ()
        if (not (deref jfirst_N70842))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70842 = false
        if (not (jt (jb ((deref l_index) < (deref l_totalFrames)))))
            break;
        (jr_aset (deref l_imageArray) (deref l_index) (jm_createRotatedImage_2__hOI__xImage_int (deref l_imageRotationUtil) (deref l_image) (ji ((deref l_index) * (deref l_angleIncrement)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageArray)


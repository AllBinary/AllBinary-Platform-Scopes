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
# jpackage org.allbinary.image
# jclass IndexedAnimationToImageArrayUtil extends Object
global IndexedAnimationToImageArrayUtil__sinit = 0:i64
# jsig IndexedAnimationToImageArrayUtil__clinit -> i64
fn IndexedAnimationToImageArrayUtil__clinit ()
    returning i64
    if ((deref IndexedAnimationToImageArrayUtil__sinit) != 0:i64)
        return 0:i64
    IndexedAnimationToImageArrayUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IndexedAnimationToImageArrayUtil__initFields i64 -> i64
fn IndexedAnimationToImageArrayUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimationToImageArrayUtil__init_0 i64 -> i64
fn IndexedAnimationToImageArrayUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (IndexedAnimationToImageArrayUtil__initFields this)
# jsig IndexedAnimationToImageArrayUtil__new_0 -> i64
fn IndexedAnimationToImageArrayUtil__new_0 ()
    returning i64
    (IndexedAnimationToImageArrayUtil__clinit)
    local this : i64 = (jnew (deref jcid_IndexedAnimationToImageArrayUtil) (deref jsize_IndexedAnimationToImageArrayUtil))
    (IndexedAnimationToImageArrayUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IndexedAnimationToImageArrayUtil__s_getInstance_3__pIIO i64 i64 i64 -> i64
fn IndexedAnimationToImageArrayUtil__s_getInstance_3__pIIO (p_width p_height p_sequentialAnimationInterface)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_sequentialAnimationInterface = (jI p_sequentialAnimationInterface)
    (IndexedAnimationToImageArrayUtil__clinit)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_sequentialAnimationInterface : i64 = p_sequentialAnimationInterface
    local l_size : i64 = (jm_getAnimationSize_0 (deref l_sequentialAnimationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71261 : bool = true
    loop ()
        if (not (deref jfirst_N71261))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71261 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_setFrame_1__hI (deref l_sequentialAnimationInterface) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_imageArray) (deref l_index) (jm_getInstanceWH_3__hIIO__xint_int_IndexedAnimation (AnimationFrameToImageUtil__s_getInstance_0) (deref l_width) (deref l_height) (deref l_sequentialAnimationInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageArray)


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
# jpackage org.allbinary.animation.image
# jclass ImageArraySingletonAnimationInterfaceFactory extends SingletonAnimationInterfaceFactory
global ImageArraySingletonAnimationInterfaceFactory__sinit = 0:i64
# jsig ImageArraySingletonAnimationInterfaceFactory__clinit -> i64
fn ImageArraySingletonAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref ImageArraySingletonAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    ImageArraySingletonAnimationInterfaceFactory__sinit = 1:i64
    (SingletonAnimationInterfaceFactory__clinit)
    return 0:i64
# jsig ImageArraySingletonAnimationInterfaceFactory__initFields i64 -> i64
fn ImageArraySingletonAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArraySingletonAnimationInterfaceFactory__init_1 i64 i64 -> i64
fn ImageArraySingletonAnimationInterfaceFactory__init_1 (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (SingletonAnimationInterfaceFactory__init_1 this (ImageArrayAnimation__new_2 (deref l_imageArray) (AnimationBehavior__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArraySingletonAnimationInterfaceFactory__initFields this)
    return 0:i64
# jsig ImageArraySingletonAnimationInterfaceFactory__new_1 i64 -> i64
fn ImageArraySingletonAnimationInterfaceFactory__new_1 (p_imageArray)
    returning i64
    let p_imageArray = (jI p_imageArray)
    (ImageArraySingletonAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageArraySingletonAnimationInterfaceFactory) (deref jsize_ImageArraySingletonAnimationInterfaceFactory))
    (ImageArraySingletonAnimationInterfaceFactory__init_1 (deref this) p_imageArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


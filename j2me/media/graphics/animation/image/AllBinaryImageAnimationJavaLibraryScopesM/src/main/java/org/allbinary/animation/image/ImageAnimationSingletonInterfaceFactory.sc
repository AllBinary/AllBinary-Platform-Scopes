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
# jclass ImageAnimationSingletonInterfaceFactory extends SingletonAnimationInterfaceFactory
global ImageAnimationSingletonInterfaceFactory__sinit = 0:i64
# jsig ImageAnimationSingletonInterfaceFactory__clinit -> i64
fn ImageAnimationSingletonInterfaceFactory__clinit ()
    returning i64
    if ((deref ImageAnimationSingletonInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    ImageAnimationSingletonInterfaceFactory__sinit = 1:i64
    (SingletonAnimationInterfaceFactory__clinit)
    return 0:i64
# jsig ImageAnimationSingletonInterfaceFactory__initFields i64 -> i64
fn ImageAnimationSingletonInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnimationSingletonInterfaceFactory__init_3 i64 i64 i64 i64 -> i64
fn ImageAnimationSingletonInterfaceFactory__init_3 (this p_animationInterface p_width p_height)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_animationInterface : i64 = p_animationInterface
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (SingletonAnimationInterfaceFactory__init_1 this (ImageAnimation__new_2 (jm_getInstanceWH_3__hIIO__xint_int_Animation (AnimationFrameToImageUtil__s_getInstance_0) (deref l_width) (deref l_height) (deref l_animationInterface)) (AnimationBehavior__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnimationSingletonInterfaceFactory__initFields this)
    return 0:i64
# jsig ImageAnimationSingletonInterfaceFactory__new_3 i64 i64 i64 -> i64
fn ImageAnimationSingletonInterfaceFactory__new_3 (p_animationInterface p_width p_height)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (ImageAnimationSingletonInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnimationSingletonInterfaceFactory) (deref jsize_ImageAnimationSingletonInterfaceFactory))
    (ImageAnimationSingletonInterfaceFactory__init_3 (deref this) p_animationInterface p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


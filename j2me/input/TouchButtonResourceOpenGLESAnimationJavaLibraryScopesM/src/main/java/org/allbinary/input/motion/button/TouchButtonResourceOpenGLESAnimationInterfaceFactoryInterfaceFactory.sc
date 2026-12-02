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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory extends TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory
global TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit = 0:i64
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__clinit -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    return 0:i64
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__init_0 i64 -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 this (jr_str "OpenGL TouchButton Animations"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__initFields this)
    return 0:i64
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__new_0 -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__new_0 ()
    returning i64
    (TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory) (deref jsize_TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory))
    (TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI i64 i64 -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__hUI this (OpenGLImageCacheFactory__s_getInstance_0) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 i64 -> i64
fn TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isDefault_1__hU (Features__s_getInstance_0) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        return 1:i64
    else
        return 0:i64


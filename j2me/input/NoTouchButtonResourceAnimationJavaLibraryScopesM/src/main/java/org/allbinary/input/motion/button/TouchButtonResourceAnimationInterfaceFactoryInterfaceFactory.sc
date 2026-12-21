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
# jclass TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory extends BaseResourceAnimationInterfaceFactoryInterfaceFactory
global TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0 ()
    returning i64
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    return (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 (jr_str "TouchButton Animations"))
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4 this (deref l_name) (jm_createHashtable_0 (StdUtil__s_getInstance_0)) (jm_createHashtable_0 (StdUtil__s_getInstance_0)) (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields this)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory) (deref jsize_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory))
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (jm_initImageCache_2__hUI this (ImageCacheFactory__s_getInstance_0) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int i64 i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int (this p_imageCache p_level)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_level = (jI p_level)
    local l_imageCache : i64 = p_imageCache
    local l_level : i64 = p_level
    if (jt (jm_isInitialized_0 this))
        return 0:i64
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__hI this (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_TOUCH (deref l_resourceLoadingLevelFactory))))))
        return 1:i64
    else
        return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__hI this (deref l_level))
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isDefault_1__hU (Features__s_getInstance_0) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))))
        return 1:i64
    else
        return 0:i64


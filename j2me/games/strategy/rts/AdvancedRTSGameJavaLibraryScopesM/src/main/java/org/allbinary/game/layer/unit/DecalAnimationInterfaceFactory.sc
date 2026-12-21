#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.unit
# jclass DecalAnimationInterfaceFactory extends Object
global DecalAnimationInterfaceFactory__sinit = 0:i64
global DecalAnimationInterfaceFactory__sv_instance = 0:i64
# jsig DecalAnimationInterfaceFactory__sget_instance -> i64
fn DecalAnimationInterfaceFactory__sget_instance ()
    returning i64
    (DecalAnimationInterfaceFactory__clinit)
    return (deref DecalAnimationInterfaceFactory__sv_instance)
# jsig DecalAnimationInterfaceFactory__sset_instance i64 -> i64
fn DecalAnimationInterfaceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DecalAnimationInterfaceFactory__clinit)
    DecalAnimationInterfaceFactory__sv_instance = v
    return v
# jsig DecalAnimationInterfaceFactory__clinit -> i64
fn DecalAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref DecalAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    DecalAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    DecalAnimationInterfaceFactory__sv_instance = (DecalAnimationInterfaceFactory__new_0)
    return 0:i64
# jsig DecalAnimationInterfaceFactory__initFields i64 -> i64
fn DecalAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DecalAnimationInterfaceFactory__init_0 i64 -> i64
fn DecalAnimationInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DecalAnimationInterfaceFactory__initFields this)
# jsig DecalAnimationInterfaceFactory__new_0 -> i64
fn DecalAnimationInterfaceFactory__new_0 ()
    returning i64
    (DecalAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_DecalAnimationInterfaceFactory) (deref jsize_DecalAnimationInterfaceFactory))
    (DecalAnimationInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DecalAnimationInterfaceFactory__s_getInstance_0 -> i64
fn DecalAnimationInterfaceFactory__s_getInstance_0 ()
    returning i64
    (DecalAnimationInterfaceFactory__clinit)
    return (DecalAnimationInterfaceFactory__sget_instance)
# jsig DecalAnimationInterfaceFactory__m_getAnimationFactory_2__pOO__xBasicGameResources_BasicColor i64 i64 i64 -> i64
fn DecalAnimationInterfaceFactory__m_getAnimationFactory_2__pOO__xBasicGameResources_BasicColor (this p_basicGameResources p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicGameResources = (jI p_basicGameResources)
    let p_basicColor = (jI p_basicColor)
    local l_basicGameResources : i64 = p_basicGameResources
    local l_basicColor : i64 = p_basicColor
    local l_animationInterfaceFactoryInterface : i64 = 0:i64
    if (jt (jb ((deref l_basicColor) == (jgetf_RED (BasicColorFactory__s_getInstance_0)))))
        l_animationInterfaceFactoryInterface = (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (deref l_basicGameResources)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_animationInterfaceFactoryInterface = (NullRotationAnimationFactory__s_getFactoryInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_animationInterfaceFactoryInterface)


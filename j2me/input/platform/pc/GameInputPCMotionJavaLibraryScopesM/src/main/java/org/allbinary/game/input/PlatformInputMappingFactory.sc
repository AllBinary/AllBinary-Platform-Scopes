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
# jpackage org.allbinary.game.input
# jclass PlatformInputMappingFactory extends Object
# jfield PlatformInputMappingFactory logUtil inputToGameKeyMapping
global PlatformInputMappingFactory__sinit = 0:i64
global PlatformInputMappingFactory__sv_instance = 0:i64
# jsig PlatformInputMappingFactory__sget_instance -> i64
fn PlatformInputMappingFactory__sget_instance ()
    returning i64
    (PlatformInputMappingFactory__clinit)
    return (deref PlatformInputMappingFactory__sv_instance)
# jsig PlatformInputMappingFactory__sset_instance i64 -> i64
fn PlatformInputMappingFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlatformInputMappingFactory__clinit)
    PlatformInputMappingFactory__sv_instance = v
    return v
# jsig PlatformInputMappingFactory__clinit -> i64
fn PlatformInputMappingFactory__clinit ()
    returning i64
    if ((deref PlatformInputMappingFactory__sinit) != 0:i64)
        return 0:i64
    PlatformInputMappingFactory__sinit = 1:i64
    (Object__clinit)
    PlatformInputMappingFactory__sv_instance = (PlatformInputMappingFactory__new_0)
    return 0:i64
# jsig PlatformInputMappingFactory__initFields i64 -> i64
fn PlatformInputMappingFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PlatformInputMappingFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlatformInputMappingFactory__uset_inputToGameKeyMapping this (PersistentInputMapping__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlatformInputMappingFactory__init_0 i64 -> i64
fn PlatformInputMappingFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformInputMappingFactory__initFields this)
# jsig PlatformInputMappingFactory__new_0 -> i64
fn PlatformInputMappingFactory__new_0 ()
    returning i64
    (PlatformInputMappingFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlatformInputMappingFactory) (deref jsize_PlatformInputMappingFactory))
    (PlatformInputMappingFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformInputMappingFactory__s_getInstance_0 -> i64
fn PlatformInputMappingFactory__s_getInstance_0 ()
    returning i64
    (PlatformInputMappingFactory__clinit)
    return (PlatformInputMappingFactory__sget_instance)
# jsig PlatformInputMappingFactory__m_getPersistentInputMappingInstance_0 i64 -> i64
fn PlatformInputMappingFactory__m_getPersistentInputMappingInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((PlatformInputMappingFactory__uget_inputToGameKeyMapping this) == (PersistentInputMapping__s_getNullInstance_0))))
            (PlatformInputMappingFactory__uset_inputToGameKeyMapping this (MotionLaptopGameInputMapping__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (PlatformInputMappingFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformInputMappingFactory__uget_inputToGameKeyMapping this)


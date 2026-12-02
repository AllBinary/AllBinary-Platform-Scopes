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
# jclass PlatformFormInputMappingFactory extends Object
# jfield PlatformFormInputMappingFactory logUtil inputToGameKeyMapping
global PlatformFormInputMappingFactory__sinit = 0:i64
global PlatformFormInputMappingFactory__sv_instance = 0:i64
# jsig PlatformFormInputMappingFactory__sget_instance -> i64
fn PlatformFormInputMappingFactory__sget_instance ()
    returning i64
    (PlatformFormInputMappingFactory__clinit)
    return (deref PlatformFormInputMappingFactory__sv_instance)
# jsig PlatformFormInputMappingFactory__sset_instance i64 -> i64
fn PlatformFormInputMappingFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlatformFormInputMappingFactory__clinit)
    PlatformFormInputMappingFactory__sv_instance = v
    return v
# jsig PlatformFormInputMappingFactory__clinit -> i64
fn PlatformFormInputMappingFactory__clinit ()
    returning i64
    if ((deref PlatformFormInputMappingFactory__sinit) != 0:i64)
        return 0:i64
    PlatformFormInputMappingFactory__sinit = 1:i64
    (Object__clinit)
    PlatformFormInputMappingFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig PlatformFormInputMappingFactory__initFields i64 -> i64
fn PlatformFormInputMappingFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PlatformFormInputMappingFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlatformFormInputMappingFactory__uset_inputToGameKeyMapping this (InputToGameKeyMapping__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlatformFormInputMappingFactory__init_0 i64 -> i64
fn PlatformFormInputMappingFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformFormInputMappingFactory__initFields this)
# jsig PlatformFormInputMappingFactory__new_0 -> i64
fn PlatformFormInputMappingFactory__new_0 ()
    returning i64
    (PlatformFormInputMappingFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlatformFormInputMappingFactory) (deref jsize_PlatformFormInputMappingFactory))
    (PlatformFormInputMappingFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformFormInputMappingFactory__s_getInstance_0 -> i64
fn PlatformFormInputMappingFactory__s_getInstance_0 ()
    returning i64
    (PlatformFormInputMappingFactory__clinit)
    if (jt (jb ((PlatformFormInputMappingFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (PlatformFormInputMappingFactory__sset_instance (PlatformFormInputMappingFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PlatformFormInputMappingFactory__sget_instance)
# jsig PlatformFormInputMappingFactory__m_getOrCreate_0 i64 -> i64
fn PlatformFormInputMappingFactory__m_getOrCreate_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((PlatformFormInputMappingFactory__uget_inputToGameKeyMapping this) == (InputToGameKeyMapping__s_getNullInstance_0))))
            local l_pcKeyFactory : i64 = (PCKeyFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_inputToGameKeyMapping : i64 = (InputToGameKeyMapping__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_gameKeyFactory : i64 = (GameKeyFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_basicTouchInputFactory : i64 = (BasicTouchInputFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_DPAD_UP (deref l_pcKeyFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DPAD_DOWN (deref l_pcKeyFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_DPAD_LEFT (deref l_pcKeyFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_DPAD_RIGHT (deref l_pcKeyFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_ENTER (deref l_pcKeyFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_UP (deref l_basicTouchInputFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_LEFT (deref l_basicTouchInputFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_RIGHT (deref l_basicTouchInputFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DOWN (deref l_basicTouchInputFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (PlatformFormInputMappingFactory__uset_inputToGameKeyMapping this (deref l_inputToGameKeyMapping))
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (PlatformFormInputMappingFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformFormInputMappingFactory__uget_inputToGameKeyMapping this)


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
# jpackage org.allbinary.media.audio
# jclass BaseSoundsFactory extends Object implements SoundsFactoryInterface
# jfield BaseSoundsFactory initialized
global BaseSoundsFactory__sinit = 0:i64
# jsig BaseSoundsFactory__clinit -> i64
fn BaseSoundsFactory__clinit ()
    returning i64
    if ((deref BaseSoundsFactory__sinit) != 0:i64)
        return 0:i64
    BaseSoundsFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseSoundsFactory__initFields i64 -> i64
fn BaseSoundsFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseSoundsFactory__init_0 i64 -> i64
fn BaseSoundsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseSoundsFactory__initFields this)
# jsig BaseSoundsFactory__new_0 -> i64
fn BaseSoundsFactory__new_0 ()
    returning i64
    (BaseSoundsFactory__clinit)
    local this : i64 = (jnew (deref jcid_BaseSoundsFactory) (deref jsize_BaseSoundsFactory))
    (BaseSoundsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseSoundsFactory__m_init_0 i64 -> i64
fn BaseSoundsFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseSoundsFactory__m_getSoundInterfaceArray_0 i64 -> i64
fn BaseSoundsFactory__m_getSoundInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig BaseSoundsFactory__m_setInitialized_1__pZ i64 i64 -> i64
fn BaseSoundsFactory__m_setInitialized_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (BaseSoundsFactory__uset_initialized this (deref l_initialized))
    return 0:i64
# jsig BaseSoundsFactory__m_isInitialized_0 i64 -> i64
fn BaseSoundsFactory__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (BaseSoundsFactory__uget_initialized this)


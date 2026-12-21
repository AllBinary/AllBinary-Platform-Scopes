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
# jpackage org.allbinary.logic.system.hardware.components.linux
# jclass Unknown extends Object implements HardwareComponentInterface
# jfield Unknown data
global Unknown__sinit = 0:i64
# jsig Unknown__clinit -> i64
fn Unknown__clinit ()
    returning i64
    if ((deref Unknown__sinit) != 0:i64)
        return 0:i64
    Unknown__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Unknown__initFields i64 -> i64
fn Unknown__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Unknown__init_1 i64 i64 -> i64
fn Unknown__init_1 (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Unknown__initFields this)
    (Unknown__uset_data this (deref l_data))
    return 0:i64
# jsig Unknown__new_1 i64 -> i64
fn Unknown__new_1 (p_data)
    returning i64
    let p_data = (jI p_data)
    (Unknown__clinit)
    local this : i64 = (jnew (deref jcid_Unknown) (deref jsize_Unknown))
    (Unknown__init_1 (deref this) p_data)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Unknown__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn Unknown__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    return 1:i64
# jsig Unknown__m_toString_0 i64 -> i64
fn Unknown__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Unknown__uget_data this)


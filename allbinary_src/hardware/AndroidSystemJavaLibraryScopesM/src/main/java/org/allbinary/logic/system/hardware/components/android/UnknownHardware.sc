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
# jpackage org.allbinary.logic.system.hardware.components.android
# jclass UnknownHardware extends Object implements HardwareComponentInterface
# jfield UnknownHardware data
global UnknownHardware__sinit = 0:i64
# jsig UnknownHardware__clinit -> i64
fn UnknownHardware__clinit ()
    returning i64
    if ((deref UnknownHardware__sinit) != 0:i64)
        return 0:i64
    UnknownHardware__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UnknownHardware__initFields i64 -> i64
fn UnknownHardware__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnknownHardware__init_1 i64 i64 -> i64
fn UnknownHardware__init_1 (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnknownHardware__initFields this)
    (UnknownHardware__uset_data this (deref l_data))
    return 0:i64
# jsig UnknownHardware__new_1 i64 -> i64
fn UnknownHardware__new_1 (p_data)
    returning i64
    let p_data = (jI p_data)
    (UnknownHardware__clinit)
    local this : i64 = (jnew (deref jcid_UnknownHardware) (deref jsize_UnknownHardware))
    (UnknownHardware__init_1 (deref this) p_data)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnknownHardware__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn UnknownHardware__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    return 1:i64
# jsig UnknownHardware__m_toString_0 i64 -> i64
fn UnknownHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (UnknownHardware__uget_data this)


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
# jclass MachineAccessControlAddress extends Object implements HardwareComponentInterface MachineAccessControlAddressInterface
global MachineAccessControlAddress__sinit = 0:i64
# jsig MachineAccessControlAddress__clinit -> i64
fn MachineAccessControlAddress__clinit ()
    returning i64
    if ((deref MachineAccessControlAddress__sinit) != 0:i64)
        return 0:i64
    MachineAccessControlAddress__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MachineAccessControlAddress__initFields i64 -> i64
fn MachineAccessControlAddress__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MachineAccessControlAddress__init_0 i64 -> i64
fn MachineAccessControlAddress__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MachineAccessControlAddress__initFields this)
    return 0:i64
# jsig MachineAccessControlAddress__new_0 -> i64
fn MachineAccessControlAddress__new_0 ()
    returning i64
    (MachineAccessControlAddress__clinit)
    local this : i64 = (jnew (deref jcid_MachineAccessControlAddress) (deref jsize_MachineAccessControlAddress))
    (MachineAccessControlAddress__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MachineAccessControlAddress__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn MachineAccessControlAddress__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    return 1:i64
# jsig MachineAccessControlAddress__m_toString_0 i64 -> i64
fn MachineAccessControlAddress__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))


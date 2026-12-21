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
# jpackage org.allbinary.logic.system.hardware.linux
# jclass LinuxHardware extends Object implements HardwareInterface
global LinuxHardware__sinit = 0:i64
# jsig LinuxHardware__clinit -> i64
fn LinuxHardware__clinit ()
    returning i64
    if ((deref LinuxHardware__sinit) != 0:i64)
        return 0:i64
    LinuxHardware__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LinuxHardware__initFields i64 -> i64
fn LinuxHardware__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LinuxHardware__init_0 i64 -> i64
fn LinuxHardware__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__initFields this)
    return 0:i64
# jsig LinuxHardware__new_0 -> i64
fn LinuxHardware__new_0 ()
    returning i64
    (LinuxHardware__clinit)
    local this : i64 = (jnew (deref jcid_LinuxHardware) (deref jsize_LinuxHardware))
    (LinuxHardware__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinuxHardware__m_getMultimedia_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMultimedia_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getBridge_1__pI i64 i64 -> i64
fn LinuxHardware__m_getBridge_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getCpu_1__pI i64 i64 -> i64
fn LinuxHardware__m_getCpu_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getEthernet_1__pI i64 i64 -> i64
fn LinuxHardware__m_getEthernet_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getFireWire_1__pI i64 i64 -> i64
fn LinuxHardware__m_getFireWire_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getHardDriveController_1__pI i64 i64 -> i64
fn LinuxHardware__m_getHardDriveController_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getHardDrive_1__pI i64 i64 -> i64
fn LinuxHardware__m_getHardDrive_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getMachineAccessControlAddress_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMachineAccessControlAddress_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getMonitor_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMonitor_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getUsb_1__pI i64 i64 -> i64
fn LinuxHardware__m_getUsb_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getVideo_1__pI i64 i64 -> i64
fn LinuxHardware__m_getVideo_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getComponent_1__pI i64 i64 -> i64
fn LinuxHardware__m_getComponent_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_toString_0 i64 -> i64
fn LinuxHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig LinuxHardware__m_compareTo_1__pO__xHardwareInterface i64 i64 -> i64
fn LinuxHardware__m_compareTo_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return 1:i64
# jsig LinuxHardware__m_difference_1__pO__xHardwareInterface i64 i64 -> i64
fn LinuxHardware__m_difference_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig LinuxHardware__m_isNextHardware_1__pS i64 i64 -> i64
fn LinuxHardware__m_isNextHardware_1__pS (this p_nextLine)
    returning i64
    let this = (jI this)
    let p_nextLine = (jI p_nextLine)
    local l_nextLine : i64 = p_nextLine
    return 0:i64


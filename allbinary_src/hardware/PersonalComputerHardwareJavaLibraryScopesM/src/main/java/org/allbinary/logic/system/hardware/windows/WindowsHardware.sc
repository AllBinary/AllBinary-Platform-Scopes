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
# jpackage org.allbinary.logic.system.hardware.windows
# jclass WindowsHardware extends Object implements HardwareInterface
# jfield WindowsHardware componentInterfaceVector videoInterfaceVector hardDriveControllerInterfaceVector cpuInterfaceVector usbInterfaceVector ethernetInterfaceVector multimediaInterfaceVector fireWireInterfaceVector bridgeInterfaceVector hardDriveInterfaceVector macInterfaceVector monitorInterfaceVector NAME MINHARDWARE componentFactory
global WindowsHardware__sinit = 0:i64
# jsig WindowsHardware__clinit -> i64
fn WindowsHardware__clinit ()
    returning i64
    if ((deref WindowsHardware__sinit) != 0:i64)
        return 0:i64
    WindowsHardware__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WindowsHardware__initFields i64 -> i64
fn WindowsHardware__initFields (this)
    returning i64
    let this = (jI this)
    (WindowsHardware__uset_NAME this (jr_str "Windows Hardware Profile"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WindowsHardware__uset_MINHARDWARE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WindowsHardware__uset_componentFactory this (ComponentFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WindowsHardware__init_0 i64 -> i64
fn WindowsHardware__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WindowsHardware__initFields this)
    loop ()
        (WindowsHardware__uset_componentInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_videoInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_hardDriveControllerInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_cpuInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_usbInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_ethernetInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_multimediaInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_fireWireInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_bridgeInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_hardDriveInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_macInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (WindowsHardware__uset_monitorInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (WindowsHardware__uget_componentInterfaceVector this)) < (WindowsHardware__uget_MINHARDWARE this))))
            (jthrow (Exception__new_1 (jr_str "Not Enough Data For A Valid License On Windows")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WindowsHardware__new_0 -> i64
fn WindowsHardware__new_0 ()
    returning i64
    (WindowsHardware__clinit)
    local this : i64 = (jnew (deref jcid_WindowsHardware) (deref jsize_WindowsHardware))
    (WindowsHardware__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WindowsHardware__m_getComponentType_1__pS i64 i64 -> i64
fn WindowsHardware__m_getComponentType_1__pS (this p_component)
    returning i64
    let this = (jI this)
    let p_component = (jI p_component)
    local l_component : i64 = p_component
    if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_ETHERNET (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
        return (jm_toString_0 (jgetf_ETHERNET (WindowsHardware__uget_componentFactory this)))
    else
        if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_BRIDGE (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
            return (jm_toString_0 (jgetf_BRIDGE (WindowsHardware__uget_componentFactory this)))
        else
            if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_IDE (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
                return (jm_toString_0 (jgetf_IDE (WindowsHardware__uget_componentFactory this)))
            else
                if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_MULTIMEDIA (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
                    return (jm_toString_0 (jgetf_MULTIMEDIA (WindowsHardware__uget_componentFactory this)))
                else
                    if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_SCSI (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
                        return (jm_toString_0 (jgetf_SCSI (WindowsHardware__uget_componentFactory this)))
                    else
                        if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_USB (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
                            return (jm_toString_0 (jgetf_USB (WindowsHardware__uget_componentFactory this)))
                        else
                            if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_VGA (WindowsHardware__uget_componentFactory this)))) >= 0:i64)))
                                return (jm_toString_0 (jgetf_VGA (WindowsHardware__uget_componentFactory this)))
                            else
                                return 0:i64
# jsig WindowsHardware__m_getMultimedia_1__pI i64 i64 -> i64
fn WindowsHardware__m_getMultimedia_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_multimediaInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getBridge_1__pI i64 i64 -> i64
fn WindowsHardware__m_getBridge_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_bridgeInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getCpu_1__pI i64 i64 -> i64
fn WindowsHardware__m_getCpu_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_cpuInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getEthernet_1__pI i64 i64 -> i64
fn WindowsHardware__m_getEthernet_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_ethernetInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getFireWire_1__pI i64 i64 -> i64
fn WindowsHardware__m_getFireWire_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_fireWireInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getHardDriveController_1__pI i64 i64 -> i64
fn WindowsHardware__m_getHardDriveController_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_hardDriveControllerInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getHardDrive_1__pI i64 i64 -> i64
fn WindowsHardware__m_getHardDrive_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_hardDriveInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getMachineAccessControlAddress_1__pI i64 i64 -> i64
fn WindowsHardware__m_getMachineAccessControlAddress_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_macInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getMonitor_1__pI i64 i64 -> i64
fn WindowsHardware__m_getMonitor_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_monitorInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getUsb_1__pI i64 i64 -> i64
fn WindowsHardware__m_getUsb_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_usbInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getVideo_1__pI i64 i64 -> i64
fn WindowsHardware__m_getVideo_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_videoInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_getComponent_1__pI i64 i64 -> i64
fn WindowsHardware__m_getComponent_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (WindowsHardware__uget_componentInterfaceVector this) (deref l_index))
# jsig WindowsHardware__m_toString_0 i64 -> i64
fn WindowsHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_hardwareBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (WindowsHardware__uget_componentInterfaceVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72104 : bool = true
    loop ()
        if (not (deref jfirst_N72104))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72104 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_componentInterface : i64 = (jm_get_1__hI (WindowsHardware__uget_componentInterfaceVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jm_toString_0 (deref l_componentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_hardwareBuffer))
# jsig WindowsHardware__m_compareTo_1__pO__xHardwareInterface i64 i64 -> i64
fn WindowsHardware__m_compareTo_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return 1:i64
# jsig WindowsHardware__m_difference_1__pO__xHardwareInterface i64 i64 -> i64
fn WindowsHardware__m_difference_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))


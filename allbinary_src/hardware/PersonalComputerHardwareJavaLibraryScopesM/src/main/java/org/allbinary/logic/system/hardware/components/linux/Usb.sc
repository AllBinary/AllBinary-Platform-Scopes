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
# jclass Usb extends Object implements HardwareComponentInterface UsbInterface
# jfield Usb data
global Usb__sinit = 0:i64
# jsig Usb__clinit -> i64
fn Usb__clinit ()
    returning i64
    if ((deref Usb__sinit) != 0:i64)
        return 0:i64
    Usb__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Usb__initFields i64 -> i64
fn Usb__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Usb__init_1 i64 i64 -> i64
fn Usb__init_1 (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Usb__initFields this)
    (Usb__uset_data this (deref l_data))
    return 0:i64
# jsig Usb__new_1 i64 -> i64
fn Usb__new_1 (p_data)
    returning i64
    let p_data = (jI p_data)
    (Usb__clinit)
    local this : i64 = (jnew (deref jcid_Usb) (deref jsize_Usb))
    (Usb__init_1 (deref this) p_data)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Usb__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn Usb__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    return 1:i64
# jsig Usb__m_toString_0 i64 -> i64
fn Usb__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Usb__uget_data this)


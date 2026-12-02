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
# jpackage org.allbinary.logic.system.hardware.components
# jclass ComponentFactory extends Object
# jfield ComponentFactory VGA IDE SCSI BRIDGE ETHERNET USB MULTIMEDIA PCI RAID SMBUS PIC Class UNKNOWN
global ComponentFactory__sinit = 0:i64
global ComponentFactory__sv_instance = 0:i64
# jsig ComponentFactory__sget_instance -> i64
fn ComponentFactory__sget_instance ()
    returning i64
    (ComponentFactory__clinit)
    return (deref ComponentFactory__sv_instance)
# jsig ComponentFactory__sset_instance i64 -> i64
fn ComponentFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ComponentFactory__clinit)
    ComponentFactory__sv_instance = v
    return v
# jsig ComponentFactory__clinit -> i64
fn ComponentFactory__clinit ()
    returning i64
    if ((deref ComponentFactory__sinit) != 0:i64)
        return 0:i64
    ComponentFactory__sinit = 1:i64
    (Object__clinit)
    ComponentFactory__sv_instance = (ComponentFactory__new_0)
    return 0:i64
# jsig ComponentFactory__initFields i64 -> i64
fn ComponentFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ComponentFactory__uset_VGA this (Component__new_1 (jr_str "VGA")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_IDE this (Component__new_1 (jr_str "IDE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_SCSI this (Component__new_1 (jr_str "SCSI")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_BRIDGE this (Component__new_1 (jr_str "bridge")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_ETHERNET this (Component__new_1 (jr_str "Ethernet")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_USB this (Component__new_1 (jr_str "USB")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_MULTIMEDIA this (Component__new_1 (jr_str "Multimedia")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_PCI this (Component__new_1 (jr_str "PCI")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_RAID this (Component__new_1 (jr_str "RAID")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_SMBUS this (Component__new_1 (jr_str "SMBus")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_PIC this (Component__new_1 (jr_str "PIC")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_Class this (Component__new_1 (jr_str "Class")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComponentFactory__uset_UNKNOWN this (Component__new_1 (jgetf_UNKNOWN (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ComponentFactory__init_0 i64 -> i64
fn ComponentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ComponentFactory__initFields this)
# jsig ComponentFactory__new_0 -> i64
fn ComponentFactory__new_0 ()
    returning i64
    (ComponentFactory__clinit)
    local this : i64 = (jnew (deref jcid_ComponentFactory) (deref jsize_ComponentFactory))
    (ComponentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ComponentFactory__s_getInstance_0 -> i64
fn ComponentFactory__s_getInstance_0 ()
    returning i64
    (ComponentFactory__clinit)
    return (ComponentFactory__sget_instance)


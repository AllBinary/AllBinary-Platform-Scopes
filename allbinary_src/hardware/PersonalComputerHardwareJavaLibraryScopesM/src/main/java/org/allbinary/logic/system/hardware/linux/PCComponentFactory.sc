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
# jclass PCComponentFactory extends Object
# jfield PCComponentFactory logUtil componentFactory
global PCComponentFactory__sinit = 0:i64
global PCComponentFactory__sv_instance = 0:i64
# jsig PCComponentFactory__sget_instance -> i64
fn PCComponentFactory__sget_instance ()
    returning i64
    (PCComponentFactory__clinit)
    return (deref PCComponentFactory__sv_instance)
# jsig PCComponentFactory__sset_instance i64 -> i64
fn PCComponentFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PCComponentFactory__clinit)
    PCComponentFactory__sv_instance = v
    return v
# jsig PCComponentFactory__clinit -> i64
fn PCComponentFactory__clinit ()
    returning i64
    if ((deref PCComponentFactory__sinit) != 0:i64)
        return 0:i64
    PCComponentFactory__sinit = 1:i64
    (Object__clinit)
    PCComponentFactory__sv_instance = (PCComponentFactory__new_0)
    return 0:i64
# jsig PCComponentFactory__initFields i64 -> i64
fn PCComponentFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PCComponentFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCComponentFactory__uset_componentFactory this (ComponentFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCComponentFactory__s_getInstance_0 -> i64
fn PCComponentFactory__s_getInstance_0 ()
    returning i64
    (PCComponentFactory__clinit)
    return (PCComponentFactory__sget_instance)
# jsig PCComponentFactory__init_0 i64 -> i64
fn PCComponentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCComponentFactory__initFields this)
    return 0:i64
# jsig PCComponentFactory__new_0 -> i64
fn PCComponentFactory__new_0 ()
    returning i64
    (PCComponentFactory__clinit)
    local this : i64 = (jnew (deref jcid_PCComponentFactory) (deref jsize_PCComponentFactory))
    (PCComponentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCComponentFactory__m_getInstance_2__pSS i64 i64 i64 -> i64
fn PCComponentFactory__m_getInstance_2__pSS (this p_component p_componentData)
    returning i64
    let this = (jI this)
    let p_component = (jI p_component)
    let p_componentData = (jI p_componentData)
    local l_component : i64 = p_component
    local l_componentData : i64 = p_componentData
    loop ()
        if (jt (jb ((deref l_component) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_ETHERNET (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                return (Ethernet__new_1 (deref l_componentData))
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_BRIDGE (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                    return (Bridge__new_1 (deref l_componentData))
                else
                    if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_IDE (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                        return (HardDriveController__new_1 (deref l_componentData))
                    else
                        if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_MULTIMEDIA (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                            return (Media__new_1 (deref l_componentData))
                        else
                            if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_SCSI (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                                return (HardDriveController__new_1 (deref l_componentData))
                            else
                                if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_USB (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                                    return (Usb__new_1 (deref l_componentData))
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_VGA (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                                        return (Video__new_1 (deref l_componentData))
                                    else
                                        if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_PCI (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                                            return (PCI__new_1 (deref l_componentData))
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        return (Unknown__new_1 (deref l_componentData))
# jsig PCComponentFactory__m_getComponentType_1__pS i64 i64 -> i64
fn PCComponentFactory__m_getComponentType_1__pS (this p_component)
    returning i64
    let this = (jI this)
    let p_component = (jI p_component)
    local l_component : i64 = p_component
    if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_ETHERNET (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
        return (jm_toString_0 (jgetf_ETHERNET (PCComponentFactory__uget_componentFactory this)))
    else
        if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_BRIDGE (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
            return (jm_toString_0 (jgetf_BRIDGE (PCComponentFactory__uget_componentFactory this)))
        else
            if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_IDE (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
                return (jm_toString_0 (jgetf_IDE (PCComponentFactory__uget_componentFactory this)))
            else
                if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_MULTIMEDIA (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
                    return (jm_toString_0 (jgetf_MULTIMEDIA (PCComponentFactory__uget_componentFactory this)))
                else
                    if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_SCSI (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
                        return (jm_toString_0 (jgetf_SCSI (PCComponentFactory__uget_componentFactory this)))
                    else
                        if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_USB (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
                            return (jm_toString_0 (jgetf_USB (PCComponentFactory__uget_componentFactory this)))
                        else
                            if (jt (jb ((jm_indexOf_1__hS (deref l_component) (jm_toString_0 (jgetf_VGA (PCComponentFactory__uget_componentFactory this)))) >= 0:i64)))
                                return (jm_toString_0 (jgetf_VGA (PCComponentFactory__uget_componentFactory this)))
                            else
                                if (jt (jb ((jm_compareTo_1__hS (deref l_component) (jm_toString_0 (jgetf_PCI (PCComponentFactory__uget_componentFactory this)))) == 0:i64)))
                                    return (jm_toString_0 (jgetf_PCI (PCComponentFactory__uget_componentFactory this)))
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return (jm_toString_0 (jgetf_UNKNOWN (PCComponentFactory__uget_componentFactory this)))


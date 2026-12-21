#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.logic.system.hardware.components.interfaces
# jclass NoHardwareComponent extends Object implements HardwareComponentInterface
global NoHardwareComponent__sinit = 0:i64
global NoHardwareComponent__sv_instance = 0:i64
# jsig NoHardwareComponent__sget_instance -> i64
fn NoHardwareComponent__sget_instance ()
    returning i64
    (NoHardwareComponent__clinit)
    return (deref NoHardwareComponent__sv_instance)
# jsig NoHardwareComponent__sset_instance i64 -> i64
fn NoHardwareComponent__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoHardwareComponent__clinit)
    NoHardwareComponent__sv_instance = v
    return v
# jsig NoHardwareComponent__clinit -> i64
fn NoHardwareComponent__clinit ()
    returning i64
    if ((deref NoHardwareComponent__sinit) != 0:i64)
        return 0:i64
    NoHardwareComponent__sinit = 1:i64
    (Object__clinit)
    NoHardwareComponent__sv_instance = (NoHardwareComponent__new_0)
    return 0:i64
# jsig NoHardwareComponent__initFields i64 -> i64
fn NoHardwareComponent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoHardwareComponent__init_0 i64 -> i64
fn NoHardwareComponent__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoHardwareComponent__initFields this)
# jsig NoHardwareComponent__new_0 -> i64
fn NoHardwareComponent__new_0 ()
    returning i64
    (NoHardwareComponent__clinit)
    local this : i64 = (jnew (deref jcid_NoHardwareComponent) (deref jsize_NoHardwareComponent))
    (NoHardwareComponent__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoHardwareComponent__s_getInstance_0 -> i64
fn NoHardwareComponent__s_getInstance_0 ()
    returning i64
    (NoHardwareComponent__clinit)
    return (NoHardwareComponent__sget_instance)
# jsig NoHardwareComponent__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn NoHardwareComponent__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    if (jt (jb (this == (deref l_componentInterface))))
        return 1:i64
    return 0:i64
# jsig NoHardwareComponent__m_toString_0 i64 -> i64
fn NoHardwareComponent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_STRING (StringUtil__s_getInstance_0))


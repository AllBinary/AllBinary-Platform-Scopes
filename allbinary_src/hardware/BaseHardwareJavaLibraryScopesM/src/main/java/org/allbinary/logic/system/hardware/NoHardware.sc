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
# jpackage org.allbinary.logic.system.hardware
# jclass NoHardware extends Object implements HardwareInterface
global NoHardware__sinit = 0:i64
global NoHardware__sv_instance = 0:i64
# jsig NoHardware__sget_instance -> i64
fn NoHardware__sget_instance ()
    returning i64
    (NoHardware__clinit)
    return (deref NoHardware__sv_instance)
# jsig NoHardware__sset_instance i64 -> i64
fn NoHardware__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoHardware__clinit)
    NoHardware__sv_instance = v
    return v
# jsig NoHardware__clinit -> i64
fn NoHardware__clinit ()
    returning i64
    if ((deref NoHardware__sinit) != 0:i64)
        return 0:i64
    NoHardware__sinit = 1:i64
    (Object__clinit)
    NoHardware__sv_instance = (NoHardware__new_0)
    return 0:i64
# jsig NoHardware__initFields i64 -> i64
fn NoHardware__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoHardware__init_0 i64 -> i64
fn NoHardware__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoHardware__initFields this)
# jsig NoHardware__new_0 -> i64
fn NoHardware__new_0 ()
    returning i64
    (NoHardware__clinit)
    local this : i64 = (jnew (deref jcid_NoHardware) (deref jsize_NoHardware))
    (NoHardware__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoHardware__s_getInstance_0 -> i64
fn NoHardware__s_getInstance_0 ()
    returning i64
    (NoHardware__clinit)
    return (NoHardware__sget_instance)
# jsig NoHardware__m_getComponent_1__pI i64 i64 -> i64
fn NoHardware__m_getComponent_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (NoHardwareComponent__s_getInstance_0)
# jsig NoHardware__m_toString_0 i64 -> i64
fn NoHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "No Hardware")
# jsig NoHardware__m_compareTo_1__pO__xHardwareInterface i64 i64 -> i64
fn NoHardware__m_compareTo_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return 1:i64
# jsig NoHardware__m_difference_1__pO__xHardwareInterface i64 i64 -> i64
fn NoHardware__m_difference_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))


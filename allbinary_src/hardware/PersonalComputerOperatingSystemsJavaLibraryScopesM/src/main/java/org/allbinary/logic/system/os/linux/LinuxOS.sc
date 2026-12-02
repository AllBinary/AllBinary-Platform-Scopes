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
# jpackage org.allbinary.logic.system.os.linux
# jclass LinuxOS extends GenericOperatingSystem
global LinuxOS__sinit = 0:i64
# jsig LinuxOS__clinit -> i64
fn LinuxOS__clinit ()
    returning i64
    if ((deref LinuxOS__sinit) != 0:i64)
        return 0:i64
    LinuxOS__sinit = 1:i64
    (GenericOperatingSystem__clinit)
    return 0:i64
# jsig LinuxOS__initFields i64 -> i64
fn LinuxOS__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LinuxOS__init_0 i64 -> i64
fn LinuxOS__init_0 (this)
    returning i64
    let this = (jI this)
    (GenericOperatingSystem__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxOS__initFields this)
    (LinuxOS__uset_scalable this 1:i64)
    return 0:i64
# jsig LinuxOS__new_0 -> i64
fn LinuxOS__new_0 ()
    returning i64
    (LinuxOS__clinit)
    local this : i64 = (jnew (deref jcid_LinuxOS) (deref jsize_LinuxOS))
    (LinuxOS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinuxOS__m_isAutoHide_0 i64 -> i64
fn LinuxOS__m_isAutoHide_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64


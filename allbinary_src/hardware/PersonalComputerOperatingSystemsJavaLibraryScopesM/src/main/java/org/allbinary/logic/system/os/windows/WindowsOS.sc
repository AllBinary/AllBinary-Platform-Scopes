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
# jpackage org.allbinary.logic.system.os.windows
# jclass WindowsOS extends GenericOperatingSystem
global WindowsOS__sinit = 0:i64
# jsig WindowsOS__clinit -> i64
fn WindowsOS__clinit ()
    returning i64
    if ((deref WindowsOS__sinit) != 0:i64)
        return 0:i64
    WindowsOS__sinit = 1:i64
    (GenericOperatingSystem__clinit)
    return 0:i64
# jsig WindowsOS__initFields i64 -> i64
fn WindowsOS__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WindowsOS__init_0 i64 -> i64
fn WindowsOS__init_0 (this)
    returning i64
    let this = (jI this)
    (GenericOperatingSystem__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WindowsOS__initFields this)
    (WindowsOS__uset_scalable this 1:i64)
    return 0:i64
# jsig WindowsOS__new_0 -> i64
fn WindowsOS__new_0 ()
    returning i64
    (WindowsOS__clinit)
    local this : i64 = (jnew (deref jcid_WindowsOS) (deref jsize_WindowsOS))
    (WindowsOS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WindowsOS__m_isAutoHide_0 i64 -> i64
fn WindowsOS__m_isAutoHide_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64


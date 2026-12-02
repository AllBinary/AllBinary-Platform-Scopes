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
# jpackage org.allbinary.logic.system.os
# jclass OperatingSystems extends Object
# jfield OperatingSystems LINUX WINDOWS SOLARIS WINDOWS2000 WINDOWS_NT WINDOWS_10 WINDOWS_11 WINDOWS_VISTA WINDOWS_XP ANDROID HARMONY unknownSpecificOSAllowed
global OperatingSystems__sinit = 0:i64
global OperatingSystems__sv_instance = 0:i64
# jsig OperatingSystems__sget_instance -> i64
fn OperatingSystems__sget_instance ()
    returning i64
    (OperatingSystems__clinit)
    return (deref OperatingSystems__sv_instance)
# jsig OperatingSystems__sset_instance i64 -> i64
fn OperatingSystems__sset_instance (v)
    returning i64
    let v = (jI v)
    (OperatingSystems__clinit)
    OperatingSystems__sv_instance = v
    return v
# jsig OperatingSystems__clinit -> i64
fn OperatingSystems__clinit ()
    returning i64
    if ((deref OperatingSystems__sinit) != 0:i64)
        return 0:i64
    OperatingSystems__sinit = 1:i64
    (Object__clinit)
    OperatingSystems__sv_instance = (OperatingSystems__new_0)
    return 0:i64
# jsig OperatingSystems__initFields i64 -> i64
fn OperatingSystems__initFields (this)
    returning i64
    let this = (jI this)
    (OperatingSystems__uset_LINUX this (jr_str "Linux"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS this (jr_str "Windows"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_SOLARIS this (jr_str "Solaris"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS2000 this (jr_str "Windows 2000"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS_NT this (jr_str "Windows NT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS_10 this (jr_str "Windows 10"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS_11 this (jr_str "Windows 11"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS_VISTA this (jr_str "Windows Vista"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_WINDOWS_XP this (jr_str "Windows XP"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_ANDROID this (OperatingSystems__uget_LINUX this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_HARMONY this (jr_str "HarmonyOS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__uset_unknownSpecificOSAllowed this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OperatingSystems__init_0 i64 -> i64
fn OperatingSystems__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystems__initFields this)
    return 0:i64
# jsig OperatingSystems__new_0 -> i64
fn OperatingSystems__new_0 ()
    returning i64
    (OperatingSystems__clinit)
    local this : i64 = (jnew (deref jcid_OperatingSystems) (deref jsize_OperatingSystems))
    (OperatingSystems__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OperatingSystems__m_isUnknownSpecificOSAllowed_0 i64 -> i64
fn OperatingSystems__m_isUnknownSpecificOSAllowed_0 (this)
    returning i64
    let this = (jI this)
    return (OperatingSystems__uget_unknownSpecificOSAllowed this)
# jsig OperatingSystems__m_setUnknownSpecificOSAllowed_1__pZ i64 i64 -> i64
fn OperatingSystems__m_setUnknownSpecificOSAllowed_1__pZ (this p_aUnknownSpecificOSAllowed)
    returning i64
    let this = (jI this)
    let p_aUnknownSpecificOSAllowed = (jI p_aUnknownSpecificOSAllowed)
    local l_aUnknownSpecificOSAllowed : i64 = p_aUnknownSpecificOSAllowed
    (OperatingSystems__uset_unknownSpecificOSAllowed this (deref l_aUnknownSpecificOSAllowed))
    return 0:i64
# jsig OperatingSystems__s_getInstance_0 -> i64
fn OperatingSystems__s_getInstance_0 ()
    returning i64
    (OperatingSystems__clinit)
    return (OperatingSystems__sget_instance)


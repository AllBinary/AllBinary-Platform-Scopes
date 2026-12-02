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
# jpackage org.allbinary.logic.system.security.licensing
# jclass AbeClientInformationData extends Object
# jfield AbeClientInformationData KEY NAME VERSION SPECIALNAME LICENSEID LICENSE_TYPE PREVIOUSLICENSEID OSNAME OSARCH OSVERSION OS HARDWARE LICENSESERVERS NEWLICENSE ISNEW SPECIAL
global AbeClientInformationData__sinit = 0:i64
global AbeClientInformationData__sv_instance = 0:i64
# jsig AbeClientInformationData__sget_instance -> i64
fn AbeClientInformationData__sget_instance ()
    returning i64
    (AbeClientInformationData__clinit)
    return (deref AbeClientInformationData__sv_instance)
# jsig AbeClientInformationData__sset_instance i64 -> i64
fn AbeClientInformationData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbeClientInformationData__clinit)
    AbeClientInformationData__sv_instance = v
    return v
# jsig AbeClientInformationData__clinit -> i64
fn AbeClientInformationData__clinit ()
    returning i64
    if ((deref AbeClientInformationData__sinit) != 0:i64)
        return 0:i64
    AbeClientInformationData__sinit = 1:i64
    (Object__clinit)
    AbeClientInformationData__sv_instance = (AbeClientInformationData__new_0)
    return 0:i64
# jsig AbeClientInformationData__initFields i64 -> i64
fn AbeClientInformationData__initFields (this)
    returning i64
    let this = (jI this)
    (AbeClientInformationData__uset_KEY this (jr_str "KEY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_NAME this (jr_str "NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_VERSION this (jr_str "VERSION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_SPECIALNAME this (jr_str "SPECIALNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_LICENSEID this (jr_str "LICENSEID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_LICENSE_TYPE this (jr_str "LICENSETYPE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_PREVIOUSLICENSEID this (jr_str "PREVIOUSLICENSEID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_OSNAME this (jr_str "OSNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_OSARCH this (jr_str "OSARCH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_OSVERSION this (jr_str "OSVERSION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_OS this (jr_str "OS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_HARDWARE this (jr_str "HARDWARE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_LICENSESERVERS this (jr_str "LICENSESERVERS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_NEWLICENSE this (jr_str "NEWLICENSE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_ISNEW this (jr_str "ISNEW"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__uset_SPECIAL this (jr_str "SPECIAL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClientInformationData__s_getInstance_0 -> i64
fn AbeClientInformationData__s_getInstance_0 ()
    returning i64
    (AbeClientInformationData__clinit)
    return (AbeClientInformationData__sget_instance)
# jsig AbeClientInformationData__init_0 i64 -> i64
fn AbeClientInformationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformationData__initFields this)
    return 0:i64
# jsig AbeClientInformationData__new_0 -> i64
fn AbeClientInformationData__new_0 ()
    returning i64
    (AbeClientInformationData__clinit)
    local this : i64 = (jnew (deref jcid_AbeClientInformationData) (deref jsize_AbeClientInformationData))
    (AbeClientInformationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jpackage org.allbinary.business.user.modules.admin.configuration
# jclass AdminConfigurationData extends Object
global AdminConfigurationData__sinit = 0:i64
global AdminConfigurationData__sv_CONTEXTNAME = 0:i64
# jsig AdminConfigurationData__sget_CONTEXTNAME -> i64
fn AdminConfigurationData__sget_CONTEXTNAME ()
    returning i64
    (AdminConfigurationData__clinit)
    return (deref AdminConfigurationData__sv_CONTEXTNAME)
# jsig AdminConfigurationData__sset_CONTEXTNAME i64 -> i64
fn AdminConfigurationData__sset_CONTEXTNAME (v)
    returning i64
    let v = (jI v)
    (AdminConfigurationData__clinit)
    AdminConfigurationData__sv_CONTEXTNAME = v
    return v
# jsig AdminConfigurationData__clinit -> i64
fn AdminConfigurationData__clinit ()
    returning i64
    if ((deref AdminConfigurationData__sinit) != 0:i64)
        return 0:i64
    AdminConfigurationData__sinit = 1:i64
    (Object__clinit)
    AdminConfigurationData__sv_CONTEXTNAME = (jr_str "Admin")
    return 0:i64
# jsig AdminConfigurationData__initFields i64 -> i64
fn AdminConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdminConfigurationData__init_0 i64 -> i64
fn AdminConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AdminConfigurationData__initFields this)
# jsig AdminConfigurationData__new_0 -> i64
fn AdminConfigurationData__new_0 ()
    returning i64
    (AdminConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfigurationData) (deref jsize_AdminConfigurationData))
    (AdminConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


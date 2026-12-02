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
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.globals
# jclass GlobalsData extends Object
global GlobalsData__sinit = 0:i64
global GlobalsData__sv_NAME = 0:i64
# jsig GlobalsData__sget_NAME -> i64
fn GlobalsData__sget_NAME ()
    returning i64
    (GlobalsData__clinit)
    return (deref GlobalsData__sv_NAME)
# jsig GlobalsData__sset_NAME i64 -> i64
fn GlobalsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GlobalsData__clinit)
    GlobalsData__sv_NAME = v
    return v
# jsig GlobalsData__clinit -> i64
fn GlobalsData__clinit ()
    returning i64
    if ((deref GlobalsData__sinit) != 0:i64)
        return 0:i64
    GlobalsData__sinit = 1:i64
    (Object__clinit)
    GlobalsData__sv_NAME = (jr_str "GLOBALS_NAME")
    return 0:i64
# jsig GlobalsData__initFields i64 -> i64
fn GlobalsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GlobalsData__init_0 i64 -> i64
fn GlobalsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GlobalsData__initFields this)
    return 0:i64
# jsig GlobalsData__new_0 -> i64
fn GlobalsData__new_0 ()
    returning i64
    (GlobalsData__clinit)
    local this : i64 = (jnew (deref jcid_GlobalsData) (deref jsize_GlobalsData))
    (GlobalsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


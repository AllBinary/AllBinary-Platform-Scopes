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
# jpackage org.allbinary.logic.visual.transform.template.customizer.bodies
# jclass BodyData extends Object
# jfield BodyData NAME VIEWNAMEKEY MIN
global BodyData__sinit = 0:i64
global BodyData__sv_instance = 0:i64
# jsig BodyData__sget_instance -> i64
fn BodyData__sget_instance ()
    returning i64
    (BodyData__clinit)
    return (deref BodyData__sv_instance)
# jsig BodyData__sset_instance i64 -> i64
fn BodyData__sset_instance (v)
    returning i64
    let v = (jI v)
    (BodyData__clinit)
    BodyData__sv_instance = v
    return v
# jsig BodyData__clinit -> i64
fn BodyData__clinit ()
    returning i64
    if ((deref BodyData__sinit) != 0:i64)
        return 0:i64
    BodyData__sinit = 1:i64
    (Object__clinit)
    BodyData__sv_instance = (BodyData__new_0)
    return 0:i64
# jsig BodyData__initFields i64 -> i64
fn BodyData__initFields (this)
    returning i64
    let this = (jI this)
    (BodyData__uset_NAME this (jr_str "BODY_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BodyData__uset_VIEWNAMEKEY this (jr_str "Body"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BodyData__uset_MIN this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BodyData__init_0 i64 -> i64
fn BodyData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BodyData__initFields this)
    return 0:i64
# jsig BodyData__new_0 -> i64
fn BodyData__new_0 ()
    returning i64
    (BodyData__clinit)
    local this : i64 = (jnew (deref jcid_BodyData) (deref jsize_BodyData))
    (BodyData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BodyData__s_getInstance_0 -> i64
fn BodyData__s_getInstance_0 ()
    returning i64
    (BodyData__clinit)
    return (BodyData__sget_instance)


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
# jpackage org.allbinary.logic.control.workflow
# jclass WorkFlowData extends Object
# jfield WorkFlowData WORKFLOWS WORKFLOW NAME DATA
global WorkFlowData__sinit = 0:i64
global WorkFlowData__sv_instance = 0:i64
# jsig WorkFlowData__sget_instance -> i64
fn WorkFlowData__sget_instance ()
    returning i64
    (WorkFlowData__clinit)
    return (deref WorkFlowData__sv_instance)
# jsig WorkFlowData__sset_instance i64 -> i64
fn WorkFlowData__sset_instance (v)
    returning i64
    let v = (jI v)
    (WorkFlowData__clinit)
    WorkFlowData__sv_instance = v
    return v
# jsig WorkFlowData__clinit -> i64
fn WorkFlowData__clinit ()
    returning i64
    if ((deref WorkFlowData__sinit) != 0:i64)
        return 0:i64
    WorkFlowData__sinit = 1:i64
    (Object__clinit)
    WorkFlowData__sv_instance = (WorkFlowData__new_0)
    return 0:i64
# jsig WorkFlowData__initFields i64 -> i64
fn WorkFlowData__initFields (this)
    returning i64
    let this = (jI this)
    (WorkFlowData__uset_WORKFLOWS this (jr_str "WORKFLOWS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowData__uset_WORKFLOW this (jr_str "WORKFLOW"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowData__uset_NAME this (jr_str "WORKFLOW_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowData__uset_DATA this (jr_str "WORKFLOW_DATA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowData__s_getInstance_0 -> i64
fn WorkFlowData__s_getInstance_0 ()
    returning i64
    (WorkFlowData__clinit)
    return (WorkFlowData__sget_instance)
# jsig WorkFlowData__init_0 i64 -> i64
fn WorkFlowData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowData__initFields this)
    return 0:i64
# jsig WorkFlowData__new_0 -> i64
fn WorkFlowData__new_0 ()
    returning i64
    (WorkFlowData__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowData) (deref jsize_WorkFlowData))
    (WorkFlowData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jpackage org.allbinary.data.tables.workflow
# jclass WorkFlowEntityFactory extends Object
# jfield WorkFlowEntityFactory logUtil
global WorkFlowEntityFactory__sinit = 0:i64
global WorkFlowEntityFactory__sv_instance = 0:i64
# jsig WorkFlowEntityFactory__sget_instance -> i64
fn WorkFlowEntityFactory__sget_instance ()
    returning i64
    (WorkFlowEntityFactory__clinit)
    return (deref WorkFlowEntityFactory__sv_instance)
# jsig WorkFlowEntityFactory__sset_instance i64 -> i64
fn WorkFlowEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (WorkFlowEntityFactory__clinit)
    WorkFlowEntityFactory__sv_instance = v
    return v
# jsig WorkFlowEntityFactory__clinit -> i64
fn WorkFlowEntityFactory__clinit ()
    returning i64
    if ((deref WorkFlowEntityFactory__sinit) != 0:i64)
        return 0:i64
    WorkFlowEntityFactory__sinit = 1:i64
    (Object__clinit)
    WorkFlowEntityFactory__sv_instance = (WorkFlowEntityFactory__new_0)
    return 0:i64
# jsig WorkFlowEntityFactory__initFields i64 -> i64
fn WorkFlowEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (WorkFlowEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntityFactory__s_getInstance_0 -> i64
fn WorkFlowEntityFactory__s_getInstance_0 ()
    returning i64
    (WorkFlowEntityFactory__clinit)
    return (WorkFlowEntityFactory__sget_instance)
# jsig WorkFlowEntityFactory__init_0 i64 -> i64
fn WorkFlowEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntityFactory__initFields this)
    return 0:i64
# jsig WorkFlowEntityFactory__new_0 -> i64
fn WorkFlowEntityFactory__new_0 ()
    returning i64
    (WorkFlowEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowEntityFactory) (deref jsize_WorkFlowEntityFactory))
    (WorkFlowEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkFlowEntityFactory__m_create2_0 i64 -> i64
fn WorkFlowEntityFactory__m_create2_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (WorkFlowEntity__new_0)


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
# jpackage org.allbinary.logic.communication.log
# jclass LogBuffer extends Object
# jfield LogBuffer logUtil logEntryVector
global LogBuffer__sinit = 0:i64
# jsig LogBuffer__clinit -> i64
fn LogBuffer__clinit ()
    returning i64
    if ((deref LogBuffer__sinit) != 0:i64)
        return 0:i64
    LogBuffer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogBuffer__initFields i64 -> i64
fn LogBuffer__initFields (this)
    returning i64
    let this = (jI this)
    (LogBuffer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogBuffer__init_0 i64 -> i64
fn LogBuffer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogBuffer__initFields this)
    (LogBuffer__uset_logEntryVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogBuffer__new_0 -> i64
fn LogBuffer__new_0 ()
    returning i64
    (LogBuffer__clinit)
    local this : i64 = (jnew (deref jcid_LogBuffer) (deref jsize_LogBuffer))
    (LogBuffer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogBuffer__m_add_1__pO__xLog i64 i64 -> i64
fn LogBuffer__m_add_1__pO__xLog (this p_log)
    returning i64
    let this = (jI this)
    let p_log = (jI p_log)
    local l_log : i64 = p_log
    (jm_add_1__hO__xLog (LogBuffer__uget_logEntryVector this) (deref l_log))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogBuffer__m_logAll_0 i64 -> i64
fn LogBuffer__m_logAll_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (LogBuffer__uget_logEntryVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68526 : bool = true
    loop ()
        if (not (deref jfirst_N68526))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68526 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_log : i64 = (jm_get_1__hI (LogBuffer__uget_logEntryVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putL_1__hO__xLog (LogBuffer__uget_logUtil this) (deref l_log))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


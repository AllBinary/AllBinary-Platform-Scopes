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
# jpackage org.allbinary.logic.communication.java.vm.stats
# jclass JvmStatistics extends Object
# jfield JvmStatistics runtime
global JvmStatistics__sinit = 0:i64
# jsig JvmStatistics__clinit -> i64
fn JvmStatistics__clinit ()
    returning i64
    if ((deref JvmStatistics__sinit) != 0:i64)
        return 0:i64
    JvmStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig JvmStatistics__initFields i64 -> i64
fn JvmStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JvmStatistics__init_0 i64 -> i64
fn JvmStatistics__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JvmStatistics__initFields this)
    (JvmStatistics__uset_runtime this (Runtime__s_getRuntime_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JvmStatistics__new_0 -> i64
fn JvmStatistics__new_0 ()
    returning i64
    (JvmStatistics__clinit)
    local this : i64 = (jnew (deref jcid_JvmStatistics) (deref jsize_JvmStatistics))
    (JvmStatistics__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JvmStatistics__m_getFreeMemoryBytes_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryBytes_0 (this)
    returning i64
    let this = (jI this)
    return (jm_freeMemory_0 (JvmStatistics__uget_runtime this))
# jsig JvmStatistics__m_getFreeMemoryKilobytes_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryKilobytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getFreeMemoryBytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getFreeMemoryMegabytes_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryMegabytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getFreeMemoryKilobytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getMaxMemoryBytes_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryBytes_0 (this)
    returning i64
    let this = (jI this)
    return (jm_maxMemory_0 (JvmStatistics__uget_runtime this))
# jsig JvmStatistics__m_getMaxMemoryKilobytes_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryKilobytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getMaxMemoryBytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getMaxMemoryMegabytes_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryMegabytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getMaxMemoryKilobytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getTotalMemoryBytes_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryBytes_0 (this)
    returning i64
    let this = (jI this)
    return (jm_totalMemory_0 (JvmStatistics__uget_runtime this))
# jsig JvmStatistics__m_getTotalMemoryKilobytes_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryKilobytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getTotalMemoryBytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getTotalMemoryMegabytes_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryMegabytes_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getTotalMemoryKilobytes_0 this) 1024:i64)
# jsig JvmStatistics__m_getFreeMemoryBytesLong_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryBytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getFreeMemoryBytes_0 this))
# jsig JvmStatistics__m_getFreeMemoryKilobytesLong_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryKilobytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getFreeMemoryKilobytes_0 this))
# jsig JvmStatistics__m_getFreeMemoryMegabytesLong_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryMegabytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getFreeMemoryMegabytes_0 this))
# jsig JvmStatistics__m_getMaxMemoryBytesLong_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryBytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getMaxMemoryBytes_0 this))
# jsig JvmStatistics__m_getMaxMemoryKilobytesLong_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryKilobytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getMaxMemoryKilobytes_0 this))
# jsig JvmStatistics__m_getMaxMemoryMegabytesLong_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryMegabytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getMaxMemoryMegabytes_0 this))
# jsig JvmStatistics__m_getTotalMemoryBytesLong_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryBytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getTotalMemoryBytes_0 this))
# jsig JvmStatistics__m_getTotalMemoryKilobytesLong_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryKilobytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getTotalMemoryKilobytes_0 this))
# jsig JvmStatistics__m_getTotalMemoryMegabytesLong_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryMegabytesLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getTotalMemoryMegabytes_0 this))
# jsig JvmStatistics__m_getFreeMemoryBytesString_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryBytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getFreeMemoryBytesLong_0 this))
# jsig JvmStatistics__m_getFreeMemoryKilobytesString_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryKilobytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getFreeMemoryKilobytesLong_0 this))
# jsig JvmStatistics__m_getFreeMemoryMegabytesString_0 i64 -> i64
fn JvmStatistics__m_getFreeMemoryMegabytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getFreeMemoryMegabytesLong_0 this))
# jsig JvmStatistics__m_getMaxMemoryBytesString_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryBytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getMaxMemoryBytesLong_0 this))
# jsig JvmStatistics__m_getMaxMemoryKilobytesString_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryKilobytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getMaxMemoryKilobytesLong_0 this))
# jsig JvmStatistics__m_getMaxMemoryMegabytesString_0 i64 -> i64
fn JvmStatistics__m_getMaxMemoryMegabytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getMaxMemoryMegabytesLong_0 this))
# jsig JvmStatistics__m_getTotalMemoryBytesString_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryBytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getTotalMemoryBytesLong_0 this))
# jsig JvmStatistics__m_getTotalMemoryKilobytesString_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryKilobytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getTotalMemoryKilobytesLong_0 this))
# jsig JvmStatistics__m_getTotalMemoryMegabytesString_0 i64 -> i64
fn JvmStatistics__m_getTotalMemoryMegabytesString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getTotalMemoryMegabytesLong_0 this))
# jsig JvmStatistics__m_getNumberOfThreads_0 i64 -> i64
fn JvmStatistics__m_getNumberOfThreads_0 (this)
    returning i64
    let this = (jI this)
    return (Thread__s_activeCount_0)
# jsig JvmStatistics__m_getNumberOfThreadsLong_0 i64 -> i64
fn JvmStatistics__m_getNumberOfThreadsLong_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (jm_getNumberOfThreads_0 this))
# jsig JvmStatistics__m_getNumberOfThreadsString_0 i64 -> i64
fn JvmStatistics__m_getNumberOfThreadsString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getNumberOfThreadsLong_0 this))
# jsig JvmStatistics__m_collectGarbage_0 i64 -> i64
fn JvmStatistics__m_collectGarbage_0 (this)
    returning i64
    let this = (jI this)
    (jm_gc_0 (JvmStatistics__uget_runtime this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


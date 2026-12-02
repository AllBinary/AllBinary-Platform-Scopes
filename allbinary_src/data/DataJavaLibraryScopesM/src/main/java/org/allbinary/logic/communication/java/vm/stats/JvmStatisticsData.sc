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
# jclass JvmStatisticsData extends Object
global JvmStatisticsData__sinit = 0:i64
global JvmStatisticsData__sv_JVM_STATISTICS = 0:i64
# jsig JvmStatisticsData__sget_JVM_STATISTICS -> i64
fn JvmStatisticsData__sget_JVM_STATISTICS ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_JVM_STATISTICS)
# jsig JvmStatisticsData__sset_JVM_STATISTICS i64 -> i64
fn JvmStatisticsData__sset_JVM_STATISTICS (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_JVM_STATISTICS = v
    return v
global JvmStatisticsData__sv_NAME = 0:i64
# jsig JvmStatisticsData__sget_NAME -> i64
fn JvmStatisticsData__sget_NAME ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_NAME)
# jsig JvmStatisticsData__sset_NAME i64 -> i64
fn JvmStatisticsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_NAME = v
    return v
global JvmStatisticsData__sv_TOTAL_MEMORY_BYTES = 0:i64
# jsig JvmStatisticsData__sget_TOTAL_MEMORY_BYTES -> i64
fn JvmStatisticsData__sget_TOTAL_MEMORY_BYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_TOTAL_MEMORY_BYTES)
# jsig JvmStatisticsData__sset_TOTAL_MEMORY_BYTES i64 -> i64
fn JvmStatisticsData__sset_TOTAL_MEMORY_BYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_TOTAL_MEMORY_BYTES = v
    return v
global JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES = 0:i64
# jsig JvmStatisticsData__sget_TOTAL_MEMORY_KILOBYTES -> i64
fn JvmStatisticsData__sget_TOTAL_MEMORY_KILOBYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES)
# jsig JvmStatisticsData__sset_TOTAL_MEMORY_KILOBYTES i64 -> i64
fn JvmStatisticsData__sset_TOTAL_MEMORY_KILOBYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES = v
    return v
global JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES = 0:i64
# jsig JvmStatisticsData__sget_TOTAL_MEMORY_MEGABYTES -> i64
fn JvmStatisticsData__sget_TOTAL_MEMORY_MEGABYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES)
# jsig JvmStatisticsData__sset_TOTAL_MEMORY_MEGABYTES i64 -> i64
fn JvmStatisticsData__sset_TOTAL_MEMORY_MEGABYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES = v
    return v
global JvmStatisticsData__sv_FREE_MEMORY_BYTES = 0:i64
# jsig JvmStatisticsData__sget_FREE_MEMORY_BYTES -> i64
fn JvmStatisticsData__sget_FREE_MEMORY_BYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_FREE_MEMORY_BYTES)
# jsig JvmStatisticsData__sset_FREE_MEMORY_BYTES i64 -> i64
fn JvmStatisticsData__sset_FREE_MEMORY_BYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_FREE_MEMORY_BYTES = v
    return v
global JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES = 0:i64
# jsig JvmStatisticsData__sget_FREE_MEMORY_KILOBYTES -> i64
fn JvmStatisticsData__sget_FREE_MEMORY_KILOBYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES)
# jsig JvmStatisticsData__sset_FREE_MEMORY_KILOBYTES i64 -> i64
fn JvmStatisticsData__sset_FREE_MEMORY_KILOBYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES = v
    return v
global JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES = 0:i64
# jsig JvmStatisticsData__sget_FREE_MEMORY_MEGABYTES -> i64
fn JvmStatisticsData__sget_FREE_MEMORY_MEGABYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES)
# jsig JvmStatisticsData__sset_FREE_MEMORY_MEGABYTES i64 -> i64
fn JvmStatisticsData__sset_FREE_MEMORY_MEGABYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES = v
    return v
global JvmStatisticsData__sv_MAX_MEMORY_BYTES = 0:i64
# jsig JvmStatisticsData__sget_MAX_MEMORY_BYTES -> i64
fn JvmStatisticsData__sget_MAX_MEMORY_BYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_MAX_MEMORY_BYTES)
# jsig JvmStatisticsData__sset_MAX_MEMORY_BYTES i64 -> i64
fn JvmStatisticsData__sset_MAX_MEMORY_BYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_MAX_MEMORY_BYTES = v
    return v
global JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES = 0:i64
# jsig JvmStatisticsData__sget_MAX_MEMORY_KILOBYTES -> i64
fn JvmStatisticsData__sget_MAX_MEMORY_KILOBYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES)
# jsig JvmStatisticsData__sset_MAX_MEMORY_KILOBYTES i64 -> i64
fn JvmStatisticsData__sset_MAX_MEMORY_KILOBYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES = v
    return v
global JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES = 0:i64
# jsig JvmStatisticsData__sget_MAX_MEMORY_MEGABYTES -> i64
fn JvmStatisticsData__sget_MAX_MEMORY_MEGABYTES ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES)
# jsig JvmStatisticsData__sset_MAX_MEMORY_MEGABYTES i64 -> i64
fn JvmStatisticsData__sset_MAX_MEMORY_MEGABYTES (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES = v
    return v
global JvmStatisticsData__sv_NUMBER_OF_THREADS = 0:i64
# jsig JvmStatisticsData__sget_NUMBER_OF_THREADS -> i64
fn JvmStatisticsData__sget_NUMBER_OF_THREADS ()
    returning i64
    (JvmStatisticsData__clinit)
    return (deref JvmStatisticsData__sv_NUMBER_OF_THREADS)
# jsig JvmStatisticsData__sset_NUMBER_OF_THREADS i64 -> i64
fn JvmStatisticsData__sset_NUMBER_OF_THREADS (v)
    returning i64
    let v = (jI v)
    (JvmStatisticsData__clinit)
    JvmStatisticsData__sv_NUMBER_OF_THREADS = v
    return v
# jsig JvmStatisticsData__clinit -> i64
fn JvmStatisticsData__clinit ()
    returning i64
    if ((deref JvmStatisticsData__sinit) != 0:i64)
        return 0:i64
    JvmStatisticsData__sinit = 1:i64
    (Object__clinit)
    JvmStatisticsData__sv_JVM_STATISTICS = (jr_str "JVM_STATISTICS_")
    JvmStatisticsData__sv_NAME = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "NAME"))
    JvmStatisticsData__sv_TOTAL_MEMORY_BYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "TOTAL_MEMORY_BYTES"))
    JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "TOTAL_MEMORY_KILOBYTES"))
    JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "TOTAL_MEMORY_MEGABYTES"))
    JvmStatisticsData__sv_FREE_MEMORY_BYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "FREE_MEMORY_BYTES"))
    JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "FREE_MEMORY_KILOBYTES"))
    JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "FREE_MEMORY_MEGABYTES"))
    JvmStatisticsData__sv_MAX_MEMORY_BYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "MAX_MEMORY_BYTES"))
    JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "MAX_MEMORY_KILOBYTES"))
    JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "MAX_MEMORY_MEGABYTES"))
    JvmStatisticsData__sv_NUMBER_OF_THREADS = (jr_concat (JvmStatisticsData__sget_JVM_STATISTICS) (jr_str "NUMBER_OF_THREADS"))
    return 0:i64
# jsig JvmStatisticsData__initFields i64 -> i64
fn JvmStatisticsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JvmStatisticsData__init_0 i64 -> i64
fn JvmStatisticsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JvmStatisticsData__initFields this)
    return 0:i64
# jsig JvmStatisticsData__new_0 -> i64
fn JvmStatisticsData__new_0 ()
    returning i64
    (JvmStatisticsData__clinit)
    local this : i64 = (jnew (deref jcid_JvmStatisticsData) (deref jsize_JvmStatisticsData))
    (JvmStatisticsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


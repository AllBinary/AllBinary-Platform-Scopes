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
# jclass JvmStatisticsMapping extends JvmStatistics implements TableMappingInterface
global JvmStatisticsMapping__sinit = 0:i64
# jsig JvmStatisticsMapping__clinit -> i64
fn JvmStatisticsMapping__clinit ()
    returning i64
    if ((deref JvmStatisticsMapping__sinit) != 0:i64)
        return 0:i64
    JvmStatisticsMapping__sinit = 1:i64
    (JvmStatistics__clinit)
    return 0:i64
# jsig JvmStatisticsMapping__initFields i64 -> i64
fn JvmStatisticsMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JvmStatisticsMapping__init_0 i64 -> i64
fn JvmStatisticsMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (JvmStatistics__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JvmStatisticsMapping__initFields this)
    return 0:i64
# jsig JvmStatisticsMapping__new_0 -> i64
fn JvmStatisticsMapping__new_0 ()
    returning i64
    (JvmStatisticsMapping__clinit)
    local this : i64 = (jnew (deref jcid_JvmStatisticsMapping) (deref jsize_JvmStatisticsMapping))
    (JvmStatisticsMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JvmStatisticsMapping__m_toHashMap_0 i64 -> i64
fn JvmStatisticsMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_FREE_MEMORY_BYTES) (jm_getFreeMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_FREE_MEMORY_KILOBYTES) (jm_getFreeMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_FREE_MEMORY_MEGABYTES) (jm_getFreeMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_MAX_MEMORY_BYTES) (jm_getMaxMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_MAX_MEMORY_KILOBYTES) (jm_getMaxMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_MAX_MEMORY_MEGABYTES) (jm_getMaxMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_NUMBER_OF_THREADS) (jm_getNumberOfThreadsString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_TOTAL_MEMORY_BYTES) (jm_getTotalMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_TOTAL_MEMORY_KILOBYTES) (jm_getTotalMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (JvmStatisticsData__sget_TOTAL_MEMORY_MEGABYTES) (jm_getTotalMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig JvmStatisticsMapping__m_getKey_0 i64 -> i64
fn JvmStatisticsMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (JvmStatisticsData__sget_NAME)
# jsig JvmStatisticsMapping__m_toVector_0 i64 -> i64
fn JvmStatisticsMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getFreeMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getFreeMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getFreeMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getMaxMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getMaxMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getMaxMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getNumberOfThreadsString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getTotalMemoryBytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getTotalMemoryKilobytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_getTotalMemoryMegabytesString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)


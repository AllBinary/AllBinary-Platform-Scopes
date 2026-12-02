#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapCellHistoryProgressBase extends Object
global GeographicMapCellHistoryProgressBase__sinit = 0:i64
global GeographicMapCellHistoryProgressBase__sv_instance = 0:i64
# jsig GeographicMapCellHistoryProgressBase__sget_instance -> i64
fn GeographicMapCellHistoryProgressBase__sget_instance ()
    returning i64
    (GeographicMapCellHistoryProgressBase__clinit)
    return (deref GeographicMapCellHistoryProgressBase__sv_instance)
# jsig GeographicMapCellHistoryProgressBase__sset_instance i64 -> i64
fn GeographicMapCellHistoryProgressBase__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellHistoryProgressBase__clinit)
    GeographicMapCellHistoryProgressBase__sv_instance = v
    return v
# jsig GeographicMapCellHistoryProgressBase__clinit -> i64
fn GeographicMapCellHistoryProgressBase__clinit ()
    returning i64
    if ((deref GeographicMapCellHistoryProgressBase__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellHistoryProgressBase__sinit = 1:i64
    (Object__clinit)
    GeographicMapCellHistoryProgressBase__sv_instance = (GeographicMapCellHistoryProgressBase__new_0)
    return 0:i64
# jsig GeographicMapCellHistoryProgressBase__initFields i64 -> i64
fn GeographicMapCellHistoryProgressBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeographicMapCellHistoryProgressBase__s_getInstance_0 -> i64
fn GeographicMapCellHistoryProgressBase__s_getInstance_0 ()
    returning i64
    (GeographicMapCellHistoryProgressBase__clinit)
    return (GeographicMapCellHistoryProgressBase__sget_instance)
# jsig GeographicMapCellHistoryProgressBase__init_0 i64 -> i64
fn GeographicMapCellHistoryProgressBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistoryProgressBase__initFields this)
    return 0:i64
# jsig GeographicMapCellHistoryProgressBase__new_0 -> i64
fn GeographicMapCellHistoryProgressBase__new_0 ()
    returning i64
    (GeographicMapCellHistoryProgressBase__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellHistoryProgressBase) (deref jsize_GeographicMapCellHistoryProgressBase))
    (GeographicMapCellHistoryProgressBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellHistoryProgressBase__m_init_0 i64 -> i64
fn GeographicMapCellHistoryProgressBase__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistoryProgressBase__m_isAnyProgress_0 i64 -> i64
fn GeographicMapCellHistoryProgressBase__m_isAnyProgress_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.logic.io.path
# jclass AbFilePath extends AbPath
global AbFilePath__sinit = 0:i64
# jsig AbFilePath__clinit -> i64
fn AbFilePath__clinit ()
    returning i64
    if ((deref AbFilePath__sinit) != 0:i64)
        return 0:i64
    AbFilePath__sinit = 1:i64
    (AbPath__clinit)
    return 0:i64
# jsig AbFilePath__initFields i64 -> i64
fn AbFilePath__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFilePath__init_1 i64 i64 -> i64
fn AbFilePath__init_1 (this p_aPath)
    returning i64
    let this = (jI this)
    let p_aPath = (jI p_aPath)
    local l_aPath : i64 = p_aPath
    (AbPath__init_2 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFilePath__initFields this)
    local l_pathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPathUtil : i64 = (PathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFilePath__uset_schema this (jm_getSchema_1__hS this (deref l_aPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS this (jm_getNameFromPath_1__hS (deref l_pathData) (deref l_aPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPath_1__hS this (jm_adjust_1__hU (deref l_abPathUtil) (jm_getPathFromPath_1__hS this (jm_toString_0 (jm_removeNameFromPath_1__hS (deref l_abPathUtil) (deref l_aPath))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFilePath__new_1 i64 -> i64
fn AbFilePath__new_1 (p_aPath)
    returning i64
    let p_aPath = (jI p_aPath)
    (AbFilePath__clinit)
    local this : i64 = (jnew (deref jcid_AbFilePath) (deref jsize_AbFilePath))
    (AbFilePath__init_1 (deref this) p_aPath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


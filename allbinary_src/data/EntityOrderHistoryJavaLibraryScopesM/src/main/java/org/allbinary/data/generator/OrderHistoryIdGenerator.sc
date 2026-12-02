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
# jpackage org.allbinary.data.generator
# jclass OrderHistoryIdGenerator extends UniqueIdGenerator
# jfield OrderHistoryIdGenerator IDFILE
global OrderHistoryIdGenerator__sinit = 0:i64
# jsig OrderHistoryIdGenerator__clinit -> i64
fn OrderHistoryIdGenerator__clinit ()
    returning i64
    if ((deref OrderHistoryIdGenerator__sinit) != 0:i64)
        return 0:i64
    OrderHistoryIdGenerator__sinit = 1:i64
    (UniqueIdGenerator__clinit)
    return 0:i64
# jsig OrderHistoryIdGenerator__initFields i64 -> i64
fn OrderHistoryIdGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHistoryIdGenerator__uset_IDFILE this (jr_str "orderhistoryId"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryIdGenerator__init_0 i64 -> i64
fn OrderHistoryIdGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (UniqueIdGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryIdGenerator__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryIdGenerator__uget_IDFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UniqueIdGenerator__sget_EXT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniqueIdGenerator__m_setFile_2__hSS this (jm_toString_0 (deref l_stringBuffer)) (OrderHistoryIdGenerator__uget_IDFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryIdGenerator__new_0 -> i64
fn OrderHistoryIdGenerator__new_0 ()
    returning i64
    (OrderHistoryIdGenerator__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryIdGenerator) (deref jsize_OrderHistoryIdGenerator))
    (OrderHistoryIdGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


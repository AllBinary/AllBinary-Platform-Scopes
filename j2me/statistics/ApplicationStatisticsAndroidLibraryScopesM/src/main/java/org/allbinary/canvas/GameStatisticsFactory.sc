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
# jpackage org.allbinary.canvas
# jclass GameStatisticsFactory extends AndroidGameStatistics
# jfield GameStatisticsFactory stringBuffer
global GameStatisticsFactory__sinit = 0:i64
global GameStatisticsFactory__sv_SINGLETON = 0:i64
# jsig GameStatisticsFactory__sget_SINGLETON -> i64
fn GameStatisticsFactory__sget_SINGLETON ()
    returning i64
    (GameStatisticsFactory__clinit)
    return (deref GameStatisticsFactory__sv_SINGLETON)
# jsig GameStatisticsFactory__sset_SINGLETON i64 -> i64
fn GameStatisticsFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GameStatisticsFactory__clinit)
    GameStatisticsFactory__sv_SINGLETON = v
    return v
# jsig GameStatisticsFactory__clinit -> i64
fn GameStatisticsFactory__clinit ()
    returning i64
    if ((deref GameStatisticsFactory__sinit) != 0:i64)
        return 0:i64
    GameStatisticsFactory__sinit = 1:i64
    (AndroidGameStatistics__clinit)
    GameStatisticsFactory__sv_SINGLETON = (GameStatisticsFactory__new_0)
    return 0:i64
# jsig GameStatisticsFactory__initFields i64 -> i64
fn GameStatisticsFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameStatisticsFactory__uset_stringBuffer this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameStatisticsFactory__init_0 i64 -> i64
fn GameStatisticsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AndroidGameStatistics__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameStatisticsFactory__initFields this)
# jsig GameStatisticsFactory__new_0 -> i64
fn GameStatisticsFactory__new_0 ()
    returning i64
    (GameStatisticsFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameStatisticsFactory) (deref jsize_GameStatisticsFactory))
    (GameStatisticsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameStatisticsFactory__s_getInstance_0 -> i64
fn GameStatisticsFactory__s_getInstance_0 ()
    returning i64
    (GameStatisticsFactory__clinit)
    return (GameStatisticsFactory__sget_SINGLETON)
# jsig GameStatisticsFactory__m_add_1__pS i64 i64 -> i64
fn GameStatisticsFactory__m_add_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    if (jt (jb ((jm_length_0 (GameStatisticsFactory__uget_stringBuffer this)) > 12000:i64)))
        (jm_delete_2__hII (GameStatisticsFactory__uget_stringBuffer this) 0:i64 (jm_length_0 (GameStatisticsFactory__uget_stringBuffer this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (GameStatisticsFactory__uget_stringBuffer this) (jr_str "Old Stats Cleared"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (GameStatisticsFactory__uget_stringBuffer this) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameStatisticsFactory__m_toString_0 i64 -> i64
fn GameStatisticsFactory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (AndroidGameStatistics__m_toString_0 this)) (jm_toString_0 (GameStatisticsFactory__uget_stringBuffer this))))


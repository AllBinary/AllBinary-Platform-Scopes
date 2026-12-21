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
# jpackage org.allbinary.time
# jclass TimeStampUtil extends Object
# jfield TimeStampUtil simpleDataFormat
global TimeStampUtil__sinit = 0:i64
global TimeStampUtil__sv_instance = 0:i64
# jsig TimeStampUtil__sget_instance -> i64
fn TimeStampUtil__sget_instance ()
    returning i64
    (TimeStampUtil__clinit)
    return (deref TimeStampUtil__sv_instance)
# jsig TimeStampUtil__sset_instance i64 -> i64
fn TimeStampUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TimeStampUtil__clinit)
    TimeStampUtil__sv_instance = v
    return v
# jsig TimeStampUtil__clinit -> i64
fn TimeStampUtil__clinit ()
    returning i64
    if ((deref TimeStampUtil__sinit) != 0:i64)
        return 0:i64
    TimeStampUtil__sinit = 1:i64
    (Object__clinit)
    TimeStampUtil__sv_instance = (TimeStampUtil__new_0)
    return 0:i64
# jsig TimeStampUtil__initFields i64 -> i64
fn TimeStampUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TimeStampUtil__uset_simpleDataFormat this (SimpleDateFormat__new_1 (jr_str "yyyy-MM-dd HH:mm:ss.SSS")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeStampUtil__s_getInstance_0 -> i64
fn TimeStampUtil__s_getInstance_0 ()
    returning i64
    (TimeStampUtil__clinit)
    return (TimeStampUtil__sget_instance)
# jsig TimeStampUtil__init_0 i64 -> i64
fn TimeStampUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeStampUtil__initFields this)
    return 0:i64
# jsig TimeStampUtil__new_0 -> i64
fn TimeStampUtil__new_0 ()
    returning i64
    (TimeStampUtil__clinit)
    local this : i64 = (jnew (deref jcid_TimeStampUtil) (deref jsize_TimeStampUtil))
    (TimeStampUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeStampUtil__m_getAsString_0 i64 -> i64
fn TimeStampUtil__m_getAsString_0 (this)
    returning i64
    let this = (jI this)
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_date : i64 = (jm_getTime_0 (deref l_calendar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_format_1__hO__xDate (TimeStampUtil__uget_simpleDataFormat this) (deref l_date))


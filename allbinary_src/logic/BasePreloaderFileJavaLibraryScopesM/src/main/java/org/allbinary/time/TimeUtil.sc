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
# jclass TimeUtil extends Object
global TimeUtil__sinit = 0:i64
global TimeUtil__sv_instance = 0:i64
# jsig TimeUtil__sget_instance -> i64
fn TimeUtil__sget_instance ()
    returning i64
    (TimeUtil__clinit)
    return (deref TimeUtil__sv_instance)
# jsig TimeUtil__sset_instance i64 -> i64
fn TimeUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TimeUtil__clinit)
    TimeUtil__sv_instance = v
    return v
global TimeUtil__sv_calendar = 0:i64
# jsig TimeUtil__sget_calendar -> i64
fn TimeUtil__sget_calendar ()
    returning i64
    (TimeUtil__clinit)
    return (deref TimeUtil__sv_calendar)
# jsig TimeUtil__sset_calendar i64 -> i64
fn TimeUtil__sset_calendar (v)
    returning i64
    let v = (jI v)
    (TimeUtil__clinit)
    TimeUtil__sv_calendar = v
    return v
# jsig TimeUtil__clinit -> i64
fn TimeUtil__clinit ()
    returning i64
    if ((deref TimeUtil__sinit) != 0:i64)
        return 0:i64
    TimeUtil__sinit = 1:i64
    (Object__clinit)
    TimeUtil__sv_instance = (TimeUtil__new_0)
    TimeUtil__sv_calendar = (Calendar__s_getInstance_0)
    return 0:i64
# jsig TimeUtil__initFields i64 -> i64
fn TimeUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeUtil__init_0 i64 -> i64
fn TimeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TimeUtil__initFields this)
# jsig TimeUtil__new_0 -> i64
fn TimeUtil__new_0 ()
    returning i64
    (TimeUtil__clinit)
    local this : i64 = (jnew (deref jcid_TimeUtil) (deref jsize_TimeUtil))
    (TimeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeUtil__s_getInstance_0 -> i64
fn TimeUtil__s_getInstance_0 ()
    returning i64
    (TimeUtil__clinit)
    return (TimeUtil__sget_instance)
# jsig TimeUtil__m_setCalendar_5__pOSSSS__xCalendar_String_String_String_String i64 i64 i64 i64 i64 i64 -> i64
fn TimeUtil__m_setCalendar_5__pOSSSS__xCalendar_String_String_String_String (this p_calendar p_yearString p_monthString p_dayString p_hourString)
    returning i64
    let this = (jI this)
    let p_calendar = (jI p_calendar)
    let p_yearString = (jI p_yearString)
    let p_monthString = (jI p_monthString)
    let p_dayString = (jI p_dayString)
    let p_hourString = (jI p_hourString)
    local l_calendar : i64 = p_calendar
    local l_yearString : i64 = p_yearString
    local l_monthString : i64 = p_monthString
    local l_dayString : i64 = p_dayString
    local l_hourString : i64 = p_hourString
    local l_year : i64 = (jm_intValue_0 (Integer__new_1 (deref l_yearString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_month : i64 = (jm_intValue_0 (Integer__new_1 (deref l_monthString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_day : i64 = (jm_intValue_0 (Integer__new_1 (deref l_dayString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hour : i64 = (jm_intValue_0 (Integer__new_1 (deref l_hourString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_5__hIIIII (deref l_calendar) (deref l_year) (deref l_month) (deref l_day) (deref l_hour) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeUtil__m_setCalendarWithTime_7__pOSSSSSS__xCalendar_String_String_String_String_String_String i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TimeUtil__m_setCalendarWithTime_7__pOSSSSSS__xCalendar_String_String_String_String_String_String (this p_calendar p_yearString p_monthString p_dayString p_hourString p_minuteString p_secondString)
    returning i64
    let this = (jI this)
    let p_calendar = (jI p_calendar)
    let p_yearString = (jI p_yearString)
    let p_monthString = (jI p_monthString)
    let p_dayString = (jI p_dayString)
    let p_hourString = (jI p_hourString)
    let p_minuteString = (jI p_minuteString)
    let p_secondString = (jI p_secondString)
    local l_calendar : i64 = p_calendar
    local l_yearString : i64 = p_yearString
    local l_monthString : i64 = p_monthString
    local l_dayString : i64 = p_dayString
    local l_hourString : i64 = p_hourString
    local l_minuteString : i64 = p_minuteString
    local l_secondString : i64 = p_secondString
    local l_year : i64 = (jm_intValue_0 (Integer__new_1 (deref l_yearString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_month : i64 = (jm_intValue_0 (Integer__new_1 (deref l_monthString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_day : i64 = (jm_intValue_0 (Integer__new_1 (deref l_dayString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hour : i64 = (jm_intValue_0 (Integer__new_1 (deref l_hourString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minute : i64 = (jm_intValue_0 (Integer__new_1 (deref l_minuteString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_second : i64 = (jm_intValue_0 (Integer__new_1 (deref l_secondString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_6__hIIIIII (deref l_calendar) (deref l_year) (deref l_month) (deref l_day) (deref l_hour) (deref l_minute) (deref l_second))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeUtil__m_setExpirationCalendar_7__pOSSSSSS__xCalendar_String_String_String_String_String_String i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TimeUtil__m_setExpirationCalendar_7__pOSSSSSS__xCalendar_String_String_String_String_String_String (this p_calendar p_yearsString p_monthsString p_daysString p_hoursString p_minutesString p_secondsString)
    returning i64
    let this = (jI this)
    let p_calendar = (jI p_calendar)
    let p_yearsString = (jI p_yearsString)
    let p_monthsString = (jI p_monthsString)
    let p_daysString = (jI p_daysString)
    let p_hoursString = (jI p_hoursString)
    let p_minutesString = (jI p_minutesString)
    let p_secondsString = (jI p_secondsString)
    local l_calendar : i64 = p_calendar
    local l_yearsString : i64 = p_yearsString
    local l_monthsString : i64 = p_monthsString
    local l_daysString : i64 = p_daysString
    local l_hoursString : i64 = p_hoursString
    local l_minutesString : i64 = p_minutesString
    local l_secondsString : i64 = p_secondsString
    local l_year : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_YEAR)) + (jm_intValue_0 (Integer__new_1 (deref l_yearsString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_month : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_MONTH)) + (jm_intValue_0 (Integer__new_1 (deref l_monthsString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_day : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_DAY_OF_MONTH)) + (jm_intValue_0 (Integer__new_1 (deref l_daysString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hour : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_HOUR)) + (jm_intValue_0 (Integer__new_1 (deref l_hoursString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minute : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_MINUTE)) + (jm_intValue_0 (Integer__new_1 (deref l_minutesString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_second : i64 = (ji ((jm_get_1__hI (deref l_calendar) (Calendar__sget_SECOND)) + (jm_intValue_0 (Integer__new_1 (deref l_secondsString)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_6__hIIIIII (deref l_calendar) (deref l_year) (deref l_month) (deref l_day) (deref l_hour) (deref l_minute) (deref l_second))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeUtil__m_getTotalTime_6__pSSSSSS i64 i64 i64 i64 i64 i64 i64 -> i64
fn TimeUtil__m_getTotalTime_6__pSSSSSS (this p_yearString p_monthString p_dayString p_hourString p_minuteString p_secondString)
    returning i64
    let this = (jI this)
    let p_yearString = (jI p_yearString)
    let p_monthString = (jI p_monthString)
    let p_dayString = (jI p_dayString)
    let p_hourString = (jI p_hourString)
    let p_minuteString = (jI p_minuteString)
    let p_secondString = (jI p_secondString)
    local l_yearString : i64 = p_yearString
    local l_monthString : i64 = p_monthString
    local l_dayString : i64 = p_dayString
    local l_hourString : i64 = p_hourString
    local l_minuteString : i64 = p_minuteString
    local l_secondString : i64 = p_secondString
    local l_time : i64 = (jm_getTimeInMillis_0 (TimeUtil__sget_calendar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setExpirationCalendar_7__hOSSSSSS this (TimeUtil__sget_calendar) (deref l_yearString) (deref l_monthString) (deref l_dayString) (deref l_hourString) (deref l_minuteString) (deref l_secondString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeDelta : i64 = (jm_getTimeInMillis_0 (TimeUtil__sget_calendar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jlsub (deref l_timeDelta) (deref l_time))


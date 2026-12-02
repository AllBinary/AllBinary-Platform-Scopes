# Generated Code Do Not Modify
# jpackage org.allbinary.time
# jclass TimeTypeUtil extends Object
# jfield TimeTypeUtil NIGHT DAY
global TimeTypeUtil__sinit = 0:i64
global TimeTypeUtil__sv_instance = 0:i64
# jsig TimeTypeUtil__sget_instance -> i64
fn TimeTypeUtil__sget_instance ()
    returning i64
    (TimeTypeUtil__clinit)
    return (deref TimeTypeUtil__sv_instance)
# jsig TimeTypeUtil__sset_instance i64 -> i64
fn TimeTypeUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TimeTypeUtil__clinit)
    TimeTypeUtil__sv_instance = v
    return v
# jsig TimeTypeUtil__clinit -> i64
fn TimeTypeUtil__clinit ()
    returning i64
    if ((deref TimeTypeUtil__sinit) != 0:i64)
        return 0:i64
    TimeTypeUtil__sinit = 1:i64
    (Object__clinit)
    TimeTypeUtil__sv_instance = (TimeTypeUtil__new_0)
    return 0:i64
# jsig TimeTypeUtil__initFields i64 -> i64
fn TimeTypeUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TimeTypeUtil__uset_NIGHT this (jr_str "Night"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeTypeUtil__uset_DAY this (jr_str "Day"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeUtil__init_0 i64 -> i64
fn TimeTypeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TimeTypeUtil__initFields this)
# jsig TimeTypeUtil__new_0 -> i64
fn TimeTypeUtil__new_0 ()
    returning i64
    (TimeTypeUtil__clinit)
    local this : i64 = (jnew (deref jcid_TimeTypeUtil) (deref jsize_TimeTypeUtil))
    (TimeTypeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeTypeUtil__s_getInstance_0 -> i64
fn TimeTypeUtil__s_getInstance_0 ()
    returning i64
    (TimeTypeUtil__clinit)
    return (TimeTypeUtil__sget_instance)
# jsig TimeTypeUtil__m_isNight_0 i64 -> i64
fn TimeTypeUtil__m_isNight_0 (this)
    returning i64
    let this = (jI this)
    local l_hoursOfDay : i64 = (jm_getHourOfDay_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((jt (jb ((deref l_hoursOfDay) < 6:i64))) or (jt (jb ((deref l_hoursOfDay) > 18:i64)))))
# jsig TimeTypeUtil__m_getHourOfDay_0 i64 -> i64
fn TimeTypeUtil__m_getHourOfDay_0 (this)
    returning i64
    let this = (jI this)
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_1__hI (deref l_calendar) (Calendar__sget_HOUR_OF_DAY))
# jsig TimeTypeUtil__m_getNightOrDay_0 i64 -> i64
fn TimeTypeUtil__m_getNightOrDay_0 (this)
    returning i64
    let this = (jI this)
    return (do (if (jt (jm_isNight_0 this)) (TimeTypeUtil__uget_NIGHT this)) (else (TimeTypeUtil__uget_DAY this)))
# jsig TimeTypeUtil__m_getHourOfDay_1__pL i64 i64 -> i64
fn TimeTypeUtil__m_getHourOfDay_1__pL (this p_timeInMillis)
    returning i64
    let this = (jI this)
    let p_timeInMillis = (jI p_timeInMillis)
    local l_timeInMillis : i64 = p_timeInMillis
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeInMillis_1__hL (deref l_calendar) (deref l_timeInMillis))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_1__hI (deref l_calendar) (Calendar__sget_HOUR_OF_DAY))
# jsig TimeTypeUtil__m_isNight_1__pL i64 i64 -> i64
fn TimeTypeUtil__m_isNight_1__pL (this p_timeInMillis)
    returning i64
    let this = (jI this)
    let p_timeInMillis = (jI p_timeInMillis)
    local l_timeInMillis : i64 = p_timeInMillis
    local l_hoursOfDay : i64 = (jm_getHourOfDay_1__hL this (deref l_timeInMillis))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((jt (jb ((deref l_hoursOfDay) < 6:i64))) or (jt (jb ((deref l_hoursOfDay) > 18:i64)))))
# jsig TimeTypeUtil__m_getNightOrDay_1__pL i64 i64 -> i64
fn TimeTypeUtil__m_getNightOrDay_1__pL (this p_timeInMillis)
    returning i64
    let this = (jI this)
    let p_timeInMillis = (jI p_timeInMillis)
    local l_timeInMillis : i64 = p_timeInMillis
    return (do (if (jt (jm_isNight_1__hL this (deref l_timeInMillis))) (TimeTypeUtil__uget_NIGHT this)) (else (TimeTypeUtil__uget_DAY this)))


# Generated Code Do Not Modify
# jpackage org.allbinary.time
# jclass TimeTypeTest extends Object
global TimeTypeTest__sinit = 0:i64
# jsig TimeTypeTest__clinit -> i64
fn TimeTypeTest__clinit ()
    returning i64
    if ((deref TimeTypeTest__sinit) != 0:i64)
        return 0:i64
    TimeTypeTest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TimeTypeTest__initFields i64 -> i64
fn TimeTypeTest__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeTypeTest__init_0 i64 -> i64
fn TimeTypeTest__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TimeTypeTest__initFields this)
# jsig TimeTypeTest__new_0 -> i64
fn TimeTypeTest__new_0 ()
    returning i64
    (TimeTypeTest__clinit)
    local this : i64 = (jnew (deref jcid_TimeTypeTest) (deref jsize_TimeTypeTest))
    (TimeTypeTest__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeTypeTest__s_millisForHourLocal_1__pI i64 -> i64
fn TimeTypeTest__s_millisForHourLocal_1__pI (p_hour)
    returning i64
    let p_hour = (jI p_hour)
    (TimeTypeTest__clinit)
    local l_hour : i64 = p_hour
    local l_cal : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hII (deref l_cal) (Calendar__sget_HOUR_OF_DAY) (deref l_hour))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hII (deref l_cal) (Calendar__sget_MINUTE) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hII (deref l_cal) (Calendar__sget_SECOND) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hII (deref l_cal) (Calendar__sget_MILLISECOND) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getTimeInMillis_0 (deref l_cal))
# jsig TimeTypeTest__m_isNight_returnsTrue_for_hours_less_than_6_0 i64 -> i64
fn TimeTypeTest__m_isNight_returnsTrue_for_hours_less_than_6_0 (this)
    returning i64
    let this = (jI this)
    local jiterable_N67050 : i64 = (do (let ja1 = (jr_newArray 6:i64)) (jr_aput ja1 0:i64 0:i64) (jr_aput ja1 1:i64 1:i64) (jr_aput ja1 2:i64 2:i64) (jr_aput ja1 3:i64 3:i64) (jr_aput ja1 4:i64 4:i64) (jr_aput ja1 5:i64 5:i64) ja1)
    local jiterator_N67050 : i64 = (jm_iterator_0 (deref jiterable_N67050))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N67050)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N67050))
            local l_util : i64 = (TestableTimeTypeUtil__new_1 (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertTrue_2__hZS (jm_isNight_0 (deref l_util)) (jr_concat (jr_str "Expected night for hour=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_isNight_returnsTrue_for_hours_greater_than_18_0 i64 -> i64
fn TimeTypeTest__m_isNight_returnsTrue_for_hours_greater_than_18_0 (this)
    returning i64
    let this = (jI this)
    local jiterable_N67272 : i64 = (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 19:i64) (jr_aput ja1 1:i64 20:i64) (jr_aput ja1 2:i64 21:i64) (jr_aput ja1 3:i64 22:i64) (jr_aput ja1 4:i64 23:i64) ja1)
    local jiterator_N67272 : i64 = (jm_iterator_0 (deref jiterable_N67272))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N67272)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N67272))
            local l_util : i64 = (TestableTimeTypeUtil__new_1 (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertTrue_2__hZS (jm_isNight_0 (deref l_util)) (jr_concat (jr_str "Expected night for hour=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_isNight_returnsFalse_for_boundary_hours_6_and_18_0 i64 -> i64
fn TimeTypeTest__m_isNight_returnsFalse_for_boundary_hours_6_and_18_0 (this)
    returning i64
    let this = (jI this)
    local jiterable_N67490 : i64 = (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 6:i64) (jr_aput ja1 1:i64 18:i64) ja1)
    local jiterator_N67490 : i64 = (jm_iterator_0 (deref jiterable_N67490))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N67490)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N67490))
            local l_util : i64 = (TestableTimeTypeUtil__new_1 (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertFalse_2__hZS (jm_isNight_0 (deref l_util)) (jr_concat (jr_str "Expected day for boundary hour=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_getNightOrDay_returns_expected_label_0 i64 -> i64
fn TimeTypeTest__m_getNightOrDay_returns_expected_label_0 (this)
    returning i64
    let this = (jI this)
    local l_nightUtil : i64 = (TestableTimeTypeUtil__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jgetf_NIGHT (deref l_nightUtil)) (jm_getNightOrDay_0 (deref l_nightUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dayUtil : i64 = (TestableTimeTypeUtil__new_1 12:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jgetf_DAY (deref l_dayUtil)) (jm_getNightOrDay_0 (deref l_dayUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_getHourOfDay_long_converts_epoch_to_local_hour_0 i64 -> i64
fn TimeTypeTest__m_getHourOfDay_long_converts_epoch_to_local_hour_0 (this)
    returning i64
    let this = (jI this)
    local l_util : i64 = (TimeTypeUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local jiterable_N67978 : i64 = (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 0:i64) (jr_aput ja1 1:i64 6:i64) (jr_aput ja1 2:i64 12:i64) (jr_aput ja1 3:i64 18:i64) (jr_aput ja1 4:i64 23:i64) ja1)
    local jiterator_N67978 : i64 = (jm_iterator_0 (deref jiterable_N67978))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N67978)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N67978))
            local l_millis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertEquals_3__hIUS (deref l_h) (jm_getHourOfDay_1__hL (deref l_util) (deref l_millis)) (jr_concat (jr_str "Hour mismatch for h=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_isNight_long_expected_ranges_0 i64 -> i64
fn TimeTypeTest__m_isNight_long_expected_ranges_0 (this)
    returning i64
    let this = (jI this)
    local l_util : i64 = (TimeTypeUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local jiterable_N68254 : i64 = (do (let ja1 = (jr_newArray 11:i64)) (jr_aput ja1 0:i64 0:i64) (jr_aput ja1 1:i64 1:i64) (jr_aput ja1 2:i64 2:i64) (jr_aput ja1 3:i64 3:i64) (jr_aput ja1 4:i64 4:i64) (jr_aput ja1 5:i64 5:i64) (jr_aput ja1 6:i64 19:i64) (jr_aput ja1 7:i64 20:i64) (jr_aput ja1 8:i64 21:i64) (jr_aput ja1 9:i64 22:i64) (jr_aput ja1 10:i64 23:i64) ja1)
    local jiterator_N68254 : i64 = (jm_iterator_0 (deref jiterable_N68254))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N68254)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N68254))
            local l_millis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertTrue_2__hZS (jm_isNight_1__hL (deref l_util) (deref l_millis)) (jr_concat (jr_str "Expected night for hour=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local jiterable_N68470 : i64 = (do (let ja2 = (jr_newArray 4:i64)) (jr_aput ja2 0:i64 6:i64) (jr_aput ja2 1:i64 7:i64) (jr_aput ja2 2:i64 12:i64) (jr_aput ja2 3:i64 18:i64) ja2)
    local jiterator_N68470 : i64 = (jm_iterator_0 (deref jiterable_N68470))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N68470)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N68470))
            local l_millis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertFalse_2__hZS (jm_isNight_1__hL (deref l_util) (deref l_millis)) (jr_concat (jr_str "Expected day for hour=") (jr_strOfLong (deref l_h))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_getNightOrDay_long_consistency_0 i64 -> i64
fn TimeTypeTest__m_getNightOrDay_long_consistency_0 (this)
    returning i64
    let this = (jI this)
    local l_util : i64 = (TimeTypeUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nightMillis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dayMillis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI 12:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jgetf_NIGHT (deref l_util)) (jm_getNightOrDay_1__hL (deref l_util) (deref l_nightMillis)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jgetf_DAY (deref l_util)) (jm_getNightOrDay_1__hL (deref l_util) (deref l_dayMillis)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_boundaries_day_for_long_based_api_0 i64 -> i64
fn TimeTypeTest__m_boundaries_day_for_long_based_api_0 (this)
    returning i64
    let this = (jI this)
    local l_util : i64 = (TimeTypeUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local jiterable_N69042 : i64 = (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 6:i64) (jr_aput ja1 1:i64 18:i64) ja1)
    local jiterator_N69042 : i64 = (jm_iterator_0 (deref jiterable_N69042))
    loop ()
        if (((deref jexc) == 0:i64) and ((jm_hasNext_0 (deref jiterator_N69042)) != 0:i64))
            local l_h : i64 = (jm_next_0 (deref jiterator_N69042))
            local l_millis : i64 = (TimeTypeTest__s_millisForHourLocal_1__hI (deref l_h))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertFalse_1__hZ (jm_isNight_1__hL (deref l_util) (deref l_millis)))
            if ((deref jexc) != 0:i64)
                break;
            (Assertions__s_assertEquals_2__hSS (jgetf_DAY (deref l_util)) (jm_getNightOrDay_1__hL (deref l_util) (deref l_millis)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_constants_accessible_and_stable_0 i64 -> i64
fn TimeTypeTest__m_constants_accessible_and_stable_0 (this)
    returning i64
    let this = (jI this)
    local l_util : i64 = (TimeTypeUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jr_str "Night") (jgetf_NIGHT (deref l_util)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertEquals_2__hSS (jr_str "Day") (jgetf_DAY (deref l_util)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeTypeTest__m_getInstance_returns_same_singleton_0 i64 -> i64
fn TimeTypeTest__m_getInstance_returns_same_singleton_0 (this)
    returning i64
    let this = (jI this)
    local l_a : i64 = (TimeTypeUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_b : i64 = (TimeTypeUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertSame_2__hOO__xTimeTypeUtil_TimeTypeUtil (deref l_a) (deref l_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestableTimeTypeUtil extends TimeTypeUtil
# jfield TestableTimeTypeUtil hour
# jouter TestableTimeTypeUtil TimeTypeTest
global TestableTimeTypeUtil__sinit = 0:i64
# jsig TestableTimeTypeUtil__clinit -> i64
fn TestableTimeTypeUtil__clinit ()
    returning i64
    if ((deref TestableTimeTypeUtil__sinit) != 0:i64)
        return 0:i64
    TestableTimeTypeUtil__sinit = 1:i64
    (TimeTypeUtil__clinit)
    return 0:i64
# jsig TestableTimeTypeUtil__initFields i64 -> i64
fn TestableTimeTypeUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestableTimeTypeUtil__init_1 i64 i64 -> i64
fn TestableTimeTypeUtil__init_1 (this p_hour)
    returning i64
    let this = (jI this)
    let p_hour = (jI p_hour)
    local l_hour : i64 = p_hour
    (TimeTypeUtil__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestableTimeTypeUtil__initFields this)
    (TestableTimeTypeUtil__uset_hour this (deref l_hour))
    return 0:i64
# jsig TestableTimeTypeUtil__new_1 i64 -> i64
fn TestableTimeTypeUtil__new_1 (p_hour)
    returning i64
    let p_hour = (jI p_hour)
    (TestableTimeTypeUtil__clinit)
    local this : i64 = (jnew (deref jcid_TestableTimeTypeUtil) (deref jsize_TestableTimeTypeUtil))
    (TestableTimeTypeUtil__init_1 (deref this) p_hour)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestableTimeTypeUtil__m_getHourOfDay_0 i64 -> i64
fn TestableTimeTypeUtil__m_getHourOfDay_0 (this)
    returning i64
    let this = (jI this)
    return (TestableTimeTypeUtil__uget_hour this)


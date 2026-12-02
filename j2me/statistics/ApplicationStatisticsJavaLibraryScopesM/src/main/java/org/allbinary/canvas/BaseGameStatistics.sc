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
# jclass BaseGameStatistics extends Object
# jfield BaseGameStatistics timeDelayHelper updateDelayHelper totalRefreshes totalFrames gameTickTimeDelayHelper DEFAULT_SCALE_FACTOR NOT EMPTY_STRING STRING_ARRAY SPACE_CHAR PLUS_CHAR X_CHAR CHAR_ARRAY primitiveLongSingleton
global BaseGameStatistics__sinit = 0:i64
# jsig BaseGameStatistics__clinit -> i64
fn BaseGameStatistics__clinit ()
    returning i64
    if ((deref BaseGameStatistics__sinit) != 0:i64)
        return 0:i64
    BaseGameStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseGameStatistics__initFields i64 -> i64
fn BaseGameStatistics__initFields (this)
    returning i64
    let this = (jI this)
    (BaseGameStatistics__uset_timeDelayHelper this (TimeDelayHelper__new_1 (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_updateDelayHelper this (TimeDelayHelper__new_1 2000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_DEFAULT_SCALE_FACTOR this (jgetf_DEFAULT_SCALE_FACTOR (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_NOT this (jr_str "Not enough Time to Calculate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_STRING_ARRAY this (do (let ja1 = (jr_newArray 10:i64)) (jr_aput ja1 0:i64 (jr_str " Total Time: ")) (jr_aput ja1 1:i64 (BaseGameStatistics__uget_EMPTY_STRING this)) (jr_aput ja1 2:i64 (jr_str " Total Frames: ")) (jr_aput ja1 3:i64 (BaseGameStatistics__uget_EMPTY_STRING this)) (jr_aput ja1 4:i64 (jr_str " Frames/10 Sec: ")) (jr_aput ja1 5:i64 (BaseGameStatistics__uget_EMPTY_STRING this)) (jr_aput ja1 6:i64 (jr_str " Total Paints: ")) (jr_aput ja1 7:i64 (BaseGameStatistics__uget_EMPTY_STRING this)) (jr_aput ja1 8:i64 (jr_str " Paints/10 Sec: ")) (jr_aput ja1 9:i64 (BaseGameStatistics__uget_EMPTY_STRING this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_SPACE_CHAR this 32:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_PLUS_CHAR this 43:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_X_CHAR this 88:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_CHAR_ARRAY this (do (let ja6 = (jr_newArray 4:i64)) (jr_aput ja6 0:i64 (do (let ja2 = (jr_newArray 14:i64)) (jr_aput ja2 0:i64 70:i64) (jr_aput ja2 1:i64 114:i64) (jr_aput ja2 2:i64 97:i64) (jr_aput ja2 3:i64 109:i64) (jr_aput ja2 4:i64 101:i64) (jr_aput ja2 5:i64 115:i64) (jr_aput ja2 6:i64 47:i64) (jr_aput ja2 7:i64 49:i64) (jr_aput ja2 8:i64 48:i64) (jr_aput ja2 9:i64 32:i64) (jr_aput ja2 10:i64 83:i64) (jr_aput ja2 11:i64 101:i64) (jr_aput ja2 12:i64 99:i64) (jr_aput ja2 13:i64 58:i64) ja2)) (jr_aput ja6 1:i64 (do (let ja3 = (jr_newArray 2:i64)) (jr_aput ja3 0:i64 88:i64) (jr_aput ja3 1:i64 88:i64) ja3)) (jr_aput ja6 2:i64 (do (let ja4 = (jr_newArray 14:i64)) (jr_aput ja4 0:i64 80:i64) (jr_aput ja4 1:i64 97:i64) (jr_aput ja4 2:i64 105:i64) (jr_aput ja4 3:i64 110:i64) (jr_aput ja4 4:i64 116:i64) (jr_aput ja4 5:i64 115:i64) (jr_aput ja4 6:i64 47:i64) (jr_aput ja4 7:i64 49:i64) (jr_aput ja4 8:i64 48:i64) (jr_aput ja4 9:i64 32:i64) (jr_aput ja4 10:i64 83:i64) (jr_aput ja4 11:i64 101:i64) (jr_aput ja4 12:i64 99:i64) (jr_aput ja4 13:i64 58:i64) ja4)) (jr_aput ja6 3:i64 (do (let ja5 = (jr_newArray 2:i64)) (jr_aput ja5 0:i64 88:i64) (jr_aput ja5 1:i64 88:i64) ja5)) ja6))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_primitiveLongSingleton this (PrimitiveLongSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameStatistics__init_0 i64 -> i64
fn BaseGameStatistics__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__initFields this)
    return 0:i64
# jsig BaseGameStatistics__new_0 -> i64
fn BaseGameStatistics__new_0 ()
    returning i64
    (BaseGameStatistics__clinit)
    local this : i64 = (jnew (deref jcid_BaseGameStatistics) (deref jsize_BaseGameStatistics))
    (BaseGameStatistics__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseGameStatistics__m_init_0 i64 -> i64
fn BaseGameStatistics__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTimeTNT_0 (BaseGameStatistics__uget_timeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameStatistics__uset_totalRefreshes this 0:i64)
    (BaseGameStatistics__uset_totalFrames this 0:i64)
    return 0:i64
# jsig BaseGameStatistics__m_add_1__pS i64 i64 -> i64
fn BaseGameStatistics__m_add_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    return 0:i64
# jsig BaseGameStatistics__m_process_0 i64 -> i64
fn BaseGameStatistics__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseGameStatistics__m_nextFrame_0 i64 -> i64
fn BaseGameStatistics__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameStatistics__uset_totalFrames this (jladd (BaseGameStatistics__uget_totalFrames this) 1:i64))
    return 0:i64
# jsig BaseGameStatistics__m_nextRefresh_0 i64 -> i64
fn BaseGameStatistics__m_nextRefresh_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameStatistics__uset_totalRefreshes this (jladd (BaseGameStatistics__uget_totalRefreshes this) 1:i64))
    return 0:i64
# jsig BaseGameStatistics__m_getRefreshRate_0 i64 -> i64
fn BaseGameStatistics__m_getRefreshRate_0 (this)
    returning i64
    let this = (jI this)
    local l_elapsed : i64 = (jm_getElapsed_1__hL (BaseGameStatistics__uget_timeDelayHelper this) (jgetf_startTime (BaseGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_elapsed) > 1:i64)))
        local l_time : i64 = (jr_i16 (jldiv (BaseGameStatistics__uget_totalRefreshes this) (jlshr (deref l_elapsed) (BaseGameStatistics__uget_DEFAULT_SCALE_FACTOR this))))
        return (deref l_time)
    else
        return 0:i64
# jsig BaseGameStatistics__m_getTimeDelayHelper_0 i64 -> i64
fn BaseGameStatistics__m_getTimeDelayHelper_0 (this)
    returning i64
    let this = (jI this)
    return (BaseGameStatistics__uget_timeDelayHelper this)
# jsig BaseGameStatistics__m_to2DCharArray_0 i64 -> i64
fn BaseGameStatistics__m_to2DCharArray_0 (this)
    returning i64
    let this = (jI this)
    local l_totalTime : i64 = (jm_getElapsed_1__hL (BaseGameStatistics__uget_timeDelayHelper this) (jgetf_startTime (BaseGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_totalTime = (jlshr (deref l_totalTime) (BaseGameStatistics__uget_DEFAULT_SCALE_FACTOR this))
    if (jt (jb ((jt (jb ((deref l_totalTime) > 0:i64))) and (jt (jm_isTime_1__hL (BaseGameStatistics__uget_updateDelayHelper this) (jgetf_startTime (BaseGameStatistics__uget_gameTickTimeDelayHelper this)))))))
        local l_framesPerSec : i64 = (ji (jldiv (BaseGameStatistics__uget_totalFrames this) (deref l_totalTime)))
        if (jt (jb ((deref l_framesPerSec) < 10:i64)))
            (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 0:i64 (BaseGameStatistics__uget_SPACE_CHAR this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 1:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (deref l_framesPerSec)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_framesPerSec) < 100:i64)))
                local l_tens : i64 = (jidiv (deref l_framesPerSec) 10:i64)
                local l_removeTens : i64 = (ji ((deref l_tens) * 10:i64))
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 0:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (deref l_tens)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 1:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (ji ((deref l_framesPerSec) - (deref l_removeTens)))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 0:i64 (BaseGameStatistics__uget_PLUS_CHAR this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 1:i64) 1:i64 (BaseGameStatistics__uget_PLUS_CHAR this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        local l_refreshesPerSec : i64 = (ji (jldiv (BaseGameStatistics__uget_totalRefreshes this) (deref l_totalTime)))
        if (jt (jb ((deref l_refreshesPerSec) < 10:i64)))
            (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 0:i64 (BaseGameStatistics__uget_X_CHAR this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 1:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (deref l_refreshesPerSec)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_refreshesPerSec) < 100:i64)))
                local l_tens : i64 = (jidiv (deref l_refreshesPerSec) 10:i64)
                local l_removeTens : i64 = (ji ((deref l_tens) * 10:i64))
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 0:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (jidiv (deref l_refreshesPerSec) 10:i64)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 1:i64 (jr_aget (jgetf_NUMBER_CHAR_ARRAY (BaseGameStatistics__uget_primitiveLongSingleton this)) (ji ((deref l_refreshesPerSec) - (deref l_removeTens)))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 0:i64 (BaseGameStatistics__uget_PLUS_CHAR this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (jr_aget (BaseGameStatistics__uget_CHAR_ARRAY this) 3:i64) 1:i64 (BaseGameStatistics__uget_PLUS_CHAR this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (BaseGameStatistics__uget_CHAR_ARRAY this)
# jsig BaseGameStatistics__m_toStringArray_0 i64 -> i64
fn BaseGameStatistics__m_toStringArray_0 (this)
    returning i64
    let this = (jI this)
    local l_totalTime : i64 = (jm_getElapsed_1__hL (BaseGameStatistics__uget_timeDelayHelper this) (jgetf_startTime (BaseGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_totalTime = (jldiv (deref l_totalTime) 10000:i64)
    if (jt (jb ((deref l_totalTime) > 0:i64)))
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 1:i64 (jr_strOfLong (deref l_totalTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 3:i64 (jr_strOfLong (BaseGameStatistics__uget_totalFrames this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 5:i64 (jr_strOfLong (jldiv (BaseGameStatistics__uget_totalFrames this) (deref l_totalTime))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 7:i64 (jr_strOfLong (BaseGameStatistics__uget_totalRefreshes this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 9:i64 (jr_strOfLong (jldiv (BaseGameStatistics__uget_totalRefreshes this) (deref l_totalTime))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_string : i64 = (BaseGameStatistics__uget_EMPTY_STRING this)
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 1:i64 (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 3:i64 (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 5:i64 (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 7:i64 (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (BaseGameStatistics__uget_STRING_ARRAY this) 9:i64 (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BaseGameStatistics__uget_STRING_ARRAY this)
# jsig BaseGameStatistics__m_toStringAt_1__pL i64 i64 -> i64
fn BaseGameStatistics__m_toStringAt_1__pL (this p_totalTime)
    returning i64
    let this = (jI this)
    let p_totalTime = (jI p_totalTime)
    local l_totalTime : i64 = p_totalTime
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_aget (BaseGameStatistics__uget_STRING_ARRAY this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_totalTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_aget (BaseGameStatistics__uget_STRING_ARRAY this) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (BaseGameStatistics__uget_totalFrames this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_aget (BaseGameStatistics__uget_STRING_ARRAY this) 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (jldiv (BaseGameStatistics__uget_totalFrames this) (deref l_totalTime)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((BaseGameStatistics__uget_totalRefreshes this) > 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_aget (BaseGameStatistics__uget_STRING_ARRAY this) 6:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendlong_1__hL (deref l_stringBuffer) (BaseGameStatistics__uget_totalRefreshes this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_aget (BaseGameStatistics__uget_STRING_ARRAY this) 8:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendlong_1__hL (deref l_stringBuffer) (jldiv (BaseGameStatistics__uget_totalRefreshes this) (deref l_totalTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BaseGameStatistics__m_toString_0 i64 -> i64
fn BaseGameStatistics__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_totalTime : i64 = (jm_getElapsed_1__hL (BaseGameStatistics__uget_timeDelayHelper this) (jgetf_startTime (BaseGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_totalTime = (jldiv (deref l_totalTime) 1000:i64)
    if (jt (jb ((deref l_totalTime) > 0:i64)))
        return (jm_toStringAt_1__hL this (deref l_totalTime))
    else
        return (BaseGameStatistics__uget_NOT this)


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
# jclass AndroidGameStatistics extends BaseGameStatistics
# jfield AndroidGameStatistics view totalOnDraws ANDROID_STRING_ARRAY TOTAL_ONDRAWS ONDRAWS_RATE
global AndroidGameStatistics__sinit = 0:i64
# jsig AndroidGameStatistics__clinit -> i64
fn AndroidGameStatistics__clinit ()
    returning i64
    if ((deref AndroidGameStatistics__sinit) != 0:i64)
        return 0:i64
    AndroidGameStatistics__sinit = 1:i64
    (BaseGameStatistics__clinit)
    return 0:i64
# jsig AndroidGameStatistics__initFields i64 -> i64
fn AndroidGameStatistics__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidGameStatistics__uset_view this (BaseViewWrapper__sget_NULL_VIEW_WRAPPER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__uset_ANDROID_STRING_ARRAY this (jr_newArray 14:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__uset_TOTAL_ONDRAWS this (jr_str " Total onDraws: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__uset_ONDRAWS_RATE this (jr_str " onDraws(/10) Sec: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidGameStatistics__init_0 i64 -> i64
fn AndroidGameStatistics__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameStatistics__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66951 : bool = true
    loop ()
        if (not (deref jfirst_N66951))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66951 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this))))))
            break;
        (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) (deref l_index) (jgetf_EMPTY_STRING (deref l_stringUtil)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidGameStatistics__new_0 -> i64
fn AndroidGameStatistics__new_0 ()
    returning i64
    (AndroidGameStatistics__clinit)
    local this : i64 = (jnew (deref jcid_AndroidGameStatistics) (deref jsize_AndroidGameStatistics))
    (AndroidGameStatistics__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidGameStatistics__m_initView_1__pO__xView i64 i64 -> i64
fn AndroidGameStatistics__m_initView_1__pO__xView (this p_view)
    returning i64
    let this = (jI this)
    let p_view = (jI p_view)
    local l_view : i64 = p_view
    (BaseGameStatistics__m_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__uset_view this (ViewWrapper__new_1 (deref l_view)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameStatistics__uset_totalOnDraws this 0:i64)
    return 0:i64
# jsig AndroidGameStatistics__m_process_0 i64 -> i64
fn AndroidGameStatistics__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_postInvalidate_0 (AndroidGameStatistics__uget_view this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidGameStatistics__m_nextOnDraw_0 i64 -> i64
fn AndroidGameStatistics__m_nextOnDraw_0 (this)
    returning i64
    let this = (jI this)
    (AndroidGameStatistics__uset_totalOnDraws this (jladd (AndroidGameStatistics__uget_totalOnDraws this) 1:i64))
    return 0:i64
# jsig AndroidGameStatistics__m_toStringArray_0 i64 -> i64
fn AndroidGameStatistics__m_toStringArray_0 (this)
    returning i64
    let this = (jI this)
    local l_stringArray : i64 = (BaseGameStatistics__m_toStringArray_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67467 : bool = true
    loop ()
        if (not (deref jfirst_N67467))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67467 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_stringArray))))))
            break;
        (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) (deref l_index) (jr_aget (deref l_stringArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalTime : i64 = (jm_getElapsed_1__hL (jm_getTimeDelayHelper_0 this) (jgetf_startTime (AndroidGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_totalTime = (jldiv (deref l_totalTime) 10000:i64)
    (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) 10:i64 (AndroidGameStatistics__uget_TOTAL_ONDRAWS this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) 11:i64 (jr_strOfLong (AndroidGameStatistics__uget_totalOnDraws this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) 12:i64 (AndroidGameStatistics__uget_ONDRAWS_RATE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this) 13:i64 (jr_strOfLong (jldiv (AndroidGameStatistics__uget_totalOnDraws this) (deref l_totalTime))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidGameStatistics__uget_ANDROID_STRING_ARRAY this)
# jsig AndroidGameStatistics__m_toString_0 i64 -> i64
fn AndroidGameStatistics__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_totalTime : i64 = (jm_getElapsed_1__hL (jm_getTimeDelayHelper_0 this) (jgetf_startTime (AndroidGameStatistics__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_totalTime = (jldiv (deref l_totalTime) 1000:i64)
    if (jt (jb ((deref l_totalTime) > 0:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (BaseGameStatistics__m_toStringAt_1__hL this (deref l_totalTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((AndroidGameStatistics__uget_totalOnDraws this) > 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (AndroidGameStatistics__uget_TOTAL_ONDRAWS this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_strOfLong (AndroidGameStatistics__uget_totalOnDraws this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (AndroidGameStatistics__uget_ONDRAWS_RATE this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_drawsOverTime : i64 = (jr_strOfLong (jldiv (AndroidGameStatistics__uget_totalOnDraws this) (deref l_totalTime)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_drawsOverTime))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (AndroidGameStatistics__uget_NOT this)


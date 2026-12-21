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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapCellHistory extends Object implements UpdateMyFontInterface
# jfield GeographicMapCellHistory logUtil booleanFactory list visitedList MISSED_INFO animation myFontProcessor totalVisited halfWidth fontHeight RED
global GeographicMapCellHistory__sinit = 0:i64
global GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY = 0:i64
# jsig GeographicMapCellHistory__sget_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY -> i64
fn GeographicMapCellHistory__sget_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY ()
    returning i64
    (GeographicMapCellHistory__clinit)
    return (deref GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY)
# jsig GeographicMapCellHistory__sset_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY i64 -> i64
fn GeographicMapCellHistory__sset_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellHistory__clinit)
    GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY = v
    return v
# jsig GeographicMapCellHistory__clinit -> i64
fn GeographicMapCellHistory__clinit ()
    returning i64
    if ((deref GeographicMapCellHistory__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellHistory__sinit = 1:i64
    (Object__clinit)
    GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY = (jr_newArray 0:i64)
    return 0:i64
# jsig GeographicMapCellHistory__initFields i64 -> i64
fn GeographicMapCellHistory__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellHistory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_booleanFactory this (BooleanFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_MISSED_INFO this (jr_str "Missed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_animation this (TextAnimation__new_2 (GeographicMapCellHistory__uget_MISSED_INFO this) (AnimationBehavior__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_halfWidth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_RED this (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__init_0 i64 -> i64
fn GeographicMapCellHistory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__initFields this)
    (GeographicMapCellHistory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_visitedList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__new_0 -> i64
fn GeographicMapCellHistory__new_0 ()
    returning i64
    (GeographicMapCellHistory__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellHistory) (deref jsize_GeographicMapCellHistory))
    (GeographicMapCellHistory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellHistory__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn GeographicMapCellHistory__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__m_getTotalVisited_0 i64 -> i64
fn GeographicMapCellHistory__m_getTotalVisited_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellHistory__uget_totalVisited this)
# jsig GeographicMapCellHistory__m_getTotalNotVisited_0 i64 -> i64
fn GeographicMapCellHistory__m_getTotalNotVisited_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getSize_0 this) - (GeographicMapCellHistory__uget_totalVisited this)))
# jsig GeographicMapCellHistory__m_getSize_0 i64 -> i64
fn GeographicMapCellHistory__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (GeographicMapCellHistory__uget_list this))
# jsig GeographicMapCellHistory__m_trackAll_1__pO__xBasicArrayList i64 i64 -> i64
fn GeographicMapCellHistory__m_trackAll_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_ensureCapacity_1__hI (GeographicMapCellHistory__uget_list this) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_ensureCapacity_1__hI (GeographicMapCellHistory__uget_visitedList this) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74055 : bool = true
    loop ()
        if (not (deref jfirst_N74055))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74055 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_geographicMapCellPosition = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_track_1__hO__xGeographicMapCellPosition this (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__m_track_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellHistory__m_track_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    if (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (GeographicMapCellHistory__uget_list this) (deref l_geographicMapCellPosition))))
        (jm_add_1__hO__xGeographicMapCellPosition (GeographicMapCellHistory__uget_list this) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (GeographicMapCellHistory__uget_visitedList this) (jgetf_FALSE (GeographicMapCellHistory__uget_booleanFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeographicMapCellHistory__m_getTracked_0 i64 -> i64
fn GeographicMapCellHistory__m_getTracked_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellHistory__uget_list this)
# jsig GeographicMapCellHistory__m_getVisited_0 i64 -> i64
fn GeographicMapCellHistory__m_getVisited_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellHistory__uget_visitedList this)
# jsig GeographicMapCellHistory__m_getAfterIfNotLast_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellHistory__m_getAfterIfNotLast_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_localList : i64 = (GeographicMapCellHistory__uget_list this)
    local l_index : i64 = (jm_indexOf_1__hO__xGeographicMapCellPosition (deref l_localList) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_localList)) > (ji ((deref l_index) + 1:i64)))))
        return (jm_get_1__hI (deref l_localList) (ji ((deref l_index) + 1:i64)))
    return (deref l_geographicMapCellPosition)
# jsig GeographicMapCellHistory__m_getFirstUnvisited_0 i64 -> i64
fn GeographicMapCellHistory__m_getFirstUnvisited_0 (this)
    returning i64
    let this = (jI this)
    local l_localList : i64 = (GeographicMapCellHistory__uget_list this)
    local l_localVisitedList : i64 = (GeographicMapCellHistory__uget_visitedList this)
    local l_size : i64 = (jm_size_0 (deref l_localVisitedList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74966 : bool = true
    loop ()
        if (not (deref jfirst_N74966))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74966 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_value = (jm_get_1__hI (GeographicMapCellHistory__uget_visitedList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_value) == (jgetf_FALSE (GeographicMapCellHistory__uget_booleanFactory this)))))
            return (jm_get_1__hI (deref l_localList) (deref l_index))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_1__hI (deref l_localList) 0:i64)
# jsig GeographicMapCellHistory__m_getFirstUnvisitedIndex_0 i64 -> i64
fn GeographicMapCellHistory__m_getFirstUnvisitedIndex_0 (this)
    returning i64
    let this = (jI this)
    local l_localVisitedList : i64 = (GeographicMapCellHistory__uget_visitedList this)
    local l_size : i64 = (jm_size_0 (deref l_localVisitedList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75358 : bool = true
    loop ()
        if (not (deref jfirst_N75358))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75358 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_value = (jm_get_1__hI (GeographicMapCellHistory__uget_visitedList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_value) == (jgetf_FALSE (GeographicMapCellHistory__uget_booleanFactory this)))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__m_getInPathButNotTracked_1__pO__xBasicArrayList i64 i64 -> i64
fn GeographicMapCellHistory__m_getInPathButNotTracked_1__pO__xBasicArrayList (this p_pathList)
    returning i64
    let this = (jI this)
    let p_pathList = (jI p_pathList)
    local l_pathList : i64 = p_pathList
    local l_inPathButNotTrackedList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_localList : i64 = (GeographicMapCellHistory__uget_list this)
    local l_size : i64 = (jm_size_0 (deref l_pathList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75744 : bool = true
    loop ()
        if (not (deref jfirst_N75744))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75744 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_geographicMapCellPosition = (jm_get_1__hI (deref l_pathList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_localList) (deref l_geographicMapCellPosition))))
            (jm_add_1__hO__xGeographicMapCellPosition (deref l_inPathButNotTrackedList) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_inPathButNotTrackedList)
# jsig GeographicMapCellHistory__m_isVisited_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellHistory__m_isVisited_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_index : i64 = (jm_indexOf_1__hO__xGeographicMapCellPosition (GeographicMapCellHistory__uget_list this) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) != -1:i64)))
        local l_value : i64 = (jm_get_1__hI (GeographicMapCellHistory__uget_visitedList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_value) == (jgetf_TRUE (GeographicMapCellHistory__uget_booleanFactory this)))))
            return 1:i64
        _;
    else
        _;
    return 0:i64
# jsig GeographicMapCellHistory__m_visit_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellHistory__m_visit_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_index : i64 = (jm_indexOf_1__hO__xGeographicMapCellPosition (GeographicMapCellHistory__uget_list this) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = 0:i64
    if (jt (jb ((deref l_index) != -1:i64)))
        l_value = (jm_get_1__hI (GeographicMapCellHistory__uget_visitedList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_TRUE : i64 = (jgetf_TRUE (GeographicMapCellHistory__uget_booleanFactory this))
        if (jt (jb ((deref l_value) != (deref l_TRUE))))
            (jm_set_2__hIO__xint_Boolean (GeographicMapCellHistory__uget_visitedList this) (deref l_index) (deref l_TRUE))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (GeographicMapCellHistory__uset_totalVisited this (ji ((GeographicMapCellHistory__uget_totalVisited this) + 1:i64)))
            return 1:i64
        _;
    else
        _;
    return 0:i64
# jsig GeographicMapCellHistory__m_isAllVisited_0 i64 -> i64
fn GeographicMapCellHistory__m_isAllVisited_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((GeographicMapCellHistory__uget_totalVisited this) == (ji ((jm_getSize_0 this) - 1:i64)))))
        return 1:i64
    else
        return 0:i64
# jsig GeographicMapCellHistory__m_isAllVisited2_0 i64 -> i64
fn GeographicMapCellHistory__m_isAllVisited2_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((GeographicMapCellHistory__uget_totalVisited this) == (jm_getSize_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig GeographicMapCellHistory__m_isPortionVisited_1__pO__xBasicDecimal i64 i64 -> i64
fn GeographicMapCellHistory__m_isPortionVisited_1__pO__xBasicDecimal (this p_basicDecimal)
    returning i64
    let this = (jI this)
    let p_basicDecimal = (jI p_basicDecimal)
    local l_basicDecimal : i64 = p_basicDecimal
    local l_size : i64 = (jm_getSize_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberRequired : i64 = (jidiv (jishl (deref l_size) (jm_getScaledFactor_0 (deref l_basicDecimal))) (ji (jm_getUnscaled_0 (deref l_basicDecimal))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberNotVisited : i64 = (ji ((ji ((jm_getSize_0 this) - 1:i64)) - (GeographicMapCellHistory__uget_totalVisited this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((deref l_size) - (deref l_numberNotVisited))) > (deref l_numberRequired))))
        return 1:i64
    else
        return 0:i64
# jsig GeographicMapCellHistory__m_reset_0 i64 -> i64
fn GeographicMapCellHistory__m_reset_0 (this)
    returning i64
    let this = (jI this)
    local l_localVisitedList : i64 = (GeographicMapCellHistory__uget_visitedList this)
    local l_localFalseBoolean : i64 = (jgetf_FALSE (GeographicMapCellHistory__uget_booleanFactory this))
    local l_size : i64 = (jm_size_0 (deref l_localVisitedList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N77356 : bool = true
    loop ()
        if (not (deref jfirst_N77356))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N77356 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_set_2__hIO__xint_Boolean (deref l_localVisitedList) (deref l_index) (deref l_localFalseBoolean))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_totalVisited this 0:i64)
    return 0:i64
# jsig GeographicMapCellHistory__m_paintNotVisitedRelativeToPoint_3__pOOO__xGraphics_AllBinaryTiledLayer_GPoint i64 i64 i64 i64 -> i64
fn GeographicMapCellHistory__m_paintNotVisitedRelativeToPoint_3__pOOO__xGraphics_AllBinaryTiledLayer_GPoint (this p_graphics p_tiledLayer p_point)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_point = (jI p_point)
    local l_graphics : i64 = p_graphics
    local l_tiledLayer : i64 = p_tiledLayer
    local l_point : i64 = p_point
    local l_x : i64 = (ji ((jm_getX_0 (deref l_point)) - (jm_getXP_0 (deref l_tiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (ji ((jm_getY_0 (deref l_point)) - (jm_getYP_0 (deref l_tiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((GeographicMapCellHistory__uget_halfWidth this) == 0:i64)))
        (GeographicMapCellHistory__uset_halfWidth this (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (GeographicMapCellHistory__uget_MISSED_INFO this)) 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_height : i64 = (ji (2:i64 * (GeographicMapCellHistory__uget_fontHeight this)))
    (jm_paintXY_3__hOII__xGraphics_int_int (GeographicMapCellHistory__uget_animation this) (deref l_graphics) (ji ((deref l_x) + (GeographicMapCellHistory__uget_halfWidth this))) (ji ((deref l_y) + (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__m_paintNotVisited_2__pOO__xGraphics_BasicGeographicMap i64 i64 i64 -> i64
fn GeographicMapCellHistory__m_paintNotVisited_2__pOO__xGraphics_BasicGeographicMap (this p_graphics p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_graphics : i64 = p_graphics
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    loop ()
        (jm_process_1__hO__xGraphics (GeographicMapCellHistory__uget_myFontProcessor this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setColor_1__hI (deref l_graphics) (GeographicMapCellHistory__uget_RED this))
        if ((deref jexc) != 0:i64)
            break;
        local l_localVisitedList : i64 = (GeographicMapCellHistory__uget_visitedList this)
        local l_size : i64 = (jm_size_0 (deref l_localVisitedList))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = 0:i64
        local l_isCellVisitedBoolean : i64 = 0:i64
        local l_index : i64 = (deref l_size)
        local jfirst_N78302 : bool = true
        loop ()
            jfirst_N78302 = false
            if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
                break;
            l_geographicMapCellPosition = (jm_get_1__hI (GeographicMapCellHistory__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_isCellVisitedBoolean = (jm_get_1__hI (deref l_localVisitedList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_booleanValue_0 (deref l_isCellVisitedBoolean))))
                (jm_paintNotVisitedRelativeToPoint_3__hOUU this (deref l_graphics) (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)) (jm_getPoint_0 (deref l_geographicMapCellPosition)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GeographicMapCellHistory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "paintNotVisited") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistory__m_init_0 i64 -> i64
fn GeographicMapCellHistory__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (GeographicMapCellHistory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GeographicMapCellHistory__uget_visitedList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistory__uset_totalVisited this 0:i64)
    return 0:i64


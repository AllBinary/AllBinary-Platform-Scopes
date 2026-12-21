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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonsMappingPaintable extends Paintable
# jfield TouchButtonsMappingPaintable logUtil foregroundColor paintableTable touchButtonLocationHelper
global TouchButtonsMappingPaintable__sinit = 0:i64
# jsig TouchButtonsMappingPaintable__clinit -> i64
fn TouchButtonsMappingPaintable__clinit ()
    returning i64
    if ((deref TouchButtonsMappingPaintable__sinit) != 0:i64)
        return 0:i64
    TouchButtonsMappingPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig TouchButtonsMappingPaintable__initFields i64 -> i64
fn TouchButtonsMappingPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonsMappingPaintable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsMappingPaintable__uset_paintableTable this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsMappingPaintable__uset_touchButtonLocationHelper this (TouchButtonLocationHelper__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsMappingPaintable__init_1 i64 i64 -> i64
fn TouchButtonsMappingPaintable__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsMappingPaintable__initFields this)
    (TouchButtonsMappingPaintable__uset_foregroundColor this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsMappingPaintable__new_1 i64 -> i64
fn TouchButtonsMappingPaintable__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (TouchButtonsMappingPaintable__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsMappingPaintable) (deref jsize_TouchButtonsMappingPaintable))
    (TouchButtonsMappingPaintable__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsMappingPaintable__m_init_0 i64 -> i64
fn TouchButtonsMappingPaintable__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (TouchButtonsMappingPaintable__uset_paintableTable this (jm_createPaintableTable_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (TouchButtonsMappingPaintable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "updateRectangle") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsMappingPaintable__m_createPaintableTable_0 i64 -> i64
fn TouchButtonsMappingPaintable__m_createPaintableTable_0 (this)
    returning i64
    let this = (jI this)
    local l_totalColumns : i64 = (jm_getTotalColumns_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalRows : i64 = (jm_getTotalRows_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_paintableTable : i64 = (jr_newArray2 (deref l_totalColumns) (deref l_totalRows))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPositionFactory : i64 = (CellPositionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_totalColumns) - 1:i64))
    local jfirst_N70404 : bool = true
    loop ()
        if (not (deref jfirst_N70404))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70404 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rowIndex : i64 = (ji ((deref l_totalRows) - 1:i64))
        local jfirst_N70412 : bool = true
        loop ()
            if (not (deref jfirst_N70412))
                l_rowIndex = (ji ((deref l_rowIndex) - 1:i64))
                _;
            jfirst_N70412 = false
            if (not (jt (jb ((deref l_rowIndex) >= 0:i64))))
                break;
            (jr_aset (jr_aget (TouchButtonsMappingPaintable__uget_paintableTable this) (deref l_index)) (deref l_rowIndex) (TouchButton__s_createButton_6__hUUUUII (jgetf_NONE (BasicTouchInputFactory__s_getInstance_0)) (TouchButtonBlankResource__s_getInstance_0) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (deref l_index) (deref l_rowIndex)) (jm_getColumnsRemainderHalf_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this)) (jm_getRowsRemainderHalf_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_paintableTable)
# jsig TouchButtonsMappingPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TouchButtonsMappingPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_totalColumns : i64 = (jm_getTotalColumns_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalRows : i64 = (jm_getTotalRows_0 (TouchButtonsMappingPaintable__uget_touchButtonLocationHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_totalColumns) - 1:i64))
    local jfirst_N70909 : bool = true
    loop ()
        if (not (deref jfirst_N70909))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70909 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rowIndex : i64 = (ji ((deref l_totalRows) - 1:i64))
        local jfirst_N70917 : bool = true
        loop ()
            if (not (deref jfirst_N70917))
                l_rowIndex = (ji ((deref l_rowIndex) - 1:i64))
                _;
            jfirst_N70917 = false
            if (not (jt (jb ((deref l_rowIndex) >= 0:i64))))
                break;
            (jm_paint_1__hO__xGraphics (jr_aget (jr_aget (TouchButtonsMappingPaintable__uget_paintableTable this) (deref l_index)) (deref l_rowIndex)) (deref l_graphics))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


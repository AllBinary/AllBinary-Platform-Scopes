#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalResourceInfoHudPaintable extends WaypointInfoHudPaintable
# jfield GeologicalResourceInfoHudPaintable keyvalueDrawString fontHeight
global GeologicalResourceInfoHudPaintable__sinit = 0:i64
global GeologicalResourceInfoHudPaintable__sv_RESOURCES = 0:i64
# jsig GeologicalResourceInfoHudPaintable__sget_RESOURCES -> i64
fn GeologicalResourceInfoHudPaintable__sget_RESOURCES ()
    returning i64
    (GeologicalResourceInfoHudPaintable__clinit)
    return (deref GeologicalResourceInfoHudPaintable__sv_RESOURCES)
# jsig GeologicalResourceInfoHudPaintable__sset_RESOURCES i64 -> i64
fn GeologicalResourceInfoHudPaintable__sset_RESOURCES (v)
    returning i64
    let v = (jI v)
    (GeologicalResourceInfoHudPaintable__clinit)
    GeologicalResourceInfoHudPaintable__sv_RESOURCES = v
    return v
# jsig GeologicalResourceInfoHudPaintable__clinit -> i64
fn GeologicalResourceInfoHudPaintable__clinit ()
    returning i64
    if ((deref GeologicalResourceInfoHudPaintable__sinit) != 0:i64)
        return 0:i64
    GeologicalResourceInfoHudPaintable__sinit = 1:i64
    (WaypointInfoHudPaintable__clinit)
    GeologicalResourceInfoHudPaintable__sv_RESOURCES = (jr_str "Resources: ")
    return 0:i64
# jsig GeologicalResourceInfoHudPaintable__initFields i64 -> i64
fn GeologicalResourceInfoHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (GeologicalResourceInfoHudPaintable__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResourceInfoHudPaintable__init_0 i64 -> i64
fn GeologicalResourceInfoHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (WaypointInfoHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeologicalResourceInfoHudPaintable__initFields this)
    (GeologicalResourceInfoHudPaintable__uset_keyvalueDrawString this (KeyValueDrawCharArray__new_2 (GeologicalResourceInfoHudPaintable__sget_RESOURCES) (GeologicalResourceInfoHudPaintable__uget_textX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResourceInfoHudPaintable__new_0 -> i64
fn GeologicalResourceInfoHudPaintable__new_0 ()
    returning i64
    (GeologicalResourceInfoHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalResourceInfoHudPaintable) (deref jsize_GeologicalResourceInfoHudPaintable))
    (GeologicalResourceInfoHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalResourceInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn GeologicalResourceInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (WaypointInfoHudPaintable__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeologicalResourceInfoHudPaintable__uset_fontHeight this (ji (2:i64 * (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResourceInfoHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn GeologicalResourceInfoHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    (WaypointInfoHudPaintable__m_updateSelectionInfo_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsLayer : i64 = (GeologicalResourceInfoHudPaintable__uget_rtsLayerP this)
    local l_list : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (jgetf_geographicMapCellPositionAreaBase (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N77144 : bool = true
    loop ()
        jfirst_N77144 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_geographicMapCellPosition : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_total = (ji ((deref l_total) + (jm_getTotal_0 (jm_getGeologicalResource_0 (deref l_geographicMapCellPosition)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hUI (GeologicalResourceInfoHudPaintable__uget_keyvalueDrawString this) (jm_getCharArray_1__hI (jm_getPrimitiveLongUtil_0 this) (deref l_total)) (jm_getCurrentTotalDigits_0 (jm_getPrimitiveLongUtil_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResourceInfoHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GeologicalResourceInfoHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (WaypointInfoHudPaintable__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_2__hOU (GeologicalResourceInfoHudPaintable__uget_keyvalueDrawString this) (deref l_graphics) (ji ((GeologicalResourceInfoHudPaintable__uget_y this) + (GeologicalResourceInfoHudPaintable__uget_fontHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


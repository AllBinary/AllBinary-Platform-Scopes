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
# jpackage org.allbinary.game.layer.building
# jclass BuildingInfoHudPaintable extends SelectionHudPaintable
# jfield BuildingInfoHudPaintable logUtil HEALTH productivityHud efficiencyHud healthHud maxHealthHud rtsLayer currentHealth
global BuildingInfoHudPaintable__sinit = 0:i64
global BuildingInfoHudPaintable__sv_instance = 0:i64
# jsig BuildingInfoHudPaintable__sget_instance -> i64
fn BuildingInfoHudPaintable__sget_instance ()
    returning i64
    (BuildingInfoHudPaintable__clinit)
    return (deref BuildingInfoHudPaintable__sv_instance)
# jsig BuildingInfoHudPaintable__sset_instance i64 -> i64
fn BuildingInfoHudPaintable__sset_instance (v)
    returning i64
    let v = (jI v)
    (BuildingInfoHudPaintable__clinit)
    BuildingInfoHudPaintable__sv_instance = v
    return v
# jsig BuildingInfoHudPaintable__clinit -> i64
fn BuildingInfoHudPaintable__clinit ()
    returning i64
    if ((deref BuildingInfoHudPaintable__sinit) != 0:i64)
        return 0:i64
    BuildingInfoHudPaintable__sinit = 1:i64
    (SelectionHudPaintable__clinit)
    BuildingInfoHudPaintable__sv_instance = (BuildingInfoHudPaintable__new_0)
    return 0:i64
# jsig BuildingInfoHudPaintable__initFields i64 -> i64
fn BuildingInfoHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingInfoHudPaintable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_HEALTH this (jr_str "Health:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_rtsLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_currentHealth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingInfoHudPaintable__s_getInstance_0 -> i64
fn BuildingInfoHudPaintable__s_getInstance_0 ()
    returning i64
    (BuildingInfoHudPaintable__clinit)
    return (BuildingInfoHudPaintable__sget_instance)
# jsig BuildingInfoHudPaintable__init_0 i64 -> i64
fn BuildingInfoHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__initFields this)
    local l_numberStringHudFactory : i64 = (NumberStringHudFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_productivityHud : i64 = (jgetf_NULL_NUMBER_STRING_HUD (deref l_numberStringHudFactory))
    local l_efficiencyHud : i64 = (jgetf_NULL_NUMBER_STRING_HUD (deref l_numberStringHudFactory))
    local l_healthHud : i64 = (jgetf_NULL_NUMBER_STRING_HUD (deref l_numberStringHudFactory))
    local l_maxHealthHud : i64 = (jgetf_NULL_NUMBER_STRING_HUD (deref l_numberStringHudFactory))
    loop ()
        local l_basicHudFactory : i64 = (BasicHudFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_basicColor : i64 = (jm_getBasicColorP_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_textX : i64 = (BuildingInfoHudPaintable__uget_textX this)
        local l_y : i64 = (BuildingInfoHudPaintable__uget_y this)
        l_productivityHud = (BuildingNumberHud__new_9 (jr_str "Productivity:") 999:i64 (deref l_basicHudFactory) (deref l_basicColor) (deref l_textX) (deref l_y) 1:i64 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_efficiencyHud = (BuildingNumberHud__new_9 (jr_str "Efficiency:") 999:i64 (deref l_basicHudFactory) (deref l_basicColor) (deref l_textX) (deref l_y) 2:i64 0:i64 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_healthHud = (BuildingNumberHud__new_9 (BuildingInfoHudPaintable__uget_HEALTH this) 99999:i64 (deref l_basicHudFactory) (deref l_basicColor) (deref l_textX) (deref l_y) 3:i64 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_maxHealthHud = (BuildingNumberHud__new_9 (jr_str "/ ") 99999:i64 (deref l_basicHudFactory) (deref l_basicColor) (deref l_textX) (deref l_y) 3:i64 (ji ((jm_length_0 (BuildingInfoHudPaintable__uget_HEALTH this)) + 1:i64)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (BuildingInfoHudPaintable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_productivityHud this (deref l_productivityHud))
    (BuildingInfoHudPaintable__uset_efficiencyHud this (deref l_efficiencyHud))
    (BuildingInfoHudPaintable__uset_healthHud this (deref l_healthHud))
    (BuildingInfoHudPaintable__uset_maxHealthHud this (deref l_maxHealthHud))
    return 0:i64
# jsig BuildingInfoHudPaintable__new_0 -> i64
fn BuildingInfoHudPaintable__new_0 ()
    returning i64
    (BuildingInfoHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_BuildingInfoHudPaintable) (deref jsize_BuildingInfoHudPaintable))
    (BuildingInfoHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn BuildingInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalLength : i64 = (ji ((jm_length_0 (BuildingInfoHudPaintable__uget_HEALTH this)) + (jm_getTotalDigits_1__hI (MathUtil__s_getInstance_0) (BuildingInfoHudPaintable__uget_currentHealth this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hU (BuildingInfoHudPaintable__uget_maxHealthHud this) (ji ((BuildingInfoHudPaintable__uget_textX this) + (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) (deref l_totalLength)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingInfoHudPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn BuildingInfoHudPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (SelectionHudPaintable__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (BuildingInfoHudPaintable__uget_productivityHud this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (BuildingInfoHudPaintable__uget_efficiencyHud this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (BuildingInfoHudPaintable__uget_healthHud this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (BuildingInfoHudPaintable__uget_maxHealthHud this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingInfoHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BuildingInfoHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_1__hO__xGraphics (BuildingInfoHudPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (BuildingInfoHudPaintable__uget_productivityHud this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (BuildingInfoHudPaintable__uget_efficiencyHud this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (BuildingInfoHudPaintable__uget_healthHud this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (BuildingInfoHudPaintable__uget_maxHealthHud this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOUU (jm_getAnimationInterface_0 this) (deref l_graphics) (BuildingInfoHudPaintable__uget_imageX this) (BuildingInfoHudPaintable__uget_y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingInfoHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn BuildingInfoHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_buildingLayer : i64 = (BuildingInfoHudPaintable__uget_rtsLayer this)
    (jm_setName_1__hS this (jm_getName_0 (deref l_buildingLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hU this (jm_getVerticleBuildAnimationInterface_0 (deref l_buildingLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_1__hI (BuildingInfoHudPaintable__uget_productivityHud this) (jm_getProductivity_0 (deref l_buildingLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_1__hI (BuildingInfoHudPaintable__uget_efficiencyHud this) (jidiv (jm_getEfficiency_0 (deref l_buildingLayer)) 100:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_currentHealth this (jm_getHealth_0 (jm_getHealthInterface_0 (deref l_buildingLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_1__hI (BuildingInfoHudPaintable__uget_healthHud this) (BuildingInfoHudPaintable__uget_currentHealth this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingInfoHudPaintable__uset_myFontProcessor this (BuildingInfoHudPaintable__uget_updateMyFontProcessor this))
    (jm_set_1__hI (BuildingInfoHudPaintable__uget_maxHealthHud this) (jm_getMaxHealth_0 (jm_getHealthInterface_0 (deref l_buildingLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingInfoHudPaintable__m_setRtsLayer_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn BuildingInfoHudPaintable__m_setRtsLayer_1__pO__xPathFindingLayerInterface (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (BuildingInfoHudPaintable__uset_rtsLayer this (deref l_rtsLayer))
    return 0:i64
# jclass BuildingNumberHud extends NumberStringHud
# jfield BuildingNumberHud baseTextX baseY row prefixLength positionBeforeMeasurement
# jouter BuildingNumberHud BuildingInfoHudPaintable
global BuildingNumberHud__sinit = 0:i64
# jsig BuildingNumberHud__clinit -> i64
fn BuildingNumberHud__clinit ()
    returning i64
    if ((deref BuildingNumberHud__sinit) != 0:i64)
        return 0:i64
    BuildingNumberHud__sinit = 1:i64
    (NumberStringHud__clinit)
    return 0:i64
# jsig BuildingNumberHud__initFields i64 -> i64
fn BuildingNumberHud__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BuildingNumberHud__init_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BuildingNumberHud__init_9 (this p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_maximum = (jI p_maximum)
    let p_basicHudFactory = (jI p_basicHudFactory)
    let p_basicColor = (jI p_basicColor)
    let p_baseTextX = (jI p_baseTextX)
    let p_baseY = (jI p_baseY)
    let p_row = (jI p_row)
    let p_prefixLength = (jI p_prefixLength)
    let p_positionBeforeMeasurement = (jI p_positionBeforeMeasurement)
    local l_label : i64 = p_label
    local l_maximum : i64 = p_maximum
    local l_basicHudFactory : i64 = p_basicHudFactory
    local l_basicColor : i64 = p_basicColor
    local l_baseTextX : i64 = p_baseTextX
    local l_baseY : i64 = p_baseY
    local l_row : i64 = p_row
    local l_prefixLength : i64 = p_prefixLength
    local l_positionBeforeMeasurement : i64 = p_positionBeforeMeasurement
    (NumberStringHud__init_6 this (deref l_label) (deref l_maximum) (jgetf_ABSOLUTE (deref l_basicHudFactory)) (jgetf_HORIZONTAL (deref l_basicHudFactory)) 0:i64 (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingNumberHud__initFields this)
    (BuildingNumberHud__uset_baseTextX this (deref l_baseTextX))
    (BuildingNumberHud__uset_baseY this (deref l_baseY))
    (BuildingNumberHud__uset_row this (deref l_row))
    (BuildingNumberHud__uset_prefixLength this (deref l_prefixLength))
    (BuildingNumberHud__uset_positionBeforeMeasurement this (deref l_positionBeforeMeasurement))
    return 0:i64
# jsig BuildingNumberHud__new_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BuildingNumberHud__new_9 (p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement)
    returning i64
    let p_label = (jI p_label)
    let p_maximum = (jI p_maximum)
    let p_basicHudFactory = (jI p_basicHudFactory)
    let p_basicColor = (jI p_basicColor)
    let p_baseTextX = (jI p_baseTextX)
    let p_baseY = (jI p_baseY)
    let p_row = (jI p_row)
    let p_prefixLength = (jI p_prefixLength)
    let p_positionBeforeMeasurement = (jI p_positionBeforeMeasurement)
    (BuildingNumberHud__clinit)
    local this : i64 = (jnew (deref jcid_BuildingNumberHud) (deref jsize_BuildingNumberHud))
    (BuildingNumberHud__init_9 (deref this) p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingNumberHud__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn BuildingNumberHud__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jnot (BuildingNumberHud__uget_positionBeforeMeasurement this)))
        (NumberStringHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingNumberHud__uset_updateMaxWidth this (ji ((BuildingNumberHud__uget_baseTextX this) + (ji ((BuildingNumberHud__uget_prefixLength this) * (jm_getHeight_0 (deref l_font)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingNumberHud__uset_updateMaxHeight this (ji ((BuildingNumberHud__uget_baseY this) + (ji ((BuildingNumberHud__uget_row this) * (jm_getHeight_0 (deref l_font)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (BuildingNumberHud__uget_positionBeforeMeasurement this))
        (NumberStringHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


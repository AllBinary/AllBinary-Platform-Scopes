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
# jpackage org.allbinary.game.ag.layer.hud.basic.level
# jclass LevelHudWidget extends BasicHud implements PaintableInterface
# jfield LevelHudWidget level maxlevel levelString levelNumberCharArray levelNumberTotalDigits offset primitiveLongUtil
global LevelHudWidget__sinit = 0:i64
# jsig LevelHudWidget__clinit -> i64
fn LevelHudWidget__clinit ()
    returning i64
    if ((deref LevelHudWidget__sinit) != 0:i64)
        return 0:i64
    LevelHudWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig LevelHudWidget__initFields i64 -> i64
fn LevelHudWidget__initFields (this)
    returning i64
    let this = (jI this)
    (LevelHudWidget__uset_levelNumberCharArray this (jgetf_NULL_CHAR_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__s_createHud_3__pIII i64 i64 i64 -> i64
fn LevelHudWidget__s_createHud_3__pIII (p_maxlevel p_location p_direction)
    returning i64
    let p_maxlevel = (jI p_maxlevel)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (LevelHudWidget__clinit)
    local l_maxlevel : i64 = p_maxlevel
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    return (LevelHudWidget__new_3 (deref l_maxlevel) (deref l_location) (deref l_direction))
# jsig LevelHudWidget__init_3 i64 i64 i64 i64 -> i64
fn LevelHudWidget__init_3 (this p_maxlevel p_location p_direction)
    returning i64
    let this = (jI this)
    let p_maxlevel = (jI p_maxlevel)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    local l_maxlevel : i64 = p_maxlevel
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (jgetf_GREY (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__initFields this)
    (LevelHudWidget__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI 1000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_LEVEL : i64 = (jr_str "Lv ")
    (LevelHudWidget__uset_levelString this (jm_toCharArray_0 (deref l_LEVEL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__uset_maxlevel this (deref l_maxlevel))
    (LevelHudWidget__uset_level this (deref l_maxlevel))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__uset_updateMaxHeight this 14:i64)
    return 0:i64
# jsig LevelHudWidget__new_3 i64 i64 i64 -> i64
fn LevelHudWidget__new_3 (p_maxlevel p_location p_direction)
    returning i64
    let p_maxlevel = (jI p_maxlevel)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (LevelHudWidget__clinit)
    local this : i64 = (jnew (deref jcid_LevelHudWidget) (deref jsize_LevelHudWidget))
    (LevelHudWidget__init_3 (deref this) p_maxlevel p_location p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LevelHudWidget__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn LevelHudWidget__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__uset_updateMaxWidth this (ji ((jm_getSize_0 (deref l_font)) * 4:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__uset_offset this (ji ((jm_charsWidth_3__hAII (deref l_font) (LevelHudWidget__uget_levelString this) 0:i64 (jr_alen (LevelHudWidget__uget_levelString this))) + (jm_getSize_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_update_0 i64 -> i64
fn LevelHudWidget__m_update_0 (this)
    returning i64
    let this = (jI this)
    (LevelHudWidget__uset_levelNumberCharArray this (jm_getCharArray_1__hI (LevelHudWidget__uget_primitiveLongUtil this) (LevelHudWidget__uget_level this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LevelHudWidget__uset_levelNumberTotalDigits this (jm_getCurrentTotalDigits_0 (LevelHudWidget__uget_primitiveLongUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_setLevel_1__pI i64 i64 -> i64
fn LevelHudWidget__m_setLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (LevelHudWidget__uset_level this (deref l_level))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_nextLevel_0 i64 -> i64
fn LevelHudWidget__m_nextLevel_0 (this)
    returning i64
    let this = (jI this)
    (LevelHudWidget__uset_level this (ji ((LevelHudWidget__uget_level this) + 1:i64)))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_previousLevel_0 i64 -> i64
fn LevelHudWidget__m_previousLevel_0 (this)
    returning i64
    let this = (jI this)
    (LevelHudWidget__uset_level this (ji ((LevelHudWidget__uget_level this) - 1:i64)))
    if (jt (jb ((LevelHudWidget__uget_level this) < 0:i64)))
        (LevelHudWidget__uset_level this 0:i64)
        _;
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_isComplete_0 i64 -> i64
fn LevelHudWidget__m_isComplete_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((LevelHudWidget__uget_level this) <= (LevelHudWidget__uget_maxlevel this))))
        return 0:i64
    else
        return 1:i64
# jsig LevelHudWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn LevelHudWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintDX_8__hOAIIAIII this (deref l_graphics) (LevelHudWidget__uget_levelString this) 0:i64 (jr_alen (LevelHudWidget__uget_levelString this)) (LevelHudWidget__uget_levelNumberCharArray this) 0:i64 (LevelHudWidget__uget_levelNumberTotalDigits this) (LevelHudWidget__uget_offset this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelHudWidget__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn LevelHudWidget__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64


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
# jclass TouchButton extends Paintable
# jfield TouchButton logUtil commonStrings touchButtonInput animationInterface hintAnimationInterface rawRectangle xBorder yBorder rectangleP cellPositionP animationX animationY hintAnimationY
global TouchButton__sinit = 0:i64
# jsig TouchButton__clinit -> i64
fn TouchButton__clinit ()
    returning i64
    if ((deref TouchButton__sinit) != 0:i64)
        return 0:i64
    TouchButton__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig TouchButton__initFields i64 -> i64
fn TouchButton__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButton__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButton__uset_rectangleP this (RectangleFactory__sget_SINGLETON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButton__s_createButton_6__pOOOOII i64 i64 i64 i64 i64 i64 -> i64
fn TouchButton__s_createButton_6__pOOOOII (p_touchButtonInput p_touchButtonResource p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    returning i64
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_touchButtonResource = (jI p_touchButtonResource)
    let p_rawRectangle = (jI p_rawRectangle)
    let p_cellPosition = (jI p_cellPosition)
    let p_xBorder = (jI p_xBorder)
    let p_yBorder = (jI p_yBorder)
    (TouchButton__clinit)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_touchButtonResource : i64 = p_touchButtonResource
    local l_rawRectangle : i64 = p_rawRectangle
    local l_cellPosition : i64 = p_cellPosition
    local l_xBorder : i64 = p_xBorder
    local l_yBorder : i64 = p_yBorder
    return (TouchButton__new_7 (deref l_touchButtonInput) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (deref l_touchButtonResource))) 0:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_HINT (deref l_touchButtonResource))) 0:i64) (deref l_rawRectangle) (deref l_cellPosition) (deref l_xBorder) (deref l_yBorder))
# jsig TouchButton__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TouchButton__init_7 (this p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_animationInterface = (jI p_animationInterface)
    let p_hintAnimationInterface = (jI p_hintAnimationInterface)
    let p_rawRectangle = (jI p_rawRectangle)
    let p_cellPosition = (jI p_cellPosition)
    let p_xBorder = (jI p_xBorder)
    let p_yBorder = (jI p_yBorder)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_animationInterface : i64 = p_animationInterface
    local l_hintAnimationInterface : i64 = p_hintAnimationInterface
    local l_rawRectangle : i64 = p_rawRectangle
    local l_cellPosition : i64 = p_cellPosition
    local l_xBorder : i64 = p_xBorder
    local l_yBorder : i64 = p_yBorder
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButton__initFields this)
    (TouchButton__uset_touchButtonInput this (deref l_touchButtonInput))
    (TouchButton__uset_animationInterface this (deref l_animationInterface))
    (TouchButton__uset_hintAnimationInterface this (deref l_hintAnimationInterface))
    (TouchButton__uset_rawRectangle this (deref l_rawRectangle))
    (TouchButton__uset_cellPositionP this (deref l_cellPosition))
    (TouchButton__uset_xBorder this (deref l_xBorder))
    (TouchButton__uset_yBorder this (deref l_yBorder))
    (jm_updateRectangle_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (TouchButton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Created: ")) (jm_toString_0 this))) this (jgetf_CONSTRUCTOR (TouchButton__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButton__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TouchButton__new_7 (p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    returning i64
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_animationInterface = (jI p_animationInterface)
    let p_hintAnimationInterface = (jI p_hintAnimationInterface)
    let p_rawRectangle = (jI p_rawRectangle)
    let p_cellPosition = (jI p_cellPosition)
    let p_xBorder = (jI p_xBorder)
    let p_yBorder = (jI p_yBorder)
    (TouchButton__clinit)
    local this : i64 = (jnew (deref jcid_TouchButton) (deref jsize_TouchButton))
    (TouchButton__init_7 (deref this) p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButton__m_paintHint_1__pO__xGraphics i64 i64 -> i64
fn TouchButton__m_paintHint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOII__xGraphics_int_int (TouchButton__uget_hintAnimationInterface this) (deref l_graphics) (TouchButton__uget_animationX this) (TouchButton__uget_hintAnimationY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButton__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TouchButton__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOII__xGraphics_int_int (TouchButton__uget_animationInterface this) (deref l_graphics) (TouchButton__uget_animationX this) (TouchButton__uget_animationY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButton__m_updateRectangle_0 i64 -> i64
fn TouchButton__m_updateRectangle_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (ji ((jm_getWidth_0 (TouchButton__uget_rawRectangle this)) * (jm_getColumn_0 (TouchButton__uget_cellPositionP this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji ((jm_getHeight_0 (TouchButton__uget_rawRectangle this)) * (jm_getRow_0 (TouchButton__uget_cellPositionP this))))
        if ((deref jexc) != 0:i64)
            break;
        (TouchButton__uset_rectangleP this (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) (ji ((deref l_x) + (TouchButton__uget_xBorder this))) (ji ((deref l_y) + (TouchButton__uget_yBorder this)))) (jm_getWidth_0 (TouchButton__uget_rawRectangle this)) (jm_getHeight_0 (TouchButton__uget_rawRectangle this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_point : i64 = (jm_getPoint_0 (TouchButton__uget_rectangleP this))
        if ((deref jexc) != 0:i64)
            break;
        (TouchButton__uset_animationX this (jm_getX_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            break;
        (TouchButton__uset_animationY this (jm_getY_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            break;
        (TouchButton__uset_hintAnimationY this (ji ((TouchButton__uget_animationY this) - 32:i64)))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (TouchButton__uget_logUtil this) (jgetf_EXCEPTION (TouchButton__uget_commonStrings this)) this (jr_str "updateRectangle") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButton__m_getCellPosition_0 i64 -> i64
fn TouchButton__m_getCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButton__uget_cellPositionP this)
# jsig TouchButton__m_getRectangle_0 i64 -> i64
fn TouchButton__m_getRectangle_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButton__uget_rectangleP this)
# jsig TouchButton__m_getTouchButtonInput_0 i64 -> i64
fn TouchButton__m_getTouchButtonInput_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButton__uget_touchButtonInput this)
# jsig TouchButton__m_toString_0 i64 -> i64
fn TouchButton__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "TouchButton: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (jm_getRectangle_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " CellPosition: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (TouchButton__uget_cellPositionP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " xBorder: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButton__uget_xBorder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " yBorder: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButton__uget_yBorder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


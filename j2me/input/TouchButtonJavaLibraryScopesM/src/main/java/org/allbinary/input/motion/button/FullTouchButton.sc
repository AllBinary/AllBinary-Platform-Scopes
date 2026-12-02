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
# jclass FullTouchButton extends TouchButton
global FullTouchButton__sinit = 0:i64
# jsig FullTouchButton__clinit -> i64
fn FullTouchButton__clinit ()
    returning i64
    if ((deref FullTouchButton__sinit) != 0:i64)
        return 0:i64
    FullTouchButton__sinit = 1:i64
    (TouchButton__clinit)
    return 0:i64
# jsig FullTouchButton__initFields i64 -> i64
fn FullTouchButton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FullTouchButton__s_createButton_6__pOOOOII i64 i64 i64 i64 i64 i64 -> i64
fn FullTouchButton__s_createButton_6__pOOOOII (p_touchButtonInput p_touchButtonResource p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    returning i64
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_touchButtonResource = (jI p_touchButtonResource)
    let p_rawRectangle = (jI p_rawRectangle)
    let p_cellPosition = (jI p_cellPosition)
    let p_xBorder = (jI p_xBorder)
    let p_yBorder = (jI p_yBorder)
    (FullTouchButton__clinit)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_touchButtonResource : i64 = p_touchButtonResource
    local l_rawRectangle : i64 = p_rawRectangle
    local l_cellPosition : i64 = p_cellPosition
    local l_xBorder : i64 = p_xBorder
    local l_yBorder : i64 = p_yBorder
    return (FullTouchButton__new_7 (deref l_touchButtonInput) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (deref l_touchButtonResource))) 0:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_HINT (deref l_touchButtonResource))) 0:i64) (deref l_rawRectangle) (deref l_cellPosition) (deref l_xBorder) (deref l_yBorder))
# jsig FullTouchButton__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn FullTouchButton__init_7 (this p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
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
    (TouchButton__init_7 this (deref l_touchButtonInput) (deref l_animationInterface) (deref l_hintAnimationInterface) (deref l_rawRectangle) (deref l_cellPosition) (deref l_xBorder) (deref l_yBorder))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullTouchButton__initFields this)
    return 0:i64
# jsig FullTouchButton__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn FullTouchButton__new_7 (p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    returning i64
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_animationInterface = (jI p_animationInterface)
    let p_hintAnimationInterface = (jI p_hintAnimationInterface)
    let p_rawRectangle = (jI p_rawRectangle)
    let p_cellPosition = (jI p_cellPosition)
    let p_xBorder = (jI p_xBorder)
    let p_yBorder = (jI p_yBorder)
    (FullTouchButton__clinit)
    local this : i64 = (jnew (deref jcid_FullTouchButton) (deref jsize_FullTouchButton))
    (FullTouchButton__init_7 (deref this) p_touchButtonInput p_animationInterface p_hintAnimationInterface p_rawRectangle p_cellPosition p_xBorder p_yBorder)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FullTouchButton__m_updateRectangle_0 i64 -> i64
fn FullTouchButton__m_updateRectangle_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (ji ((jm_getWidth_0 (FullTouchButton__uget_rawRectangle this)) * (jm_getColumn_0 (FullTouchButton__uget_cellPositionP this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji ((jm_getHeight_0 (FullTouchButton__uget_rawRectangle this)) * (jm_getRow_0 (FullTouchButton__uget_cellPositionP this))))
        if ((deref jexc) != 0:i64)
            break;
        (FullTouchButton__uset_rectangleP this (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) (deref l_x) (deref l_y)) (ji ((jm_getWidth_0 (FullTouchButton__uget_rawRectangle this)) + (ji (2:i64 * (FullTouchButton__uget_xBorder this))))) (ji ((jm_getHeight_0 (FullTouchButton__uget_rawRectangle this)) + (ji (2:i64 * (FullTouchButton__uget_yBorder this)))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_point : i64 = (jm_getPoint_0 (FullTouchButton__uget_rectangleP this))
        if ((deref jexc) != 0:i64)
            break;
        (FullTouchButton__uset_animationX this (ji ((jm_getX_0 (deref l_point)) + (FullTouchButton__uget_xBorder this))))
        if ((deref jexc) != 0:i64)
            break;
        (FullTouchButton__uset_animationY this (ji ((jm_getY_0 (deref l_point)) + (FullTouchButton__uget_yBorder this))))
        if ((deref jexc) != 0:i64)
            break;
        (FullTouchButton__uset_hintAnimationY this (jishr (ji ((FullTouchButton__uget_animationY this) - (jm_getHeight_0 (FullTouchButton__uget_rectangleP this)))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FullTouchButton__uget_logUtil this) (jgetf_EXCEPTION (FullTouchButton__uget_commonStrings this)) this (jr_str "updateRectangle") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.graphics.j2me.workarea.tools
# jclass SelectionTool extends Object implements GraphicItemInterface
# jfield SelectionTool logUtil commonStrings canvasJPanel active controlIdDown rectColor startPoint endPoint
global SelectionTool__sinit = 0:i64
global SelectionTool__sv_NAME = 0:i64
# jsig SelectionTool__sget_NAME -> i64
fn SelectionTool__sget_NAME ()
    returning i64
    (SelectionTool__clinit)
    return (deref SelectionTool__sv_NAME)
# jsig SelectionTool__sset_NAME i64 -> i64
fn SelectionTool__sset_NAME (v)
    returning i64
    let v = (jI v)
    (SelectionTool__clinit)
    SelectionTool__sv_NAME = v
    return v
# jsig SelectionTool__clinit -> i64
fn SelectionTool__clinit ()
    returning i64
    if ((deref SelectionTool__sinit) != 0:i64)
        return 0:i64
    SelectionTool__sinit = 1:i64
    (Object__clinit)
    SelectionTool__sv_NAME = (jr_str "Selection Tool")
    return 0:i64
# jsig SelectionTool__initFields i64 -> i64
fn SelectionTool__initFields (this)
    returning i64
    let this = (jI this)
    (SelectionTool__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_active this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_rectColor this (Color__new_1 (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_startPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_endPoint this (SelectionTool__uget_startPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionTool__init_1 i64 i64 -> i64
fn SelectionTool__init_1 (this p_canvasJPanel)
    returning i64
    let this = (jI this)
    let p_canvasJPanel = (jI p_canvasJPanel)
    local l_canvasJPanel : i64 = p_canvasJPanel
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__initFields this)
    (SelectionTool__uset_canvasJPanel this (deref l_canvasJPanel))
    return 0:i64
# jsig SelectionTool__new_1 i64 -> i64
fn SelectionTool__new_1 (p_canvasJPanel)
    returning i64
    let p_canvasJPanel = (jI p_canvasJPanel)
    (SelectionTool__clinit)
    local this : i64 = (jnew (deref jcid_SelectionTool) (deref jsize_SelectionTool))
    (SelectionTool__init_1 (deref this) p_canvasJPanel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectionTool__m_setColor_1__pO__xColor i64 i64 -> i64
fn SelectionTool__m_setColor_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    return 0:i64
# jsig SelectionTool__m_getTreeNode_0 i64 -> i64
fn SelectionTool__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionTool__m_getPointsInterface_0 i64 -> i64
fn SelectionTool__m_getPointsInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionTool__m_setPointsInterface_1__pO__xPoints i64 i64 -> i64
fn SelectionTool__m_setPointsInterface_1__pO__xPoints (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    return 0:i64
# jsig SelectionTool__m_isValid_0 i64 -> i64
fn SelectionTool__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig SelectionTool__m_isActive_0 i64 -> i64
fn SelectionTool__m_isActive_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionTool__uget_active this)
# jsig SelectionTool__m_deactivate_0 i64 -> i64
fn SelectionTool__m_deactivate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionTool__m_activate_0 i64 -> i64
fn SelectionTool__m_activate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionTool__m_setFulcrumPoint_1__pO__xGPoint i64 i64 -> i64
fn SelectionTool__m_setFulcrumPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    return 0:i64
# jsig SelectionTool__m_translate_2__pII i64 i64 i64 -> i64
fn SelectionTool__m_translate_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig SelectionTool__m_setRotate_1__pD i64 i64 -> i64
fn SelectionTool__m_setRotate_1__pD (this p_theta)
    returning i64
    let this = (jI this)
    let p_theta = (jI p_theta)
    local l_theta : i64 = p_theta
    return 0:i64
# jsig SelectionTool__m_addRotate_1__pD i64 i64 -> i64
fn SelectionTool__m_addRotate_1__pD (this p_theta)
    returning i64
    let this = (jI this)
    let p_theta = (jI p_theta)
    local l_theta : i64 = p_theta
    return 0:i64
# jsig SelectionTool__m_setAngle_1__pD i64 i64 -> i64
fn SelectionTool__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    return 0:i64
# jsig SelectionTool__m_addAngle_1__pD i64 i64 -> i64
fn SelectionTool__m_addAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    return 0:i64
# jsig SelectionTool__m_getAngle_0 i64 -> i64
fn SelectionTool__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (jd 0.0:f64)
# jsig SelectionTool__m_makeSelection_0 i64 -> i64
fn SelectionTool__m_makeSelection_0 (this)
    returning i64
    let this = (jI this)
    local l_xRect : i64 = (jm_getXRect_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xRect2 : i64 = (ji ((jr_iabs (ji ((jm_getX_0 (SelectionTool__uget_endPoint this)) - (jm_getX_0 (SelectionTool__uget_startPoint this))))) + (deref l_xRect)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yRect : i64 = (jm_getYRect_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yRect2 : i64 = (ji ((jr_iabs (ji ((jm_getY_0 (SelectionTool__uget_endPoint this)) - (jm_getY_0 (SelectionTool__uget_startPoint this))))) + (deref l_yRect)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_getGraphicItemHashMap_0 (SelectionTool__uget_canvasJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N78300 : bool = true
    loop ()
        if (not (deref jfirst_N78300))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78300 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (deref l_hashMap) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getName_0 (deref l_item)) == (LinesGraphicItem__s_getStaticName_0))))
            if (jt (RectangleCollisionPointUtil__s_allPointsInsideCell_7__hIIIIUII (deref l_xRect) (deref l_yRect) (deref l_xRect2) (deref l_yRect2) (jm_getPoints_0 (jm_getPointsInterface_0 (deref l_item))) (jm_getXPixelsPerWorkAreaPixel_0 (SelectionTool__uget_canvasJPanel this)) (jm_getYPixelsPerWorkAreaPixel_0 (SelectionTool__uget_canvasJPanel this))))
                (jm_setColor_1__hU (deref l_item) (Color__sget_YELLOW))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_activate_0 (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jnot (SelectionTool__uget_controlIdDown this)))
                    (jm_setColor_1__hU (deref l_item) (Color__sget_WHITE))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_deactivate_0 (deref l_item))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionTool__m_getXRect_0 i64 -> i64
fn SelectionTool__m_getXRect_0 (this)
    returning i64
    let this = (jI this)
    local l_xDiff : i64 = (ji ((jm_getX_0 (SelectionTool__uget_endPoint this)) - (jm_getX_0 (SelectionTool__uget_startPoint this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xRect : i64 = (jm_getX_0 (SelectionTool__uget_startPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_xDiff) < 0:i64)))
        l_xRect = (jm_getX_0 (SelectionTool__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_xRect)
# jsig SelectionTool__m_getYRect_0 i64 -> i64
fn SelectionTool__m_getYRect_0 (this)
    returning i64
    let this = (jI this)
    local l_yDiff : i64 = (ji ((jm_getY_0 (SelectionTool__uget_endPoint this)) - (jm_getY_0 (SelectionTool__uget_startPoint this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yRect : i64 = (jm_getY_0 (SelectionTool__uget_startPoint this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_yDiff) < 0:i64)))
        l_yRect = (jm_getY_0 (SelectionTool__uget_endPoint this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_yRect)
# jsig SelectionTool__m_paint_5__pOOOII__xGraphics_Double_IntegerDimension_int_int i64 i64 i64 i64 i64 i64 -> i64
fn SelectionTool__m_paint_5__pOOOII__xGraphics_Double_IntegerDimension_int_int (this p_g p_canvasAngle p_dimension p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_canvasAngle = (jI p_canvasAngle)
    let p_dimension = (jI p_dimension)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_canvasAngle : i64 = p_canvasAngle
    local l_dimension : i64 = p_dimension
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setColor_1__hO (deref l_g) (SelectionTool__uget_rectColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xRect : i64 = (jm_getXRect_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jr_iabs (ji ((jm_getX_0 (SelectionTool__uget_endPoint this)) - (jm_getX_0 (SelectionTool__uget_startPoint this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yRect : i64 = (jm_getYRect_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jr_iabs (ji ((jm_getY_0 (SelectionTool__uget_endPoint this)) - (jm_getY_0 (SelectionTool__uget_startPoint this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_g) (deref l_xRect) (deref l_yRect) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionTool__m_toDom_1__pO__xCanvasDom i64 i64 -> i64
fn SelectionTool__m_toDom_1__pO__xCanvasDom (this p_canvasDom)
    returning i64
    let this = (jI this)
    let p_canvasDom = (jI p_canvasDom)
    local l_canvasDom : i64 = p_canvasDom
    return 0:i64
# jsig SelectionTool__m_removePoint_0 i64 -> i64
fn SelectionTool__m_removePoint_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionTool__m_addPoint_1__pO__xGPoint i64 i64 -> i64
fn SelectionTool__m_addPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    return 0:i64
# jsig SelectionTool__m_getName_0 i64 -> i64
fn SelectionTool__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionTool__sget_NAME)
# jsig SelectionTool__s_getStaticName_0 -> i64
fn SelectionTool__s_getStaticName_0 ()
    returning i64
    (SelectionTool__clinit)
    return (SelectionTool__sget_NAME)
# jsig SelectionTool__m_mouseClicked_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn SelectionTool__m_mouseClicked_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    return 0:i64
# jsig SelectionTool__m_mouseMoved_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn SelectionTool__m_mouseMoved_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    return 0:i64
# jsig SelectionTool__m_mouseEntered_1__pO__xMouseEvent i64 i64 -> i64
fn SelectionTool__m_mouseEntered_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    return 0:i64
# jsig SelectionTool__m_mouseExited_1__pO__xMouseEvent i64 i64 -> i64
fn SelectionTool__m_mouseExited_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    return 0:i64
# jsig SelectionTool__m_mousePressed_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn SelectionTool__m_mousePressed_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    (jm_putF_3__hSOS (SelectionTool__uget_logUtil this) (jgetf_START (SelectionTool__uget_commonStrings this)) this (jgetf_MOUSE_PRESSED (MouseStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_startPoint this (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getX_0 (deref l_mouseEvent)) (jm_getY_0 (deref l_mouseEvent))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_endPoint this (SelectionTool__uget_startPoint this))
    return 0:i64
# jsig SelectionTool__m_mouseReleased_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn SelectionTool__m_mouseReleased_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    (jm_putF_3__hSOS (SelectionTool__uget_logUtil this) (jgetf_START (SelectionTool__uget_commonStrings this)) this (jgetf_MOUSE_RELEASED (MouseStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_endPoint this (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getX_0 (deref l_mouseEvent)) (jm_getY_0 (deref l_mouseEvent))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionTool__uset_active this 0:i64)
    (jm_makeSelection_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionTool__m_mouseDragged_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn SelectionTool__m_mouseDragged_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    (SelectionTool__uset_endPoint this (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getX_0 (deref l_mouseEvent)) (jm_getY_0 (deref l_mouseEvent))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionTool__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn SelectionTool__m_keyPressed_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    if (jt (jb ((jm_getKeyCode_0 (deref l_keyEvent)) == (jgetf_VK_CONTROL (deref l_keyEvent)))))
        (SelectionTool__uset_controlIdDown this 1:i64)
        _;
    return 0:i64
# jsig SelectionTool__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn SelectionTool__m_keyReleased_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    if (jt (jb ((jm_getKeyCode_0 (deref l_keyEvent)) == (jgetf_VK_CONTROL (deref l_keyEvent)))))
        (SelectionTool__uset_controlIdDown this 0:i64)
        _;
    return 0:i64
# jsig SelectionTool__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn SelectionTool__m_keyTyped_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig SelectionTool__m_duplicate_0 i64 -> i64
fn SelectionTool__m_duplicate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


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
# jpackage org.allbinary.graphics.j2me.workarea.canvas
# jclass CanvasJPanel extends JPanel implements MouseListener MouseMotionListener KeyListener MyGraphicItemEventListener
# jfield CanvasJPanel logUtil guiLog gameInputStrings selectedTool graphicItemHashMap canvasDimension angle canvasTreeNode frameLabel workAreaJTreeJPanel grid
global CanvasJPanel__sinit = 0:i64
global CanvasJPanel__sv_frame = 0:i64
# jsig CanvasJPanel__sget_frame -> i64
fn CanvasJPanel__sget_frame ()
    returning i64
    (CanvasJPanel__clinit)
    return (deref CanvasJPanel__sv_frame)
# jsig CanvasJPanel__sset_frame i64 -> i64
fn CanvasJPanel__sset_frame (v)
    returning i64
    let v = (jI v)
    (CanvasJPanel__clinit)
    CanvasJPanel__sv_frame = v
    return v
global CanvasJPanel__sv_gridColor = 0:i64
# jsig CanvasJPanel__sget_gridColor -> i64
fn CanvasJPanel__sget_gridColor ()
    returning i64
    (CanvasJPanel__clinit)
    return (deref CanvasJPanel__sv_gridColor)
# jsig CanvasJPanel__sset_gridColor i64 -> i64
fn CanvasJPanel__sset_gridColor (v)
    returning i64
    let v = (jI v)
    (CanvasJPanel__clinit)
    CanvasJPanel__sv_gridColor = v
    return v
global CanvasJPanel__sv_backgroundColor = 0:i64
# jsig CanvasJPanel__sget_backgroundColor -> i64
fn CanvasJPanel__sget_backgroundColor ()
    returning i64
    (CanvasJPanel__clinit)
    return (deref CanvasJPanel__sv_backgroundColor)
# jsig CanvasJPanel__sset_backgroundColor i64 -> i64
fn CanvasJPanel__sset_backgroundColor (v)
    returning i64
    let v = (jI v)
    (CanvasJPanel__clinit)
    CanvasJPanel__sv_backgroundColor = v
    return v
# jsig CanvasJPanel__clinit -> i64
fn CanvasJPanel__clinit ()
    returning i64
    if ((deref CanvasJPanel__sinit) != 0:i64)
        return 0:i64
    CanvasJPanel__sinit = 1:i64
    (JPanel__clinit)
    CanvasJPanel__sv_frame = 0:i64
    CanvasJPanel__sv_gridColor = (Color__new_1 (jm_intValue_0 (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    CanvasJPanel__sv_backgroundColor = (Color__new_1 (jm_intValue_0 (jgetf_CLEAR_COLOR (BasicColorFactory__s_getInstance_0))))
    return 0:i64
# jsig CanvasJPanel__initFields i64 -> i64
fn CanvasJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_guiLog this (GuiLog__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_selectedTool this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_angle this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__init_4 i64 i64 i64 i64 i64 -> i64
fn CanvasJPanel__init_4 (this p_workAreaJTreeJPanel p_dimension p_x p_y)
    returning i64
    let this = (jI this)
    let p_workAreaJTreeJPanel = (jI p_workAreaJTreeJPanel)
    let p_dimension = (jI p_dimension)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_workAreaJTreeJPanel : i64 = p_workAreaJTreeJPanel
    local l_dimension : i64 = p_dimension
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__initFields this)
    (CanvasJPanel__uset_grid this (Grid__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (CanvasJPanel__uset_workAreaJTreeJPanel this (deref l_workAreaJTreeJPanel))
        (jm_initComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_initMyComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSize_1__hO__xDimension this (deref l_dimension))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCanvasSize_2__hII this (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_GRAPHICSCREATION)))
            (jm_put_4__hSOSU (CanvasJPanel__uget_guiLog this) (jr_str "Constructor Error") this (jr_str "contructor") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__new_4 i64 i64 i64 i64 -> i64
fn CanvasJPanel__new_4 (p_workAreaJTreeJPanel p_dimension p_x p_y)
    returning i64
    let p_workAreaJTreeJPanel = (jI p_workAreaJTreeJPanel)
    let p_dimension = (jI p_dimension)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (CanvasJPanel__clinit)
    local this : i64 = (jnew (deref jcid_CanvasJPanel) (deref jsize_CanvasJPanel))
    (CanvasJPanel__init_4 (deref this) p_workAreaJTreeJPanel p_dimension p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasJPanel__init_3 i64 i64 i64 i64 -> i64
fn CanvasJPanel__init_3 (this p_workAreaJTreeJPanel p_dimension p_canvasDom)
    returning i64
    let this = (jI this)
    let p_workAreaJTreeJPanel = (jI p_workAreaJTreeJPanel)
    let p_dimension = (jI p_dimension)
    let p_canvasDom = (jI p_canvasDom)
    local l_workAreaJTreeJPanel : i64 = p_workAreaJTreeJPanel
    local l_dimension : i64 = p_dimension
    local l_canvasDom : i64 = p_canvasDom
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__initFields this)
    (CanvasJPanel__uset_grid this (Grid__new_1 (jm_getGrid_0 (deref l_canvasDom))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (CanvasJPanel__uset_workAreaJTreeJPanel this (deref l_workAreaJTreeJPanel))
        (jm_initComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_initMyComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSize_1__hO__xDimension this (deref l_dimension))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCanvasSize_2__hII this (jm_getWidth_0 (jm_getDimension_0 (deref l_canvasDom))) (jm_getHeight_0 (jm_getDimension_0 (deref l_canvasDom))))
        if ((deref jexc) != 0:i64)
            break;
        (CanvasJPanel__uset_graphicItemHashMap this (jm_getGraphicItemHashMap_0 (deref l_canvasDom)))
        if ((deref jexc) != 0:i64)
            break;
        local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (CanvasJPanel__uget_graphicItemHashMap this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_graphicItemArray))
        local l_index : i64 = 0:i64
        local jfirst_N81375 : bool = true
        loop ()
            if (not (deref jfirst_N81375))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N81375 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_graphicItemTreeNode : i64 = (jr_aget (deref l_graphicItemArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xMutableTreeNode (CanvasJPanel__uget_canvasTreeNode this) (deref l_graphicItemTreeNode))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAngle_1__hU this (jm_getAngle_0 (deref l_canvasDom)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_GRAPHICSCREATION)))
            (jm_put_4__hSOSU (CanvasJPanel__uget_guiLog this) (jr_str "Constructor Error") this (jr_str "contructor") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__new_3 i64 i64 i64 -> i64
fn CanvasJPanel__new_3 (p_workAreaJTreeJPanel p_dimension p_canvasDom)
    returning i64
    let p_workAreaJTreeJPanel = (jI p_workAreaJTreeJPanel)
    let p_dimension = (jI p_dimension)
    let p_canvasDom = (jI p_canvasDom)
    (CanvasJPanel__clinit)
    local this : i64 = (jnew (deref jcid_CanvasJPanel) (deref jsize_CanvasJPanel))
    (CanvasJPanel__init_3 (deref this) p_workAreaJTreeJPanel p_dimension p_canvasDom)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasJPanel__m_initMyComponents_0 i64 -> i64
fn CanvasJPanel__m_initMyComponents_0 (this)
    returning i64
    let this = (jI this)
    (CanvasJPanel__uset_frameLabel this (CanvasTreeLabel__new_1 (jr_concat (jr_str "FrameLabel") (jm_toString_0 (Integer__new_1 (CanvasJPanel__sget_frame))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_canvasTreeNode this (DefaultMutableTreeNode__new_1 (CanvasJPanel__uget_frameLabel this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__sset_frame (ji ((CanvasJPanel__sget_frame) + 1:i64)))
    (jm_add_1__hO (CanvasJPanel__uget_workAreaJTreeJPanel this) (jm_getTreeNode_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_graphicItemHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_grid (CanvasJPanel__uget_grid this) (jm_createXY_2__hII (PointFactory__s_getInstance_0) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCanvasDimension_1__hO__xIntegerDimension this (IntegerDimension__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasJPanel__uset_selectedTool this 0:i64)
    (jm_addKeyListener_1__hO this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseMotionListener_1__hO this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyGraphicItemEventService__s_addListener_1__hO this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_getTreeNode_0 i64 -> i64
fn CanvasJPanel__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_canvasTreeNode this)
# jsig CanvasJPanel__m_initComponents_0 i64 -> i64
fn CanvasJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (CanvasJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_setCanvasSize_2__pII i64 i64 i64 -> i64
fn CanvasJPanel__m_setCanvasSize_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jsetf_isGridPossible (CanvasJPanel__uget_grid this) 1:i64)
    if (jt (jb ((deref l_x) <= 0:i64)))
        (jsetf_isGridPossible (CanvasJPanel__uget_grid this) 0:i64)
        (jthrow (GraphicsException__new_3 (jr_concat (jr_str "X Size Error: ") (jr_strOfLong (deref l_x))) this (jr_str "setWorkAreaSize")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_y) <= 0:i64)))
        (jsetf_isGridPossible (CanvasJPanel__uget_grid this) 0:i64)
        (jthrow (GraphicsException__new_3 (jr_concat (jr_str "Y Size Error: ") (jr_strOfLong (deref l_y))) this (jr_str "setWorkAreaSize")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_x) > (jm_getWidth_0 this))))
        (jsetf_isGridPossible (CanvasJPanel__uget_grid this) 0:i64)
        _;
    if (jt (jb ((deref l_y) > (jm_getHeight_0 this))))
        (jsetf_isGridPossible (CanvasJPanel__uget_grid this) 0:i64)
        _;
    (jm_setCanvasDimension_1__hO__xIntegerDimension this (IntegerDimension__new_2 (deref l_x) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    return 0:i64
# jsig CanvasJPanel__m_setGrid_1__pO__xGPoint i64 i64 -> i64
fn CanvasJPanel__m_setGrid_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (jm_setGrid_2__hII this (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_setGrid_2__pII i64 i64 i64 -> i64
fn CanvasJPanel__m_setGrid_2__pII (this p_xSize p_ySize)
    returning i64
    let this = (jI this)
    let p_xSize = (jI p_xSize)
    let p_ySize = (jI p_ySize)
    local l_xSize : i64 = p_xSize
    local l_ySize : i64 = p_ySize
    loop ()
        if (jt (jb ((jt (jb ((deref l_xSize) >= (jidiv (jm_getWidth_0 (CanvasJPanel__u_getCanvasDimension_0 this)) 2:i64)))) or (jt (jb ((deref l_xSize) < 1:i64))))))
            (jthrow (GraphicsException__new_3 (jr_concat (jr_concat (jr_concat (jr_str "X Size Error: ") (jr_strOfLong (deref l_xSize))) (jr_str " WorkArea X: ")) (jr_strOfLong (jm_getWidth_0 (CanvasJPanel__u_getCanvasDimension_0 this)))) this (jr_str "setGrid")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((deref l_ySize) >= (jidiv (jm_getHeight_0 (CanvasJPanel__u_getCanvasDimension_0 this)) 2:i64)))) or (jt (jb ((deref l_ySize) < 1:i64))))))
            (jthrow (GraphicsException__new_3 (jr_concat (jr_concat (jr_concat (jr_str "Y Size Error") (jr_strOfLong (deref l_ySize))) (jr_str " WorkArea Y: ")) (jr_strOfLong (jm_getHeight_0 (CanvasJPanel__u_getCanvasDimension_0 this)))) this (jr_str "setGrid")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jsetf_grid (CanvasJPanel__uget_grid this) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_xSize) (deref l_ySize)))
        if ((deref jexc) != 0:i64)
            break;
        (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_setDefaultGrid_0 i64 -> i64
fn CanvasJPanel__m_setDefaultGrid_0 (this)
    returning i64
    let this = (jI this)
    local l_xPixelsPerWorkAreaPixel : i64 = (jidiv (jm_getWidth_0 this) (jm_getWidth_0 (jm_getCanvasDimension_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yPixelsPerWorkAreaPixel : i64 = (jidiv (jm_getHeight_0 this) (jm_getHeight_0 (jm_getCanvasDimension_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGrid_2__hII this 1:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    return 0:i64
# jsig CanvasJPanel__m_getAngle_0 i64 -> i64
fn CanvasJPanel__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_angle this)
# jsig CanvasJPanel__m_setAngle_1__pD i64 i64 -> i64
fn CanvasJPanel__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (CanvasJPanel__uset_angle this (deref l_angle))
    return 0:i64
# jsig CanvasJPanel__m_addAngle_1__pD i64 i64 -> i64
fn CanvasJPanel__m_addAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setAngle_1__hD this (jd ((jf (CanvasJPanel__uget_angle this)) + (jf (deref l_angle)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_explodeAll_0 i64 -> i64
fn CanvasJPanel__m_explodeAll_0 (this)
    returning i64
    let this = (jI this)
    local l_newPoints : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (jm_getGraphicItemHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N84132 : bool = true
    loop ()
        if (not (deref jfirst_N84132))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84132 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_graphicItemNode : i64 = (jr_aget (deref l_graphicItemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_graphicItem : i64 = (jm_get_1__hO__xMutableTreeNode (jm_getGraphicItemHashMap_0 this) (deref l_graphicItemNode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getName_0 (deref l_graphicItem)) == (LinesGraphicItem__s_getStaticName_0))))
            loop ()
                if (jt (jb ((jm_getSize_0 (jm_getPointsInterface_0 (deref l_graphicItem))) > 2:i64)))
                    local l_newGraphicItem : i64 = (jm_getInstance_1__hO (jm_getInstance_1__hS (GraphicItemFactory__s_getInstance_0) (jm_getName_0 (deref l_graphicItem))) this)
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_pointOne : i64 = (GPoint__s_getInstance_1__hU (jm_removePoint_0 (deref l_graphicItem)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_pointTwo : i64 = (GPoint__s_getInstance_1__hU (jm_removePoint_0 (deref l_graphicItem)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jt (jb ((deref l_pointOne) != 0:i64))) and (jt (jb ((deref l_pointTwo) != 0:i64))))))
                        (jm_addPoint_1__hO__xGPoint (deref l_newGraphicItem) (deref l_pointOne))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_addPoint_1__hO__xGPoint (deref l_newGraphicItem) (deref l_pointTwo))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_add_1__hO__xGraphicItemInterface (deref l_newPoints) (deref l_newGraphicItem))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (deref l_newPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84825 : bool = true
    loop ()
        if (not (deref jfirst_N84825))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84825 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        local l_newGraphicItem : i64 = (jm_get_1__hI (deref l_newPoints) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (CanvasJPanel__uget_canvasTreeNode this) (jm_getTreeNode_0 (deref l_newGraphicItem)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUO (jm_getGraphicItemHashMap_0 this) (jm_getTreeNode_0 (deref l_newGraphicItem)) (deref l_newGraphicItem))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_explode_2__pII i64 i64 i64 -> i64
fn CanvasJPanel__m_explode_2__pII (this p_howMuch p_explosionType)
    returning i64
    let this = (jI this)
    let p_howMuch = (jI p_howMuch)
    let p_explosionType = (jI p_explosionType)
    local l_howMuch : i64 = p_howMuch
    local l_explosionType : i64 = p_explosionType
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (jm_getGraphicItemHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N85271 : bool = true
    loop ()
        if (not (deref jfirst_N85271))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85271 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (jm_getGraphicItemHashMap_0 this) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_basicArrayList : i64 = (jm_createList_3__hUIU (VectorExplosionGenerator__s_getInstance_0) (jm_getPoints_0 (jm_getPointsInterface_0 (deref l_item))) (deref l_howMuch) (jgetf_RANDOM (VectorExplosionGenerator__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPoints : i64 = (Points__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPoints_1__hO__xBasicArrayList (deref l_newPoints) (deref l_basicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPointsInterface_1__hO__xPoints (deref l_item) (deref l_newPoints))
        if ((deref jexc) != 0:i64)
            break;
        local l_angleDelta : i64 = (jm_getNextRandomAngle_1__hI (RandomRotationFactory__s_getInstance_0) (deref l_howMuch))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAngle_1__hI (deref l_item) (deref l_angleDelta))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mirror_0 i64 -> i64
fn CanvasJPanel__m_mirror_0 (this)
    returning i64
    let this = (jI this)
    local l_width : i64 = (jm_getWidth_0 (jm_getCanvasDimension_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (jm_getGraphicItemHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N85968 : bool = true
    loop ()
        if (not (deref jfirst_N85968))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85968 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (jm_getGraphicItemHashMap_0 this) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_basicArrayList : i64 = (jm_getInstance_2__hUI (VectorMirrorGenerator__s_getInstance_0) (jm_getPoints_0 (jm_getPointsInterface_0 (deref l_item))) (deref l_width))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPoints : i64 = (Points__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPoints_1__hO__xBasicArrayList (deref l_newPoints) (deref l_basicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPointsInterface_1__hO__xPoints (deref l_item) (deref l_newPoints))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_center_0 i64 -> i64
fn CanvasJPanel__m_center_0 (this)
    returning i64
    let this = (jI this)
    (jm_transform_1__hO (VectorCenterGenerator__new_0) (jm_getGraphicItemHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_setNewTool_0 i64 -> i64
fn CanvasJPanel__m_setNewTool_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Tool Selected"))
        if ((deref jexc) != 0:i64)
            break;
        (CanvasJPanel__uset_selectedTool this (jm_getInstance_1__hO (jm_getSelectedToolFactory_0 (ToolFactory__s_getInstance_0)) this))
        if ((deref jexc) != 0:i64)
            break;
        local l_newNode : i64 = (jm_getTreeNode_0 (CanvasJPanel__uget_selectedTool this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hOO (jm_getGraphicItemHashMap_0 this) (deref l_newNode) (CanvasJPanel__uget_selectedTool this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMutableTreeNode (CanvasJPanel__uget_canvasTreeNode this) (deref l_newNode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getSelectedTool_0 this) == 0:i64)))
            (jthrow (GraphicsException__new_3 (jr_str "No Tool Selected") this (jr_str "setSelectedTool")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_duplicateGraphicItem_1__pO__xGraphicItemInterface i64 i64 -> i64
fn CanvasJPanel__m_duplicateGraphicItem_1__pO__xGraphicItemInterface (this p_graphicItem)
    returning i64
    let this = (jI this)
    let p_graphicItem = (jI p_graphicItem)
    local l_graphicItem : i64 = p_graphicItem
    local l_graphicItemClone : i64 = (jm_duplicate_0 (deref l_graphicItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUO (jm_getGraphicItemHashMap_0 this) (jm_getTreeNode_0 (deref l_graphicItemClone)) (deref l_graphicItemClone))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (CanvasJPanel__uget_canvasTreeNode this) (jm_getTreeNode_0 (deref l_graphicItemClone)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_duplicateGraphicItemHashMap_1__pO__xHashMap i64 i64 -> i64
fn CanvasJPanel__m_duplicateGraphicItemHashMap_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_mutableTreeNodeArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_mutableTreeNodeArray))
    local l_index : i64 = 0:i64
    local jfirst_N87107 : bool = true
    loop ()
        if (not (deref jfirst_N87107))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N87107 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_treeNode : i64 = (jr_aget (deref l_mutableTreeNodeArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_graphicItem : i64 = (jm_get_1__hO__xMutableTreeNode (deref l_hashMap) (deref l_treeNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_duplicateGraphicItem_1__hO__xGraphicItemInterface this (deref l_graphicItem))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_getGraphicItemHashMap_0 i64 -> i64
fn CanvasJPanel__m_getGraphicItemHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_graphicItemHashMap this)
# jsig CanvasJPanel__m_getXPixelsPerWorkAreaPixel_0 i64 -> i64
fn CanvasJPanel__m_getXPixelsPerWorkAreaPixel_0 (this)
    returning i64
    let this = (jI this)
    local l_x : i64 = (jidiv (ji ((jm_getX_0 (jgetf_grid (jm_getGrid_0 this))) * (ji ((jm_getWidth_0 this) - 10:i64)))) (jm_getWidth_0 (jm_getCanvasDimension_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getZoom_0 (jm_getGrid_0 this)) == 1:i64)))
        return 1:i64
    else
        return (deref l_x)
# jsig CanvasJPanel__m_getYPixelsPerWorkAreaPixel_0 i64 -> i64
fn CanvasJPanel__m_getYPixelsPerWorkAreaPixel_0 (this)
    returning i64
    let this = (jI this)
    local l_y : i64 = (jidiv (ji ((jm_getY_0 (jgetf_grid (jm_getGrid_0 this))) * (ji ((jm_getHeight_0 this) - 10:i64)))) (jm_getHeight_0 (jm_getCanvasDimension_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getZoom_0 (jm_getGrid_0 this)) == 1:i64)))
        return 1:i64
    else
        return (deref l_y)
# jsig CanvasJPanel__m_getSelectedTool_0 i64 -> i64
fn CanvasJPanel__m_getSelectedTool_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_selectedTool this)
# jsig CanvasJPanel__m_drawItems_1__pO__xGraphics i64 i64 -> i64
fn CanvasJPanel__m_drawItems_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_angleDouble : i64 = (Double__new_1 (CanvasJPanel__uget_angle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (jm_getGraphicItemHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N88041 : bool = true
    loop ()
        if (not (deref jfirst_N88041))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N88041 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (jm_getGraphicItemHashMap_0 this) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_paint_5__hOOOII (deref l_item) (deref l_graphics) (deref l_angleDouble) (jm_getCanvasDimension_0 this) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_drawGrid_1__pO__xGraphics i64 i64 -> i64
fn CanvasJPanel__m_drawGrid_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_xAdjust : i64 = (jidiv (jirem (jm_getWidth_0 this) (jm_getXPixelsPerWorkAreaPixel_0 this)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yAdjust : i64 = (jidiv (jirem (jm_getHeight_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xLeft : i64 = (deref l_xAdjust)
    local l_yUpper : i64 = (deref l_yAdjust)
    local l_xRight : i64 = (ji ((jm_getWidth_0 this) - (deref l_xAdjust)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yLower : i64 = (ji ((jm_getHeight_0 this) - (deref l_yAdjust)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hO (deref l_graphics) (CanvasJPanel__sget_gridColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = (deref l_yAdjust)
    local jfirst_N88634 : bool = true
    loop ()
        if (not (deref jfirst_N88634))
            l_value = (ji ((deref l_value) + (jm_getYPixelsPerWorkAreaPixel_0 this)))
            _;
        jfirst_N88634 = false
        if (not (jt (jb ((deref l_value) <= (ji ((jm_getHeight_0 this) - (deref l_yAdjust)))))))
            break;
        (jm_drawLine_4__hIIII (deref l_graphics) (deref l_xLeft) (deref l_value) (deref l_xRight) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = (deref l_xAdjust)
    local jfirst_N88794 : bool = true
    loop ()
        if (not (deref jfirst_N88794))
            l_value = (ji ((deref l_value) + (jm_getYPixelsPerWorkAreaPixel_0 this)))
            _;
        jfirst_N88794 = false
        if (not (jt (jb ((deref l_value) <= (ji ((jm_getWidth_0 this) - (deref l_xAdjust)))))))
            break;
        (jm_drawLine_4__hIIII (deref l_graphics) (deref l_value) (deref l_yUpper) (deref l_value) (deref l_yLower))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CanvasJPanel__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        if (jt (jgetf_isChanged (jm_getGrid_0 this)))
            (jm_setColor_1__hO (deref l_graphics) (CanvasJPanel__sget_backgroundColor))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fillRect_4__hIIUU (deref l_graphics) 0:i64 0:i64 (CanvasJPanel__u_getWidth_0 this) (CanvasJPanel__u_getHeight_0 this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jt (jb ((jm_getZoom_0 (jm_getGrid_0 this)) > 2:i64))) and (jt (jgetf_isGridOn (jm_getGrid_0 this)))))) and (jt (jgetf_isGridPossible (jm_getGrid_0 this))))))
                (jm_setDefaultGrid_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_drawGrid_1__hO__xGraphics this (deref l_graphics))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_drawItems_1__hO__xGraphics this (deref l_graphics))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_3__hSUU (deref l_graphics) (jm_toString_0 (Double__new_1 (jm_getAngle_0 this))) (ji ((jm_getWidth_0 this) - 75:i64)) (ji ((jm_getHeight_0 this) - 15:i64)))
            if ((deref jexc) != 0:i64)
                break;
            (jsetf_isChanged (CanvasJPanel__uget_grid this) 0:i64)
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_repaint_0 i64 -> i64
fn CanvasJPanel__m_repaint_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((CanvasJPanel__uget_grid this) != 0:i64)))
        (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
        _;
    (JPanel__m_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_toDom_0 i64 -> i64
fn CanvasJPanel__m_toDom_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toDom_0 (CanvasDom__new_1 this))
# jsig CanvasJPanel__m_changed_0 i64 -> i64
fn CanvasJPanel__m_changed_0 (this)
    returning i64
    let this = (jI this)
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    return 0:i64
# jsig CanvasJPanel__m_mouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseClicked_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jgetf_MOUSE_CLICKED_LABEL (MouseStrings__s_getInstance_0)) (jr_strOf (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getSelectedTool_0 this) != 0:i64))) and (jt (jm_isActive_0 (jm_getSelectedTool_0 this))))))
        local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_mouseClicked_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setNewTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_graphicItem) != 0:i64)))
            (jm_mouseClicked_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mouseEntered_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseEntered_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hO (StatusFactory__s_getInstance_0) (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mouseExited_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseExited_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hO (StatusFactory__s_getInstance_0) (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mousePressed_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jgetf_MOUSE_PRESSED_LABEL (MouseStrings__s_getInstance_0)) (jr_strOf (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getSelectedTool_0 this) != 0:i64)))
        local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_mousePressed_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_requestFocus_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mouseReleased_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseReleased_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jgetf_MOUSE_RELEASED_LABEL (MouseStrings__s_getInstance_0)) (jr_strOf (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItem) != 0:i64)))
        (jm_mouseReleased_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_requestFocus_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mouseDragged_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseDragged_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jgetf_MOUSE_DRAGGED_LABEL (MouseStrings__s_getInstance_0)) (jr_strOf (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItem) != 0:i64)))
        (jm_mouseDragged_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_requestFocus_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_mouseMoved_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_mouseMoved_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    (jm_setStatusNoLog_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jgetf_MOUSE_MOVED_LABEL (MouseStrings__s_getInstance_0)) (jr_strOf (jm_logMouseEvent_1__hO__xMouseEvent this (deref l_mouseEvent)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getSelectedTool_0 this) != 0:i64))) and (jt (jm_isActive_0 (jm_getSelectedTool_0 this))))))
        local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_mouseMoved_3__hOII__xMouseEvent_int_int (deref l_graphicItem) (deref l_mouseEvent) (jm_getXPixelsPerWorkAreaPixel_0 this) (jm_getYPixelsPerWorkAreaPixel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_requestFocus_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_logMouseEvent_1__pO__xMouseEvent i64 i64 -> i64
fn CanvasJPanel__m_logMouseEvent_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jidiv (jm_getX_0 (deref l_mouseEvent)) (jm_getXPixelsPerWorkAreaPixel_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jidiv (jm_getY_0 (deref l_mouseEvent)) (jm_getYPixelsPerWorkAreaPixel_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig CanvasJPanel__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn CanvasJPanel__m_keyPressed_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Key Pressed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (CanvasJPanel__uget_graphicItemHashMap this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_graphicItemArray))
        local l_index : i64 = 0:i64
        local jfirst_N92250 : bool = true
        loop ()
            if (not (deref jfirst_N92250))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N92250 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_graphicItemInterface : i64 = (jm_get_1__hO (CanvasJPanel__uget_graphicItemHashMap this) (jr_aget (deref l_graphicItemArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_keyCode : i64 = (jm_getKeyCode_0 (deref l_keyEvent))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isActive_0 (deref l_graphicItemInterface)))
                if (jt (jb ((deref l_keyCode) == (jgetf_VK_UP (deref l_keyEvent)))))
                    (jm_translate_2__hII (deref l_graphicItemInterface) 0:i64 -1:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((deref l_keyCode) == (jgetf_VK_DOWN (deref l_keyEvent)))))
                        (jm_translate_2__hII (deref l_graphicItemInterface) 0:i64 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((deref l_keyCode) == (jgetf_VK_LEFT (deref l_keyEvent)))))
                            (jm_translate_2__hII (deref l_graphicItemInterface) -1:i64 0:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((deref l_keyCode) == (jgetf_VK_RIGHT (deref l_keyEvent)))))
                                (jm_translate_2__hII (deref l_graphicItemInterface) 1:i64 0:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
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
        (jm_put_4__hSOUU (CanvasJPanel__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_KEY_PRESSED (CanvasJPanel__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getSelectedTool_0 this) != 0:i64))) and (jt (jm_isActive_0 (jm_getSelectedTool_0 this))))))
        (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Key Pressed for Tool"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_graphicItem : i64 = (jm_getSelectedTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_keyPressed_1__hO__xAwtKeyEvent (deref l_graphicItem) (deref l_keyEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setNewTool_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jsetf_isChanged (CanvasJPanel__uget_grid this) 1:i64)
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn CanvasJPanel__m_keyReleased_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig CanvasJPanel__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn CanvasJPanel__m_keyTyped_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig CanvasJPanel__m_delete_1__pO__xMyGraphicItemEvent i64 i64 -> i64
fn CanvasJPanel__m_delete_1__pO__xMyGraphicItemEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_remove_1__hU (jm_getGraphicItemHashMap_0 this) (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasJPanel__m_deselect_1__pO__xMyGraphicItemEvent i64 i64 -> i64
fn CanvasJPanel__m_deselect_1__pO__xMyGraphicItemEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_graphicItemInterface : i64 = (jm_get_1__hU (jm_getGraphicItemHashMap_0 this) (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItemInterface) != 0:i64)))
        (jm_setColor_1__hU (deref l_graphicItemInterface) (Color__sget_WHITE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_deactivate_0 (deref l_graphicItemInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CanvasJPanel__m_highlight_1__pO__xMyGraphicItemEvent i64 i64 -> i64
fn CanvasJPanel__m_highlight_1__pO__xMyGraphicItemEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_graphicItemInterface : i64 = (jm_get_1__hU (jm_getGraphicItemHashMap_0 this) (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItemInterface) != 0:i64)))
        (jm_setColor_1__hU (deref l_graphicItemInterface) (Color__sget_YELLOW))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_activate_0 (deref l_graphicItemInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CanvasJPanel__m_duplicate_0 i64 -> i64
fn CanvasJPanel__m_duplicate_0 (this)
    returning i64
    let this = (jI this)
    local l_newCanvasJPanel : i64 = (CanvasJPanel__new_4 (CanvasJPanel__uget_workAreaJTreeJPanel this) (jm_getSize_0 this) (jm_getWidth_0 (jm_getCanvasDimension_0 this)) (jm_getHeight_0 (jm_getCanvasDimension_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGrid_1__hU (deref l_newCanvasJPanel) (jm_getGrid_0 (jm_getGrid_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAngle_1__hD (deref l_newCanvasJPanel) (jm_getAngle_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_duplicateGraphicItemHashMap_1__hO (deref l_newCanvasJPanel) (jm_getGraphicItemHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newCanvasJPanel)
# jsig CanvasJPanel__m_duplicate_1__pO__xMyGraphicItemEvent i64 i64 -> i64
fn CanvasJPanel__m_duplicate_1__pO__xMyGraphicItemEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    local l_treeNode : i64 = (jm_getTreeNode_0 (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItem : i64 = (jm_get_1__hO__xMutableTreeNode (jm_getGraphicItemHashMap_0 this) (deref l_treeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItem) != 0:i64)))
        (jm_duplicateGraphicItem_1__hO__xGraphicItemInterface this (deref l_graphicItem))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateTree_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_expand_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_repaint_0 (CanvasJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CanvasJPanel__m_rotate_1__pO__xMyGraphicItemEvent i64 i64 -> i64
fn CanvasJPanel__m_rotate_1__pO__xMyGraphicItemEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    local l_treeNode : i64 = (jm_getTreeNode_0 (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItem : i64 = (jm_get_1__hO__xMutableTreeNode (jm_getGraphicItemHashMap_0 this) (deref l_treeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicItem) != 0:i64)))
        (jm_addAngle_1__hU (deref l_graphicItem) (jm_getAngle_0 (deref l_event)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CanvasJPanel__m_getCanvasDimension_0 i64 -> i64
fn CanvasJPanel__m_getCanvasDimension_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_canvasDimension this)
# jsig CanvasJPanel__m_setCanvasDimension_1__pO__xIntegerDimension i64 i64 -> i64
fn CanvasJPanel__m_setCanvasDimension_1__pO__xIntegerDimension (this p_canvasDimension)
    returning i64
    let this = (jI this)
    let p_canvasDimension = (jI p_canvasDimension)
    local l_canvasDimension : i64 = p_canvasDimension
    (CanvasJPanel__uset_canvasDimension this (deref l_canvasDimension))
    return 0:i64
# jsig CanvasJPanel__m_getGrid_0 i64 -> i64
fn CanvasJPanel__m_getGrid_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasJPanel__uget_grid this)


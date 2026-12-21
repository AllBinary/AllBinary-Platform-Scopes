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
# jclass CanvasDom extends Object
# jfield CanvasDom graphicsStrings graphicItemHashMap angle dimension grid
global CanvasDom__sinit = 0:i64
global CanvasDom__sv_FRAME = 0:i64
# jsig CanvasDom__sget_FRAME -> i64
fn CanvasDom__sget_FRAME ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_FRAME)
# jsig CanvasDom__sset_FRAME i64 -> i64
fn CanvasDom__sset_FRAME (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_FRAME = v
    return v
global CanvasDom__sv_ROTATE = 0:i64
# jsig CanvasDom__sget_ROTATE -> i64
fn CanvasDom__sget_ROTATE ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_ROTATE)
# jsig CanvasDom__sset_ROTATE i64 -> i64
fn CanvasDom__sset_ROTATE (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_ROTATE = v
    return v
global CanvasDom__sv_SIZE = 0:i64
# jsig CanvasDom__sget_SIZE -> i64
fn CanvasDom__sget_SIZE ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_SIZE)
# jsig CanvasDom__sset_SIZE i64 -> i64
fn CanvasDom__sset_SIZE (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_SIZE = v
    return v
global CanvasDom__sv_X = 0:i64
# jsig CanvasDom__sget_X -> i64
fn CanvasDom__sget_X ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_X)
# jsig CanvasDom__sset_X i64 -> i64
fn CanvasDom__sset_X (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_X = v
    return v
global CanvasDom__sv_Y = 0:i64
# jsig CanvasDom__sget_Y -> i64
fn CanvasDom__sget_Y ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_Y)
# jsig CanvasDom__sset_Y i64 -> i64
fn CanvasDom__sset_Y (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_Y = v
    return v
global CanvasDom__sv_ZOOM = 0:i64
# jsig CanvasDom__sget_ZOOM -> i64
fn CanvasDom__sget_ZOOM ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_ZOOM)
# jsig CanvasDom__sset_ZOOM i64 -> i64
fn CanvasDom__sset_ZOOM (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_ZOOM = v
    return v
global CanvasDom__sv_GRID = 0:i64
# jsig CanvasDom__sget_GRID -> i64
fn CanvasDom__sget_GRID ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_GRID)
# jsig CanvasDom__sset_GRID i64 -> i64
fn CanvasDom__sset_GRID (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_GRID = v
    return v
global CanvasDom__sv_ENABLED = 0:i64
# jsig CanvasDom__sget_ENABLED -> i64
fn CanvasDom__sget_ENABLED ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_ENABLED)
# jsig CanvasDom__sset_ENABLED i64 -> i64
fn CanvasDom__sset_ENABLED (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_ENABLED = v
    return v
global CanvasDom__sv_POSSIBLE = 0:i64
# jsig CanvasDom__sget_POSSIBLE -> i64
fn CanvasDom__sget_POSSIBLE ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_POSSIBLE)
# jsig CanvasDom__sset_POSSIBLE i64 -> i64
fn CanvasDom__sset_POSSIBLE (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_POSSIBLE = v
    return v
global CanvasDom__sv_GRAPHICITEMS = 0:i64
# jsig CanvasDom__sget_GRAPHICITEMS -> i64
fn CanvasDom__sget_GRAPHICITEMS ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_GRAPHICITEMS)
# jsig CanvasDom__sset_GRAPHICITEMS i64 -> i64
fn CanvasDom__sset_GRAPHICITEMS (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_GRAPHICITEMS = v
    return v
global CanvasDom__sv_REAL_SIZE = 0:i64
# jsig CanvasDom__sget_REAL_SIZE -> i64
fn CanvasDom__sget_REAL_SIZE ()
    returning i64
    (CanvasDom__clinit)
    return (deref CanvasDom__sv_REAL_SIZE)
# jsig CanvasDom__sset_REAL_SIZE i64 -> i64
fn CanvasDom__sset_REAL_SIZE (v)
    returning i64
    let v = (jI v)
    (CanvasDom__clinit)
    CanvasDom__sv_REAL_SIZE = v
    return v
# jsig CanvasDom__clinit -> i64
fn CanvasDom__clinit ()
    returning i64
    if ((deref CanvasDom__sinit) != 0:i64)
        return 0:i64
    CanvasDom__sinit = 1:i64
    (Object__clinit)
    CanvasDom__sv_FRAME = (jr_str "frame")
    CanvasDom__sv_ROTATE = (jr_str "rotate")
    CanvasDom__sv_SIZE = (jr_str "size")
    CanvasDom__sv_X = (jr_str "X")
    CanvasDom__sv_Y = (jr_str "Y")
    CanvasDom__sv_ZOOM = (jr_str "zoom")
    CanvasDom__sv_GRID = (jr_str "grid")
    CanvasDom__sv_ENABLED = (jr_str "enabled")
    CanvasDom__sv_POSSIBLE = (jr_str "possible")
    CanvasDom__sv_GRAPHICITEMS = (jr_str "graphicItems")
    CanvasDom__sv_REAL_SIZE = (jr_str "realSize")
    return 0:i64
# jsig CanvasDom__initFields i64 -> i64
fn CanvasDom__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasDom__uset_graphicsStrings this (GraphicsStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDom__init_1 i64 i64 -> i64
fn CanvasDom__init_1 (this p_canvasNode)
    returning i64
    let this = (jI this)
    let p_canvasNode = (jI p_canvasNode)
    local l_canvasNode : i64 = p_canvasNode
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__initFields this)
    (CanvasDom__uset_grid this (Grid__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_grid (CanvasDom__uget_grid this) (jm_createXY_2__hII (PointFactory__s_getInstance_0) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__uset_dimension this (IntegerDimension__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = (jm_getNodeName_0 (deref l_canvasNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hS (deref l_name) (CanvasDom__sget_FRAME)) == 0:i64)))
        (CanvasDom__uset_graphicItemHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_angleNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_ROTATE this) (jm_getChildNodes_0 (deref l_canvasNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_angleTextNode : i64 = (jm_getFirstChild_0 (deref l_angleNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_angle : i64 = (jm_doubleValue_0 (Double__new_1 (jm_getNodeValue_0 (deref l_angleTextNode))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setAngle_1__hD this (deref l_angle))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_sizeNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_SIZE this) (jm_getChildNodes_0 (deref l_canvasNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_xNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_X this) (jm_getChildNodes_0 (deref l_sizeNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_xTextNode : i64 = (jm_getFirstChild_0 (deref l_xNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_x : i64 = (jm_intValue_0 (Integer__new_1 (jm_getNodeValue_0 (deref l_xTextNode))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_yNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_Y this) (jm_getChildNodes_0 (deref l_sizeNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_yTextNode : i64 = (jm_getFirstChild_0 (deref l_yNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_y : i64 = (jm_intValue_0 (Integer__new_1 (jm_getNodeValue_0 (deref l_yTextNode))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWorkArea_2__hII this (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_zoomNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_ZOOM this) (jm_getChildNodes_0 (deref l_canvasNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_zoomTextNode : i64 = (jm_getFirstChild_0 (deref l_zoomNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setZoom_1__hI (CanvasDom__uget_grid this) (jm_intValue_0 (Integer__new_1 (jm_getNodeValue_0 (deref l_zoomTextNode)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_GRID this) (jm_getChildNodes_0 (deref l_canvasNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridSizeNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_SIZE this) (jm_getChildNodes_0 (deref l_gridNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridXNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_X this) (jm_getChildNodes_0 (deref l_gridSizeNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridXTextNode : i64 = (jm_getFirstChild_0 (deref l_gridXNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridX : i64 = (jm_intValue_0 (Integer__new_1 (jm_getNodeValue_0 (deref l_gridXTextNode))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridYNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_Y this) (jm_getChildNodes_0 (deref l_gridSizeNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridYTextNode : i64 = (jm_getFirstChild_0 (deref l_gridYNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gridY : i64 = (jm_intValue_0 (Integer__new_1 (jm_getNodeValue_0 (deref l_gridYTextNode))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGrid_2__hII this (deref l_gridX) (deref l_gridY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_enableNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_ENABLED this) (jm_getChildNodes_0 (deref l_gridNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_enableTextNode : i64 = (jm_getFirstChild_0 (deref l_enableNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_showGrid_1__hZ (CanvasDom__uget_grid this) (jm_booleanValue_0 (Boolean__new_1 (jm_getNodeValue_0 (deref l_enableTextNode)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_possibleNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_POSSIBLE this) (jm_getChildNodes_0 (deref l_gridNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_possibleTextNode : i64 = (jm_getFirstChild_0 (deref l_possibleNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jsetf_isGridPossible (CanvasDom__uget_grid this) (jm_booleanValue_0 (Boolean__new_1 (jm_getNodeValue_0 (deref l_possibleTextNode)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_graphicItemNodeList : i64 = (jm_getChildrenWithoutTextNodes_2__hSU (DomHelper__s_getInstance_0) (CanvasDom__uget_GRAPHICITEMS this) (jm_getChildNodes_0 (deref l_canvasNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_graphicItemNodeList) != 0:i64)))
            (CanvasDom__uset_graphicItemHashMap this (jm_getInstance_1__hO__xBasicArrayList (GraphicItemFactory__s_getInstance_0) (deref l_graphicItemNodeList)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jthrow (Exception__new_1 (jr_concat (jr_str "Frame Element Not Found but Found: ") (deref l_name))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CanvasDom__new_1 i64 -> i64
fn CanvasDom__new_1 (p_canvasNode)
    returning i64
    let p_canvasNode = (jI p_canvasNode)
    (CanvasDom__clinit)
    local this : i64 = (jnew (deref jcid_CanvasDom) (deref jsize_CanvasDom))
    (CanvasDom__init_1 (deref this) p_canvasNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasDom__init_b_1 i64 i64 -> i64
fn CanvasDom__init_b_1 (this p_canvasJPanel)
    returning i64
    let this = (jI this)
    let p_canvasJPanel = (jI p_canvasJPanel)
    local l_canvasJPanel : i64 = p_canvasJPanel
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__initFields this)
    (CanvasDom__uset_angle this (jm_getAngle_0 (deref l_canvasJPanel)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__uset_graphicItemHashMap this (jm_getGraphicItemHashMap_0 (deref l_canvasJPanel)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__uset_dimension this (jm_getCanvasDimension_0 (deref l_canvasJPanel)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__uset_grid this (Grid__new_1 (jm_getGrid_0 (deref l_canvasJPanel))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDom__uset_angle this (jm_getAngle_0 (deref l_canvasJPanel)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDom__new_b_1 i64 -> i64
fn CanvasDom__new_b_1 (p_canvasJPanel)
    returning i64
    let p_canvasJPanel = (jI p_canvasJPanel)
    (CanvasDom__clinit)
    local this : i64 = (jnew (deref jcid_CanvasDom) (deref jsize_CanvasDom))
    (CanvasDom__init_b_1 (deref this) p_canvasJPanel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasDom__m_getAngle_0 i64 -> i64
fn CanvasDom__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasDom__uget_angle this)
# jsig CanvasDom__m_getGraphicItemHashMap_0 i64 -> i64
fn CanvasDom__m_getGraphicItemHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasDom__uget_graphicItemHashMap this)
# jsig CanvasDom__m_setAngle_1__pD i64 i64 -> i64
fn CanvasDom__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (CanvasDom__uset_angle this (deref l_angle))
    return 0:i64
# jsig CanvasDom__m_setWorkArea_2__pII i64 i64 i64 -> i64
fn CanvasDom__m_setWorkArea_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setDimension_1__hO__xIntegerDimension this (IntegerDimension__new_2 (deref l_x) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDom__m_setGrid_2__pII i64 i64 i64 -> i64
fn CanvasDom__m_setGrid_2__pII (this p_gridX p_gridY)
    returning i64
    let this = (jI this)
    let p_gridX = (jI p_gridX)
    let p_gridY = (jI p_gridY)
    local l_gridX : i64 = p_gridX
    local l_gridY : i64 = p_gridY
    (jsetf_grid (CanvasDom__uget_grid this) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_gridX) (deref l_gridY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDom__m_getPointNode_2__pOS__xGPoint_String i64 i64 i64 -> i64
fn CanvasDom__m_getPointNode_2__pOS__xGPoint_String (this p_point p_pointName)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    let p_pointName = (jI p_pointName)
    local l_point : i64 = p_point
    local l_pointName : i64 = p_pointName
    local l_document : i64 = (WorkAreaJPanel__s_getDocument_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointNode : i64 = (jm_createElement_1__hS (deref l_document) (deref l_pointName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_X this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jr_strOfLong (jm_getX_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_xNode) (deref l_xTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_Y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jr_strOfLong (jm_getY_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_yNode) (deref l_yTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_pointNode) (deref l_xNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_pointNode) (deref l_yNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pointNode)
# jsig CanvasDom__m_toDom_0 i64 -> i64
fn CanvasDom__m_toDom_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (WorkAreaJPanel__s_getDocument_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_frameNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_FRAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_ROTATE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (Double__new_1 (jm_getAngle_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_angleNode) (deref l_angleTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sizeNode : i64 = (jm_getPointNode_2__hUS this (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getWidth_0 (jm_getDimension_0 this)) (jm_getHeight_0 (jm_getDimension_0 this))) (CanvasDom__uget_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zoomNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_ZOOM this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zoomTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (Integer__new_1 (jm_getZoom_0 (jm_getGrid_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_zoomNode) (deref l_zoomTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gridNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_GRID this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gridSizeNode : i64 = (jm_getPointNode_2__hUS this (jgetf_grid (jm_getGrid_0 this)) (CanvasDom__uget_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_gridNode) (deref l_gridSizeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_enableNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_ENABLED this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_enableTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (Boolean__new_1 (jm_isGridOn_0 (jm_getGrid_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_enableNode) (deref l_enableTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_gridNode) (deref l_enableNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_possibleNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_POSSIBLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_possibleTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (Boolean__new_1 (jm_isGridPossible_0 (jm_getGrid_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_possibleNode) (deref l_possibleTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_gridNode) (deref l_possibleNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_realSizeNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_REAL_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vectorCenterGenerator : i64 = (VectorCenterGenerator__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_calculate_1__hO (deref l_vectorCenterGenerator) (jm_getGraphicItemHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_widthNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_WIDTH (CanvasDom__uget_graphicsStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_widthTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jr_strOfLong (jm_getWidth_0 (deref l_vectorCenterGenerator))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_widthNode) (deref l_widthTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_realSizeNode) (deref l_widthNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_heightNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_HEIGHT (CanvasDom__uget_graphicsStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_heightTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jr_strOfLong (jm_getHeight_0 (deref l_vectorCenterGenerator))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_heightNode) (deref l_heightTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_realSizeNode) (deref l_heightNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_angleNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_sizeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_zoomNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_gridNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_realSizeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemNode : i64 = (jm_createElement_1__hS (deref l_document) (CanvasDom__uget_GRAPHICITEMS this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (jm_getGraphicItemHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N79764 : bool = true
    loop ()
        if (not (deref jfirst_N79764))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79764 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (CanvasDom__uget_graphicItemHashMap this) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getName_0 (deref l_item)) == (LinesGraphicItem__s_getStaticName_0))))
            if (jt (jm_isValid_0 (deref l_item)))
                (jm_appendChild_1__hU (deref l_graphicItemNode) (jm_toDom_1__hO (deref l_item) this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_frameNode) (deref l_graphicItemNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_frameNode)
# jsig CanvasDom__m_getDimension_0 i64 -> i64
fn CanvasDom__m_getDimension_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasDom__uget_dimension this)
# jsig CanvasDom__m_setDimension_1__pO__xIntegerDimension i64 i64 -> i64
fn CanvasDom__m_setDimension_1__pO__xIntegerDimension (this p_dimension)
    returning i64
    let this = (jI this)
    let p_dimension = (jI p_dimension)
    local l_dimension : i64 = p_dimension
    (CanvasDom__uset_dimension this (deref l_dimension))
    return 0:i64
# jsig CanvasDom__m_getGrid_0 i64 -> i64
fn CanvasDom__m_getGrid_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasDom__uget_grid this)


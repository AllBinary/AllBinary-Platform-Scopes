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
# jclass PointsDomUtil extends Object
# jfield PointsDomUtil LINES POINTONE POINTTWO ROTATEDPOINTONE ROTATEDPOINTTWO LINE
global PointsDomUtil__sinit = 0:i64
global PointsDomUtil__sv_instance = 0:i64
# jsig PointsDomUtil__sget_instance -> i64
fn PointsDomUtil__sget_instance ()
    returning i64
    (PointsDomUtil__clinit)
    return (deref PointsDomUtil__sv_instance)
# jsig PointsDomUtil__sset_instance i64 -> i64
fn PointsDomUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PointsDomUtil__clinit)
    PointsDomUtil__sv_instance = v
    return v
# jsig PointsDomUtil__clinit -> i64
fn PointsDomUtil__clinit ()
    returning i64
    if ((deref PointsDomUtil__sinit) != 0:i64)
        return 0:i64
    PointsDomUtil__sinit = 1:i64
    (Object__clinit)
    PointsDomUtil__sv_instance = (PointsDomUtil__new_0)
    return 0:i64
# jsig PointsDomUtil__initFields i64 -> i64
fn PointsDomUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PointsDomUtil__uset_LINES this (jr_str "lines"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsDomUtil__uset_POINTONE this (jr_str "pointOne"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsDomUtil__uset_POINTTWO this (jr_str "pointTwo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsDomUtil__uset_ROTATEDPOINTONE this (jr_str "rotatedPointOne"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsDomUtil__uset_ROTATEDPOINTTWO this (jr_str "rotatedPointTwo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsDomUtil__uset_LINE this (jr_str "line"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PointsDomUtil__init_0 i64 -> i64
fn PointsDomUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PointsDomUtil__initFields this)
# jsig PointsDomUtil__new_0 -> i64
fn PointsDomUtil__new_0 ()
    returning i64
    (PointsDomUtil__clinit)
    local this : i64 = (jnew (deref jcid_PointsDomUtil) (deref jsize_PointsDomUtil))
    (PointsDomUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsDomUtil__s_getInstance_0 -> i64
fn PointsDomUtil__s_getInstance_0 ()
    returning i64
    (PointsDomUtil__clinit)
    return (PointsDomUtil__sget_instance)
# jsig PointsDomUtil__m_toDom_2__pOO__xCanvasDom_BasicArrayList i64 i64 i64 -> i64
fn PointsDomUtil__m_toDom_2__pOO__xCanvasDom_BasicArrayList (this p_canvasDom p_pointVector)
    returning i64
    let this = (jI this)
    let p_canvasDom = (jI p_canvasDom)
    let p_pointVector = (jI p_pointVector)
    local l_canvasDom : i64 = p_canvasDom
    local l_pointVector : i64 = p_pointVector
    local l_tempPointVector : i64 = (jm_doTransforms_3__hOOU (PointsUtil__s_getInstance_0) (deref l_pointVector) (Double__new_1 (jm_getAngle_0 (deref l_canvasDom))) (jm_createXY_2__hUU (PointFactory__s_getInstance_0) (jm_getWidth_0 (jm_getDimension_0 (deref l_canvasDom))) (jm_getHeight_0 (jm_getDimension_0 (deref l_canvasDom)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (WorkAreaJPanel__s_getDocument_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_linesNode : i64 = (jm_createElement_1__hS (deref l_document) (PointsDomUtil__uget_LINES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (deref l_tempPointVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_pointVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_firstPoint : i64 = 0:i64
    local l_rotatedFirstPoint : i64 = 0:i64
    local l_index : i64 = 0:i64
    if (jt (jb ((jt (jb ((deref l_index) < (deref l_size)))) and (jt (jb ((deref l_index) < (deref l_size2)))))))
        l_rotatedFirstPoint = (jm_get_1__hI (deref l_tempPointVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_firstPoint = (jm_get_1__hI (deref l_pointVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_index = (ji ((deref l_index) + 1:i64))
        _;
    loop ()
        if (jt (jb ((jt (jb ((deref l_index) < (deref l_size)))) and (jt (jb ((deref l_index) < (deref l_size2)))))))
            local l_lineNode : i64 = (jm_createElement_1__hS (deref l_document) (PointsDomUtil__uget_LINE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_rotatedSecondPoint : i64 = (jm_get_1__hI (deref l_tempPointVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_secondPoint : i64 = (jm_get_1__hI (deref l_pointVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_pointOneNode : i64 = (jm_getPointNode_2__hOS__xGPoint_String this (deref l_firstPoint) (PointsDomUtil__uget_POINTONE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_pointTwoNode : i64 = (jm_getPointNode_2__hOS__xGPoint_String this (deref l_secondPoint) (PointsDomUtil__uget_POINTTWO this))
            if ((deref jexc) != 0:i64)
                break;
            local l_rotatedPointOneNode : i64 = (jm_getPointNode_2__hOS__xGPoint_String this (deref l_rotatedFirstPoint) (PointsDomUtil__uget_ROTATEDPOINTONE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_rotatedPointTwoNode : i64 = (jm_getPointNode_2__hOS__xGPoint_String this (deref l_rotatedSecondPoint) (PointsDomUtil__uget_ROTATEDPOINTTWO this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_lineNode) (deref l_pointOneNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_lineNode) (deref l_pointTwoNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_lineNode) (deref l_rotatedPointOneNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_lineNode) (deref l_rotatedPointTwoNode))
            if ((deref jexc) != 0:i64)
                break;
            l_firstPoint = (deref l_secondPoint)
            l_rotatedFirstPoint = (deref l_rotatedSecondPoint)
            (jm_appendChild_1__hO__xNode (deref l_linesNode) (deref l_lineNode))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_linesNode)
# jsig PointsDomUtil__m_getPointNode_2__pOS__xGPoint_String i64 i64 i64 -> i64
fn PointsDomUtil__m_getPointNode_2__pOS__xGPoint_String (this p_point p_pointName)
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
    local l_xNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_X (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jr_strOfLong (jm_getX_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_xNode) (deref l_xTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_Y (PositionStrings__s_getInstance_0)))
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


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
# jclass LinesGraphicItem extends Object implements GraphicItemInterface
# jfield LinesGraphicItem logUtil commonStrings gameInputStrings treeNode pointTreeNodeVector currentMousePoint fulcrumPoint active theta color points
global LinesGraphicItem__sinit = 0:i64
global LinesGraphicItem__sv_RECT = 0:i64
# jsig LinesGraphicItem__sget_RECT -> i64
fn LinesGraphicItem__sget_RECT ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_RECT)
# jsig LinesGraphicItem__sset_RECT i64 -> i64
fn LinesGraphicItem__sset_RECT (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_RECT = v
    return v
global LinesGraphicItem__sv_ARC = 0:i64
# jsig LinesGraphicItem__sget_ARC -> i64
fn LinesGraphicItem__sget_ARC ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_ARC)
# jsig LinesGraphicItem__sset_ARC i64 -> i64
fn LinesGraphicItem__sset_ARC (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_ARC = v
    return v
global LinesGraphicItem__sv_STRING = 0:i64
# jsig LinesGraphicItem__sget_STRING -> i64
fn LinesGraphicItem__sget_STRING ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_STRING)
# jsig LinesGraphicItem__sset_STRING i64 -> i64
fn LinesGraphicItem__sset_STRING (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_STRING = v
    return v
global LinesGraphicItem__sv_CHAR = 0:i64
# jsig LinesGraphicItem__sget_CHAR -> i64
fn LinesGraphicItem__sget_CHAR ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_CHAR)
# jsig LinesGraphicItem__sset_CHAR i64 -> i64
fn LinesGraphicItem__sset_CHAR (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_CHAR = v
    return v
global LinesGraphicItem__sv_IMAGE = 0:i64
# jsig LinesGraphicItem__sget_IMAGE -> i64
fn LinesGraphicItem__sget_IMAGE ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_IMAGE)
# jsig LinesGraphicItem__sset_IMAGE i64 -> i64
fn LinesGraphicItem__sset_IMAGE (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_IMAGE = v
    return v
global LinesGraphicItem__sv_item = 0:i64
# jsig LinesGraphicItem__sget_item -> i64
fn LinesGraphicItem__sget_item ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_item)
# jsig LinesGraphicItem__sset_item i64 -> i64
fn LinesGraphicItem__sset_item (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_item = v
    return v
global LinesGraphicItem__sv_NAME = 0:i64
# jsig LinesGraphicItem__sget_NAME -> i64
fn LinesGraphicItem__sget_NAME ()
    returning i64
    (LinesGraphicItem__clinit)
    return (deref LinesGraphicItem__sv_NAME)
# jsig LinesGraphicItem__sset_NAME i64 -> i64
fn LinesGraphicItem__sset_NAME (v)
    returning i64
    let v = (jI v)
    (LinesGraphicItem__clinit)
    LinesGraphicItem__sv_NAME = v
    return v
# jsig LinesGraphicItem__clinit -> i64
fn LinesGraphicItem__clinit ()
    returning i64
    if ((deref LinesGraphicItem__sinit) != 0:i64)
        return 0:i64
    LinesGraphicItem__sinit = 1:i64
    (Object__clinit)
    LinesGraphicItem__sv_RECT = (jr_str "rect")
    LinesGraphicItem__sv_ARC = (jr_str "arc")
    LinesGraphicItem__sv_STRING = (jr_str "string")
    LinesGraphicItem__sv_CHAR = (jr_str "char")
    LinesGraphicItem__sv_IMAGE = (jr_str "image")
    LinesGraphicItem__sv_item = 0:i64
    LinesGraphicItem__sv_NAME = (jr_str "Line Tool")
    return 0:i64
# jsig LinesGraphicItem__initFields i64 -> i64
fn LinesGraphicItem__initFields (this)
    returning i64
    let this = (jI this)
    (LinesGraphicItem__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_active this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_theta this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_color this (Color__new_1 (jm_intValue_0 (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__init_0 i64 -> i64
fn LinesGraphicItem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__initFields this)
    (LinesGraphicItem__uset_points this (Points__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (LinesGraphicItem__uset_active this 1:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LinesGraphicItem__uget_logUtil this) (jgetf_EXCEPTION (LinesGraphicItem__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (LinesGraphicItem__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__new_0 -> i64
fn LinesGraphicItem__new_0 ()
    returning i64
    (LinesGraphicItem__clinit)
    local this : i64 = (jnew (deref jcid_LinesGraphicItem) (deref jsize_LinesGraphicItem))
    (LinesGraphicItem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinesGraphicItem__init_1 i64 i64 -> i64
fn LinesGraphicItem__init_1 (this p_linesNode)
    returning i64
    let this = (jI this)
    let p_linesNode = (jI p_linesNode)
    local l_linesNode : i64 = p_linesNode
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__initFields this)
    (LinesGraphicItem__uset_points this (Points__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_active this 0:i64)
    local l_lineNodes : i64 = (jm_getWithoutTextNodes_1__hU (DomHelper__s_getInstance_0) (jm_getChildNodes_0 (deref l_linesNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfLines : i64 = (jm_size_0 (deref l_lineNodes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78886 : bool = true
    loop ()
        if (not (deref jfirst_N78886))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78886 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfLines)))))
            break;
        local l_lineNode : i64 = (jm_get_1__hI (deref l_lineNodes) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointNodes : i64 = (jm_getWithoutTextNodes_1__hU (DomHelper__s_getInstance_0) (jm_getChildNodes_0 (deref l_lineNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointOneNode : i64 = (jm_searchNodeList_2__hSO__xString_BasicArrayList (DomHelper__s_getInstance_0) (jgetf_POINTONE (PointsDomUtil__s_getInstance_0)) (deref l_pointNodes))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPoint_1__hU this (jm_getChildNodes_0 (deref l_pointOneNode)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) == (ji ((deref l_numberOfLines) - 1:i64)))))
            local l_pointTwoNode : i64 = (jm_searchNodeList_2__hSO__xString_BasicArrayList (DomHelper__s_getInstance_0) (jgetf_POINTTWO (PointsDomUtil__s_getInstance_0)) (deref l_pointNodes))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addPoint_1__hU this (jm_getChildNodes_0 (deref l_pointTwoNode)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_numberOfLines) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Lines node does not contain a line")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LinesGraphicItem__new_1 i64 -> i64
fn LinesGraphicItem__new_1 (p_linesNode)
    returning i64
    let p_linesNode = (jI p_linesNode)
    (LinesGraphicItem__clinit)
    local this : i64 = (jnew (deref jcid_LinesGraphicItem) (deref jsize_LinesGraphicItem))
    (LinesGraphicItem__init_1 (deref this) p_linesNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinesGraphicItem__m_init_0 i64 -> i64
fn LinesGraphicItem__m_init_0 (this)
    returning i64
    let this = (jI this)
    (LinesGraphicItem__uset_treeNode this (DefaultMutableTreeNode__new_1 (jr_concat (jgetf_LINES (PointsDomUtil__s_getInstance_0)) (jr_strOfLong (LinesGraphicItem__sget_item)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__sset_item (ji ((LinesGraphicItem__sget_item) + 1:i64)))
    (jm_init_0 (LinesGraphicItem__uget_points this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_pointTreeNodeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_fulcrumPoint this (jm_createXY_2__hII (PointFactory__s_getInstance_0) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_translate_2__pII i64 i64 i64 -> i64
fn LinesGraphicItem__m_translate_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jr_str "Translating: ") (jr_strOf (jm_getPoints_0 (LinesGraphicItem__uget_points this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicGraphicsPipeline : i64 = (BasicGraphicsPipeline__new_1 (jm_getPoints_0 (LinesGraphicItem__uget_points this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_basicGraphicsPipeline) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinesGraphicItem__uset_points this (Points__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoints_1__hU (LinesGraphicItem__uget_points this) (jm_getMatrix_0 (deref l_basicGraphicsPipeline)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_setRotate_1__pD i64 i64 -> i64
fn LinesGraphicItem__m_setRotate_1__pD (this p_theta)
    returning i64
    let this = (jI this)
    let p_theta = (jI p_theta)
    local l_theta : i64 = p_theta
    loop ()
        if (jt (jb ((jf (deref l_theta)) > (jf (jd ((jf (jd 2.0:f64)) * (jf (Math__sget_PI))))))))
            l_theta = (jd ((jf (deref l_theta)) - (jf (jd ((jf (jd 2.0:f64)) * (jf (Math__sget_PI)))))))
            repeat;
        else
            break;
    loop ()
        if (jt (jb ((jf (deref l_theta)) < (jf (jd 0.0:f64)))))
            l_theta = (jd ((jf (deref l_theta)) + (jf (jd ((jf (jd 2.0:f64)) * (jf (Math__sget_PI)))))))
            repeat;
        else
            break;
    (LinesGraphicItem__uset_theta this (deref l_theta))
    return 0:i64
# jsig LinesGraphicItem__m_addRotate_1__pD i64 i64 -> i64
fn LinesGraphicItem__m_addRotate_1__pD (this p_theta)
    returning i64
    let this = (jI this)
    let p_theta = (jI p_theta)
    local l_theta : i64 = p_theta
    (jm_setRotate_1__hD this (jd ((jf (LinesGraphicItem__uget_theta this)) + (jf (deref l_theta)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_setAngle_1__pD i64 i64 -> i64
fn LinesGraphicItem__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setRotate_1__hD this (Math__s_toRadians_1 (deref l_angle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_addAngle_1__pD i64 i64 -> i64
fn LinesGraphicItem__m_addAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setRotate_1__hD this (jd ((jf (LinesGraphicItem__uget_theta this)) + (jf (Math__s_toRadians_1 (deref l_angle))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_getTreeNode_0 i64 -> i64
fn LinesGraphicItem__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return (LinesGraphicItem__uget_treeNode this)
# jsig LinesGraphicItem__m_getName_0 i64 -> i64
fn LinesGraphicItem__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (LinesGraphicItem__sget_NAME)
# jsig LinesGraphicItem__s_getStaticName_0 -> i64
fn LinesGraphicItem__s_getStaticName_0 ()
    returning i64
    (LinesGraphicItem__clinit)
    return (LinesGraphicItem__sget_NAME)
# jsig LinesGraphicItem__m_addPoint_1__pO__xNodeList i64 i64 -> i64
fn LinesGraphicItem__m_addPoint_1__pO__xNodeList (this p_pointNodes)
    returning i64
    let this = (jI this)
    let p_pointNodes = (jI p_pointNodes)
    local l_pointNodes : i64 = p_pointNodes
    local l_list : i64 = (jm_getWithoutTextNodes_1__hO__xNodeList (DomHelper__s_getInstance_0) (deref l_pointNodes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xNode : i64 = (jm_searchNodeList_2__hSO__xString_BasicArrayList (DomHelper__s_getInstance_0) (jgetf_X (PositionStrings__s_getInstance_0)) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xTextNode : i64 = (jm_getFirstChild_0 (deref l_xNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xInteger : i64 = (Integer__new_1 (jm_getNodeValue_0 (deref l_xTextNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yNode : i64 = (jm_searchNodeList_2__hSO__xString_BasicArrayList (DomHelper__s_getInstance_0) (jgetf_Y (PositionStrings__s_getInstance_0)) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yTextNode : i64 = (jm_getFirstChild_0 (deref l_yNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yInteger : i64 = (Integer__new_1 (jm_getNodeValue_0 (deref l_yTextNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_intValue_0 (deref l_xInteger)) (jm_intValue_0 (deref l_yInteger)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_1__hO__xGPoint this (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_addPoint_1__pO__xGPoint i64 i64 -> i64
fn LinesGraphicItem__m_addPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (jm_add_1__hO__xGPoint (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LinesGraphicItem__uget_logUtil this) (jm_toString_0 (deref l_point)) this (jr_str "addPoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xDefaultMutableTreeNode (LinesGraphicItem__uget_pointTreeNodeVector this) (DefaultMutableTreeNode__new_1 (jm_toString_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xDefaultMutableTreeNode (LinesGraphicItem__uget_treeNode this) (jm_get_1__hI (LinesGraphicItem__uget_pointTreeNodeVector this) (ji ((jm_size_0 (LinesGraphicItem__uget_pointTreeNodeVector this)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_removePoint_0 i64 -> i64
fn LinesGraphicItem__m_removePoint_0 (this)
    returning i64
    let this = (jI this)
    local l_point : i64 = 0:i64
    if (jt (jb ((jm_getSize_0 (LinesGraphicItem__uget_points this)) > 0:i64)))
        local l_lastPoint : i64 = (ji ((jm_getSize_0 (LinesGraphicItem__uget_points this)) - 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_point = (jm_removeAt_1__hI (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (deref l_lastPoint))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (ji ((jm_size_0 (LinesGraphicItem__uget_pointTreeNodeVector this)) - 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_index) > 0:i64)))
            (jm_remove_1__hO__xDefaultMutableTreeNode (LinesGraphicItem__uget_treeNode this) (jm_get_1__hI (LinesGraphicItem__uget_pointTreeNodeVector this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_removeAt_1 (LinesGraphicItem__uget_pointTreeNodeVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_point)
# jsig LinesGraphicItem__m_isActive_0 i64 -> i64
fn LinesGraphicItem__m_isActive_0 (this)
    returning i64
    let this = (jI this)
    return (LinesGraphicItem__uget_active this)
# jsig LinesGraphicItem__m_deactivate_0 i64 -> i64
fn LinesGraphicItem__m_deactivate_0 (this)
    returning i64
    let this = (jI this)
    (LinesGraphicItem__uset_active this 0:i64)
    return 0:i64
# jsig LinesGraphicItem__m_activate_0 i64 -> i64
fn LinesGraphicItem__m_activate_0 (this)
    returning i64
    let this = (jI this)
    (LinesGraphicItem__uset_active this 1:i64)
    return 0:i64
# jsig LinesGraphicItem__m_duplicatePoints_1__pO__xBasicArrayList i64 i64 -> i64
fn LinesGraphicItem__m_duplicatePoints_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N82219 : bool = true
    loop ()
        if (not (deref jfirst_N82219))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82219 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_point : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_point) != 0:i64)))
            (jm_add_1__hU (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xDefaultMutableTreeNode (LinesGraphicItem__uget_pointTreeNodeVector this) (DefaultMutableTreeNode__new_1 (jm_toString_0 (deref l_point))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xDefaultMutableTreeNode (LinesGraphicItem__uget_treeNode this) (jm_get_1__hI (LinesGraphicItem__uget_pointTreeNodeVector this) (ji ((jm_size_0 (LinesGraphicItem__uget_pointTreeNodeVector this)) - 1:i64))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_duplicate_0 i64 -> i64
fn LinesGraphicItem__m_duplicate_0 (this)
    returning i64
    let this = (jI this)
    local l_linesGraphicItem : i64 = (LinesGraphicItem__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_duplicatePoints_1__hU (deref l_linesGraphicItem) (jm_getPoints_0 (LinesGraphicItem__uget_points this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_deactivate_0 (deref l_linesGraphicItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_linesGraphicItem)
# jsig LinesGraphicItem__m_getAngle_0 i64 -> i64
fn LinesGraphicItem__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (Math__s_toDegrees_1 (LinesGraphicItem__uget_theta this))
# jsig LinesGraphicItem__m_setFulcrumPoint_1__pO__xGPoint i64 i64 -> i64
fn LinesGraphicItem__m_setFulcrumPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (LinesGraphicItem__uset_fulcrumPoint this (deref l_point))
    return 0:i64
# jsig LinesGraphicItem__m_paint_5__pOOOII__xGraphics_Double_IntegerDimension_int_int i64 i64 i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_paint_5__pOOOII__xGraphics_Double_IntegerDimension_int_int (this p_g p_canvasAngle p_dimension p_x p_y)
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
    loop ()
        local l_graphics : i64 = (deref l_g)
        (jm_setColor_1__hO (deref l_graphics) (LinesGraphicItem__u_getColor_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStroke_1__hO__xBasicStroke (deref l_graphics) (BasicStroke__new_1 (deref l_x)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jm_isActive_0 this)) and (jt (jb ((LinesGraphicItem__uget_currentMousePoint this) != 0:i64))))))
            (jm_add_1__hO (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (LinesGraphicItem__uget_currentMousePoint this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_tempPointVector : i64 = (jm_doTransforms_3__hUOU (PointsUtil__s_getInstance_0) (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (deref l_canvasAngle) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getWidth_0 (deref l_dimension)) (jm_getHeight_0 (deref l_dimension))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jm_isActive_0 this)) and (jt (jb ((LinesGraphicItem__uget_currentMousePoint this) != 0:i64))))))
            (LinesGraphicItem__uset_currentMousePoint this (jm_removeAt_1__hI (jm_getPoints_0 (LinesGraphicItem__uget_points this)) (ji ((jm_getSize_0 (LinesGraphicItem__uget_points this)) - 1:i64))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_size : i64 = (jm_size_0 (deref l_tempPointVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_firstPoint : i64 = 0:i64
        if (jt (jb ((deref l_size) > 0:i64)))
            l_firstPoint = (jm_get_1__hI (deref l_tempPointVector) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_index : i64 = 1:i64
        local jfirst_N83615 : bool = true
        loop ()
            if (not (deref jfirst_N83615))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N83615 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_secondPoint : i64 = (jm_get_1__hI (deref l_tempPointVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawLine_4__hIIII (deref l_graphics) (ji ((ji ((jm_getX_0 (deref l_firstPoint)) * (deref l_x))) - (jidiv (deref l_x) 4:i64))) (ji ((ji ((jm_getY_0 (deref l_firstPoint)) * (deref l_y))) - (jidiv (deref l_y) 4:i64))) (ji ((ji ((jm_getX_0 (deref l_secondPoint)) * (deref l_x))) - (jidiv (deref l_x) 4:i64))) (ji ((ji ((jm_getY_0 (deref l_secondPoint)) * (deref l_y))) - (jidiv (deref l_y) 4:i64))))
            if ((deref jexc) != 0:i64)
                break;
            l_firstPoint = (deref l_secondPoint)
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LinesGraphicItem__uget_logUtil this) (jgetf_EXCEPTION (LinesGraphicItem__uget_commonStrings this)) this (jr_str "mouseMoved") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_toDom_1__pO__xCanvasDom i64 i64 -> i64
fn LinesGraphicItem__m_toDom_1__pO__xCanvasDom (this p_canvasDom)
    returning i64
    let this = (jI this)
    let p_canvasDom = (jI p_canvasDom)
    local l_canvasDom : i64 = p_canvasDom
    return (jm_toDom_2__hOU (PointsDomUtil__s_getInstance_0) (deref l_canvasDom) (jm_getPoints_0 (LinesGraphicItem__uget_points this)))
# jsig LinesGraphicItem__m_isValid_0 i64 -> i64
fn LinesGraphicItem__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isValid_0 (LinesGraphicItem__uget_points this))
# jsig LinesGraphicItem__m_getPointsInterface_0 i64 -> i64
fn LinesGraphicItem__m_getPointsInterface_0 (this)
    returning i64
    let this = (jI this)
    return (LinesGraphicItem__uget_points this)
# jsig LinesGraphicItem__m_setPointsInterface_1__pO__xPoints i64 i64 -> i64
fn LinesGraphicItem__m_setPointsInterface_1__pO__xPoints (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (LinesGraphicItem__uset_points this (deref l_points))
    return 0:i64
# jsig LinesGraphicItem__m_getColor_0 i64 -> i64
fn LinesGraphicItem__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (LinesGraphicItem__uget_color this)
# jsig LinesGraphicItem__m_setColor_1__pO__xColor i64 i64 -> i64
fn LinesGraphicItem__m_setColor_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (LinesGraphicItem__uset_color this (deref l_color))
    return 0:i64
# jsig LinesGraphicItem__m_mouseClicked_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_mouseClicked_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_x p_y)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        local l_mousePoint : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jgetf_x (jm_getPoint_0 (deref l_mouseEvent))) (jgetf_y (jm_getPoint_0 (deref l_mouseEvent))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (((jm_getModifiers_0 (deref l_mouseEvent)) & (jgetf_BUTTON1_MASK (deref l_mouseEvent))) == (jgetf_BUTTON1_MASK (deref l_mouseEvent)))))
            local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jidiv (jm_getX_0 (deref l_mousePoint)) (deref l_x)) (jidiv (jm_getY_0 (deref l_mousePoint)) (deref l_y)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jr_str "Line Point Added: ") (jm_toString_0 (deref l_point))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addPoint_1__hO__xGPoint this (deref l_point))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb (((jm_getModifiers_0 (deref l_mouseEvent)) & (jgetf_BUTTON3_MASK (deref l_mouseEvent))) == (jgetf_BUTTON3_MASK (deref l_mouseEvent)))))
                (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Line Point Removed"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removePoint_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (LinesGraphicItem__uset_currentMousePoint this (deref l_mousePoint))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LinesGraphicItem__uget_logUtil this) (jgetf_EXCEPTION (LinesGraphicItem__uget_commonStrings this)) this (jr_str "mouseMoved") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_mouseEntered_1__pO__xMouseEvent i64 i64 -> i64
fn LinesGraphicItem__m_mouseEntered_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    return 0:i64
# jsig LinesGraphicItem__m_mouseExited_1__pO__xMouseEvent i64 i64 -> i64
fn LinesGraphicItem__m_mouseExited_1__pO__xMouseEvent (this p_mouseEvent)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    local l_mouseEvent : i64 = p_mouseEvent
    return 0:i64
# jsig LinesGraphicItem__m_mousePressed_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_mousePressed_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    return 0:i64
# jsig LinesGraphicItem__m_mouseReleased_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_mouseReleased_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    return 0:i64
# jsig LinesGraphicItem__m_mouseDragged_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_mouseDragged_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_xPixelsPerCell = (jI p_xPixelsPerCell)
    let p_yPixelsPerCell = (jI p_yPixelsPerCell)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_xPixelsPerCell : i64 = p_xPixelsPerCell
    local l_yPixelsPerCell : i64 = p_yPixelsPerCell
    return 0:i64
# jsig LinesGraphicItem__m_mouseMoved_3__pOII__xMouseEvent_int_int i64 i64 i64 i64 -> i64
fn LinesGraphicItem__m_mouseMoved_3__pOII__xMouseEvent_int_int (this p_mouseEvent p_x p_y)
    returning i64
    let this = (jI this)
    let p_mouseEvent = (jI p_mouseEvent)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_mouseEvent : i64 = p_mouseEvent
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        local l_mousePoint : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jgetf_x (jm_getPoint_0 (deref l_mouseEvent))) (jgetf_y (jm_getPoint_0 (deref l_mouseEvent))))
        if ((deref jexc) != 0:i64)
            break;
        local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jidiv (jm_getX_0 (deref l_mousePoint)) (deref l_x)) (jidiv (jm_getY_0 (deref l_mousePoint)) (deref l_y)))
        if ((deref jexc) != 0:i64)
            break;
        (LinesGraphicItem__uset_currentMousePoint this (deref l_point))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LinesGraphicItem__uget_logUtil this) (jgetf_EXCEPTION (LinesGraphicItem__uget_commonStrings this)) this (jr_str "mouseMoved") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn LinesGraphicItem__m_keyPressed_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    loop ()
        local l_keyCode : i64 = (jm_getKeyCode_0 (deref l_keyEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_keyCode) == (jgetf_VK_ESCAPE (deref l_keyEvent)))))
            (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Deactivated"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_deactivate_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_keyCode) == (jgetf_VK_UP (deref l_keyEvent)))))
                (jm_translate_2__hII this 0:i64 -1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((deref l_keyCode) == (jgetf_VK_DOWN (deref l_keyEvent)))))
                    (jm_translate_2__hII this 0:i64 1:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((deref l_keyCode) == (jgetf_VK_LEFT (deref l_keyEvent)))))
                        (jm_translate_2__hII this -1:i64 0:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((deref l_keyCode) == (jgetf_VK_RIGHT (deref l_keyEvent)))))
                            (jm_translate_2__hII this 1:i64 0:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (LinesGraphicItem__uget_logUtil this) (jgetf_EXCEPTION (LinesGraphicItem__uget_commonStrings this)) this (jgetf_KEY_PRESSED (LinesGraphicItem__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinesGraphicItem__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn LinesGraphicItem__m_keyReleased_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig LinesGraphicItem__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn LinesGraphicItem__m_keyTyped_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64


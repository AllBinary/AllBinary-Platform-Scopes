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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathFindingNode extends Object
# jfield PathFindingNode parent geographicMapCellPosition
global PathFindingNode__sinit = 0:i64
# jsig PathFindingNode__clinit -> i64
fn PathFindingNode__clinit ()
    returning i64
    if ((deref PathFindingNode__sinit) != 0:i64)
        return 0:i64
    PathFindingNode__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PathFindingNode__initFields i64 -> i64
fn PathFindingNode__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingNode__uset_parent this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNode__uset_geographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNode__init_2 i64 i64 i64 -> i64
fn PathFindingNode__init_2 (this p_parent p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_parent : i64 = p_parent
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNode__initFields this)
    (PathFindingNode__uset_parent this (deref l_parent))
    (jm_setGeographicMapCellPositionP_1__hO__xGeographicMapCellPosition this (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((PathFindingNode__uget_geographicMapCellPosition this) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        (jthrow (Exception__new_1 (jr_str "No GeographicMapCellPosition")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PathFindingNode__new_2 i64 i64 -> i64
fn PathFindingNode__new_2 (p_parent p_geographicMapCellPosition)
    returning i64
    let p_parent = (jI p_parent)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    (PathFindingNode__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNode) (deref jsize_PathFindingNode))
    (PathFindingNode__init_2 (deref this) p_parent p_geographicMapCellPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingNode__m_getParentP_0 i64 -> i64
fn PathFindingNode__m_getParentP_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingNode__uget_parent this)
# jsig PathFindingNode__m_setGeographicMapCellPositionP_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn PathFindingNode__m_setGeographicMapCellPositionP_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (PathFindingNode__uset_geographicMapCellPosition this (deref l_geographicMapCellPosition))
    return 0:i64
# jsig PathFindingNode__m_toString_0 i64 -> i64
fn PathFindingNode__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Path: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PathFindingNode__uget_geographicMapCellPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathFindingNode : i64 = (jm_getParentP_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_pathFindingNode) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_geographicMapCellPosition (deref l_pathFindingNode))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            l_pathFindingNode = (jm_getParentP_0 (deref l_pathFindingNode))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


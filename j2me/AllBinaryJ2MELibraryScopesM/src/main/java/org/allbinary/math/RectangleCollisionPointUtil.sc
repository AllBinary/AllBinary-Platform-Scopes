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
# jpackage org.allbinary.math
# jclass RectangleCollisionPointUtil extends Object
global RectangleCollisionPointUtil__sinit = 0:i64
# jsig RectangleCollisionPointUtil__clinit -> i64
fn RectangleCollisionPointUtil__clinit ()
    returning i64
    if ((deref RectangleCollisionPointUtil__sinit) != 0:i64)
        return 0:i64
    RectangleCollisionPointUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RectangleCollisionPointUtil__initFields i64 -> i64
fn RectangleCollisionPointUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleCollisionPointUtil__init_0 i64 -> i64
fn RectangleCollisionPointUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RectangleCollisionPointUtil__initFields this)
    return 0:i64
# jsig RectangleCollisionPointUtil__new_0 -> i64
fn RectangleCollisionPointUtil__new_0 ()
    returning i64
    (RectangleCollisionPointUtil__clinit)
    local this : i64 = (jnew (deref jcid_RectangleCollisionPointUtil) (deref jsize_RectangleCollisionPointUtil))
    (RectangleCollisionPointUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleCollisionPointUtil__s_allPointsInside_5__pIIIIO i64 i64 i64 i64 i64 -> i64
fn RectangleCollisionPointUtil__s_allPointsInside_5__pIIIIO (p_rectX1 p_rectY1 p_rectX2 p_rectY2 p_list)
    returning i64
    let p_rectX1 = (jI p_rectX1)
    let p_rectY1 = (jI p_rectY1)
    let p_rectX2 = (jI p_rectX2)
    let p_rectY2 = (jI p_rectY2)
    let p_list = (jI p_list)
    (RectangleCollisionPointUtil__clinit)
    local l_rectX1 : i64 = p_rectX1
    local l_rectY1 : i64 = p_rectY1
    local l_rectX2 : i64 = p_rectX2
    local l_rectY2 : i64 = p_rectY2
    local l_list : i64 = p_list
    local l_rectangleCollisionUtil : i64 = (RectangleCollisionUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N66480 : bool = true
    loop ()
        jfirst_N66480 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_point = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isInside_6__hIIIIII (deref l_rectangleCollisionUtil) (deref l_rectX1) (deref l_rectY1) (deref l_rectX2) (deref l_rectY2) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig RectangleCollisionPointUtil__s_allPointsInsideCell_7__pIIIIOII i64 i64 i64 i64 i64 i64 i64 -> i64
fn RectangleCollisionPointUtil__s_allPointsInsideCell_7__pIIIIOII (p_rectX1 p_rectY1 p_rectX2 p_rectY2 p_list p_xCellSize p_yCellSize)
    returning i64
    let p_rectX1 = (jI p_rectX1)
    let p_rectY1 = (jI p_rectY1)
    let p_rectX2 = (jI p_rectX2)
    let p_rectY2 = (jI p_rectY2)
    let p_list = (jI p_list)
    let p_xCellSize = (jI p_xCellSize)
    let p_yCellSize = (jI p_yCellSize)
    (RectangleCollisionPointUtil__clinit)
    local l_rectX1 : i64 = p_rectX1
    local l_rectY1 : i64 = p_rectY1
    local l_rectX2 : i64 = p_rectX2
    local l_rectY2 : i64 = p_rectY2
    local l_list : i64 = p_list
    local l_xCellSize : i64 = p_xCellSize
    local l_yCellSize : i64 = p_yCellSize
    local l_rectangleCollisionUtil : i64 = (RectangleCollisionUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N66902 : bool = true
    loop ()
        jfirst_N66902 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_point = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isInside_6__hIIIIII (deref l_rectangleCollisionUtil) (deref l_rectX1) (deref l_rectY1) (deref l_rectX2) (deref l_rectY2) (ji ((jm_getX_0 (deref l_point)) * (deref l_xCellSize))) (ji ((jm_getY_0 (deref l_point)) * (deref l_yCellSize))))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64


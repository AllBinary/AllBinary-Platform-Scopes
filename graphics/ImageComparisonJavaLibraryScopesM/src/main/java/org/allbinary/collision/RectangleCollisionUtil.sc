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
# jpackage org.allbinary.collision
# jclass RectangleCollisionUtil extends Object
global RectangleCollisionUtil__sinit = 0:i64
# jsig RectangleCollisionUtil__clinit -> i64
fn RectangleCollisionUtil__clinit ()
    returning i64
    if ((deref RectangleCollisionUtil__sinit) != 0:i64)
        return 0:i64
    RectangleCollisionUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RectangleCollisionUtil__initFields i64 -> i64
fn RectangleCollisionUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleCollisionUtil__init_0 i64 -> i64
fn RectangleCollisionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RectangleCollisionUtil__initFields this)
    return 0:i64
# jsig RectangleCollisionUtil__new_0 -> i64
fn RectangleCollisionUtil__new_0 ()
    returning i64
    (RectangleCollisionUtil__clinit)
    local this : i64 = (jnew (deref jcid_RectangleCollisionUtil) (deref jsize_RectangleCollisionUtil))
    (RectangleCollisionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleCollisionUtil__s_isCollision_2__pOO__xRectangle_GPoint i64 i64 -> i64
fn RectangleCollisionUtil__s_isCollision_2__pOO__xRectangle_GPoint (p_rectangle p_point)
    returning i64
    let p_rectangle = (jI p_rectangle)
    let p_point = (jI p_point)
    (RectangleCollisionUtil__clinit)
    local l_rectangle : i64 = p_rectangle
    local l_point : i64 = p_point
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getX_0 (deref l_point)) > (ji ((jgetf_x (deref l_rectangle)) + (jm_getWidth_0 (deref l_rectangle))))))) or (jt (jb ((jm_getY_0 (deref l_point)) > (ji ((jgetf_y (deref l_rectangle)) + (jm_getHeight_0 (deref l_rectangle)))))))))) or (jt (jb ((jm_getX_0 (deref l_point)) < (jgetf_x (deref l_rectangle)))))))) or (jt (jb ((jm_getY_0 (deref l_point)) < (jgetf_y (deref l_rectangle))))))))
        return 0:i64
    else
        return 1:i64
# jsig RectangleCollisionUtil__s_isCollision_2__pOO__xRectangle_Rectangle i64 i64 -> i64
fn RectangleCollisionUtil__s_isCollision_2__pOO__xRectangle_Rectangle (p_rectangle1 p_rectangle2)
    returning i64
    let p_rectangle1 = (jI p_rectangle1)
    let p_rectangle2 = (jI p_rectangle2)
    (RectangleCollisionUtil__clinit)
    local l_rectangle1 : i64 = p_rectangle1
    local l_rectangle2 : i64 = p_rectangle2
    return (RectangleCollisionUtil__s_isCollision_8__hIIIIIIII (jgetf_x (deref l_rectangle1)) (jgetf_y (deref l_rectangle1)) (ji ((jgetf_x (deref l_rectangle1)) + (jgetf_width (deref l_rectangle1)))) (ji ((jgetf_y (deref l_rectangle1)) + (jgetf_height (deref l_rectangle1)))) (jgetf_x (deref l_rectangle2)) (jgetf_y (deref l_rectangle2)) (ji ((jgetf_x (deref l_rectangle2)) + (jgetf_width (deref l_rectangle2)))) (ji ((jgetf_y (deref l_rectangle2)) + (jgetf_height (deref l_rectangle2)))))
# jsig RectangleCollisionUtil__s_isCollision_8__pIIIIIIII i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RectangleCollisionUtil__s_isCollision_8__pIIIIIIII (p_rectX1 p_rectY1 p_rectX2 p_rectY2 p_rect2X1 p_rect2Y1 p_rect2X2 p_rect2Y2)
    returning i64
    let p_rectX1 = (jI p_rectX1)
    let p_rectY1 = (jI p_rectY1)
    let p_rectX2 = (jI p_rectX2)
    let p_rectY2 = (jI p_rectY2)
    let p_rect2X1 = (jI p_rect2X1)
    let p_rect2Y1 = (jI p_rect2Y1)
    let p_rect2X2 = (jI p_rect2X2)
    let p_rect2Y2 = (jI p_rect2Y2)
    (RectangleCollisionUtil__clinit)
    local l_rectX1 : i64 = p_rectX1
    local l_rectY1 : i64 = p_rectY1
    local l_rectX2 : i64 = p_rectX2
    local l_rectY2 : i64 = p_rectY2
    local l_rect2X1 : i64 = p_rect2X1
    local l_rect2Y1 : i64 = p_rect2Y1
    local l_rect2X2 : i64 = p_rect2X2
    local l_rect2Y2 : i64 = p_rect2Y2
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_rect2X1) >= (deref l_rectX2)))) or (jt (jb ((deref l_rect2Y1) >= (deref l_rectY2))))))) or (jt (jb ((deref l_rect2X2) <= (deref l_rectX1))))))) or (jt (jb ((deref l_rect2Y2) <= (deref l_rectY1)))))))
        return 0:i64
    else
        return 1:i64


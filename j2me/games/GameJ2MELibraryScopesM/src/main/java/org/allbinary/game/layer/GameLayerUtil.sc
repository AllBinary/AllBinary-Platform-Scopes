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
# jpackage org.allbinary.game.layer
# jclass GameLayerUtil extends Object
global GameLayerUtil__sinit = 0:i64
# jsig GameLayerUtil__clinit -> i64
fn GameLayerUtil__clinit ()
    returning i64
    if ((deref GameLayerUtil__sinit) != 0:i64)
        return 0:i64
    GameLayerUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameLayerUtil__initFields i64 -> i64
fn GameLayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameLayerUtil__init_0 i64 -> i64
fn GameLayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameLayerUtil__initFields this)
    return 0:i64
# jsig GameLayerUtil__new_0 -> i64
fn GameLayerUtil__new_0 ()
    returning i64
    (GameLayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameLayerUtil) (deref jsize_GameLayerUtil))
    (GameLayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameLayerUtil__s_isOnScreen_1__pO i64 -> i64
fn GameLayerUtil__s_isOnScreen_1__pO (p_layer)
    returning i64
    let p_layer = (jI p_layer)
    (GameLayerUtil__clinit)
    local l_layer : i64 = p_layer
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewPosition : i64 = (jm_getViewPosition_0 (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameLayerUtil__s_isInside_8__hIIIIIIII (jm_getX_0 (deref l_viewPosition)) (jm_getY_0 (deref l_viewPosition)) (jm_getX2_0 (deref l_viewPosition)) (jm_getY2_0 (deref l_viewPosition)) 0:i64 0:i64 (jm_getLastWidth_0 (deref l_displayInfo)) (jm_getLastHeight_0 (deref l_displayInfo)))
# jsig GameLayerUtil__s_isInside_8__pIIIIIIII i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GameLayerUtil__s_isInside_8__pIIIIIIII (p_rectX1 p_rectY1 p_rectX2 p_rectY2 p_rect2X1 p_rect2Y1 p_rect2X2 p_rect2Y2)
    returning i64
    let p_rectX1 = (jI p_rectX1)
    let p_rectY1 = (jI p_rectY1)
    let p_rectX2 = (jI p_rectX2)
    let p_rectY2 = (jI p_rectY2)
    let p_rect2X1 = (jI p_rect2X1)
    let p_rect2Y1 = (jI p_rect2Y1)
    let p_rect2X2 = (jI p_rect2X2)
    let p_rect2Y2 = (jI p_rect2Y2)
    (GameLayerUtil__clinit)
    local l_rectX1 : i64 = p_rectX1
    local l_rectY1 : i64 = p_rectY1
    local l_rectX2 : i64 = p_rectX2
    local l_rectY2 : i64 = p_rectY2
    local l_rect2X1 : i64 = p_rect2X1
    local l_rect2Y1 : i64 = p_rect2Y1
    local l_rect2X2 : i64 = p_rect2X2
    local l_rect2Y2 : i64 = p_rect2Y2
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_rectX1) > (deref l_rect2X1)))) and (jt (jb ((deref l_rectX2) < (deref l_rect2X2))))))) and (jt (jb ((deref l_rectY1) > (deref l_rect2Y1))))))) and (jt (jb ((deref l_rectY2) < (deref l_rect2Y2)))))))
        return 1:i64
    else
        return 0:i64


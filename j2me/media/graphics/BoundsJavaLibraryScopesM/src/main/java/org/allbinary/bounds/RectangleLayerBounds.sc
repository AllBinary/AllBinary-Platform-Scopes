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
# jpackage org.allbinary.bounds
# jclass RectangleLayerBounds extends LayerBounds
global RectangleLayerBounds__sinit = 0:i64
# jsig RectangleLayerBounds__clinit -> i64
fn RectangleLayerBounds__clinit ()
    returning i64
    if ((deref RectangleLayerBounds__sinit) != 0:i64)
        return 0:i64
    RectangleLayerBounds__sinit = 1:i64
    (LayerBounds__clinit)
    return 0:i64
# jsig RectangleLayerBounds__initFields i64 -> i64
fn RectangleLayerBounds__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleLayerBounds__init_1 i64 i64 -> i64
fn RectangleLayerBounds__init_1 (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (LayerBounds__init_1 this (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RectangleLayerBounds__initFields this)
    return 0:i64
# jsig RectangleLayerBounds__new_1 i64 -> i64
fn RectangleLayerBounds__new_1 (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (RectangleLayerBounds__clinit)
    local this : i64 = (jnew (deref jcid_RectangleLayerBounds) (deref jsize_RectangleLayerBounds))
    (RectangleLayerBounds__init_1 (deref this) p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleLayerBounds__m_visit_1__pO__xBoundsVisitorInterface i64 i64 -> i64
fn RectangleLayerBounds__m_visit_1__pO__xBoundsVisitorInterface (this p_boundsVisitorInterface)
    returning i64
    let this = (jI this)
    let p_boundsVisitorInterface = (jI p_boundsVisitorInterface)
    local l_boundsVisitorInterface : i64 = p_boundsVisitorInterface
    if (jt (jb ((jm_getX_0 (deref l_boundsVisitorInterface)) > (jm_getMaxX_0 (RectangleLayerBounds__uget_rectangle this)))))
        (jm_maxX_0 (deref l_boundsVisitorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getY_0 (deref l_boundsVisitorInterface)) > (jm_getMaxY_0 (RectangleLayerBounds__uget_rectangle this)))))
        (jm_maxY_0 (deref l_boundsVisitorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getX_0 (deref l_boundsVisitorInterface)) < (jm_getX_0 (jm_getPoint_0 (RectangleLayerBounds__uget_rectangle this))))))
        (jm_minX_0 (deref l_boundsVisitorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getY_0 (deref l_boundsVisitorInterface)) < (jm_getY_0 (jm_getPoint_0 (RectangleLayerBounds__uget_rectangle this))))))
        (jm_minY_0 (deref l_boundsVisitorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


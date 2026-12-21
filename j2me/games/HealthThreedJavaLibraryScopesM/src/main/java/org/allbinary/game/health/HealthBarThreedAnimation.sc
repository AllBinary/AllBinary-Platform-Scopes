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
# jpackage org.allbinary.game.health
# jclass HealthBarThreedAnimation extends HealthBarAnimation
# jfield HealthBarThreedAnimation rectangle basicColorFactory object3dProcessor
global HealthBarThreedAnimation__sinit = 0:i64
# jsig HealthBarThreedAnimation__clinit -> i64
fn HealthBarThreedAnimation__clinit ()
    returning i64
    if ((deref HealthBarThreedAnimation__sinit) != 0:i64)
        return 0:i64
    HealthBarThreedAnimation__sinit = 1:i64
    (HealthBarAnimation__clinit)
    return 0:i64
# jsig HealthBarThreedAnimation__initFields i64 -> i64
fn HealthBarThreedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (HealthBarThreedAnimation__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarThreedAnimation__uset_object3dProcessor this (jm_getInstanceObject3dProcessor_0 (Object3dProcessorUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarThreedAnimation__init_2 i64 i64 i64 -> i64
fn HealthBarThreedAnimation__init_2 (this p_layerInterface p_location)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    local l_layerInterface : i64 = p_layerInterface
    local l_location : i64 = p_location
    (HealthBarAnimation__init_2 this (deref l_layerInterface) (deref l_location))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarThreedAnimation__initFields this)
    (HealthBarThreedAnimation__uset_basicColor this (jgetf_GREEN (HealthBarThreedAnimation__uget_basicColorFactory this)))
    (HealthBarThreedAnimation__uset_colorP this (jm_intValue_0 (HealthBarThreedAnimation__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarThreedAnimation__uset_rectangle this (Rectangle__new_5 0:i64 0:i64 1:i64 1:i64 (HealthBarThreedAnimation__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDoubleSidedEnabled_1__hZ (HealthBarThreedAnimation__uget_rectangle this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setNormalsEnabled_1__hZ (HealthBarThreedAnimation__uget_rectangle this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTexturesEnabled_1__hZ (HealthBarThreedAnimation__uget_rectangle this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarThreedAnimation__new_2 i64 i64 -> i64
fn HealthBarThreedAnimation__new_2 (p_layerInterface p_location)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    (HealthBarThreedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_HealthBarThreedAnimation) (deref jsize_HealthBarThreedAnimation))
    (HealthBarThreedAnimation__init_2 (deref this) p_layerInterface p_location)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBarThreedAnimation__m_updateColor_0 i64 -> i64
fn HealthBarThreedAnimation__m_updateColor_0 (this)
    returning i64
    let this = (jI this)
    local l_colorBufferList : i64 = (jm_getColor4BufferList_0 (jm_getVertices_0 (HealthBarThreedAnimation__uget_rectangle this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_colorBufferList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (deref l_size)
    local jfirst_N73516 : bool = true
    loop ()
        jfirst_N73516 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_set_2__hIU (deref l_colorBufferList) (deref l_index) (HealthBarThreedAnimation__uget_basicColor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarThreedAnimation__m_updateSize_0 i64 -> i64
fn HealthBarThreedAnimation__m_updateSize_0 (this)
    returning i64
    let this = (jI this)
    local l_number3dBufferList : i64 = (jm_getPointsOnFacesNumber3dBufferList_0 (jm_getVertices_0 (HealthBarThreedAnimation__uget_rectangle this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (HealthBarThreedAnimation__uget_x2 this)
    local l_height : i64 = (ji ((HealthBarThreedAnimation__uget_thickness this) * 2:i64))
    local l_segsH : i64 = 1:i64
    local l_segsW : i64 = 1:i64
    local l_row : i64 = 0:i64
    local l_col : i64 = 0:i64
    local l_w : i64 = (jd2f (jl2d (jidiv (deref l_width) (deref l_segsW))))
    local l_h : i64 = (jd2f (jl2d (jidiv (deref l_height) (deref l_segsH))))
    local l_width5 : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) / (jf (jd 2.0:f64)))))
    local l_height5 : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) / (jf (jd 2.0:f64)))))
    local l_index : i64 = 0:i64
    l_row = 0:i64
    local jfirst_N74079 : bool = true
    loop ()
        if (not (deref jfirst_N74079))
            l_row = (ji ((deref l_row) + 1:i64))
            _;
        jfirst_N74079 = false
        if (not (jt (jb ((deref l_row) <= (deref l_segsH)))))
            break;
        l_col = 0:i64
        local jfirst_N74087 : bool = true
        loop ()
            if (not (deref jfirst_N74087))
                l_col = (ji ((deref l_col) + 1:i64))
                _;
            jfirst_N74087 = false
            if (not (jt (jb ((deref l_col) <= (deref l_segsW)))))
                break;
            (jm_set_4__hIDDD (deref l_number3dBufferList) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (jd2f (jd ((jf (jd2f (jd ((jf (jd2f (jl2d (deref l_col)))) * (jf (deref l_w)))))) - (jf (deref l_width5))))) (jd2f (jd ((jf (jd2f (jd ((jf (jd2f (jl2d (deref l_row)))) * (jf (deref l_h)))))) - (jf (deref l_height5))))) (jd 0.0:f64))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarThreedAnimation__m_onHealthChange_1__pI i64 i64 -> i64
fn HealthBarThreedAnimation__m_onHealthChange_1__pI (this p_newX2)
    returning i64
    let this = (jI this)
    let p_newX2 = (jI p_newX2)
    local l_newX2 : i64 = p_newX2
    (HealthBarAnimation__m_onHealthChange_1__hI this (deref l_newX2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateColor_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateSize_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarThreedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn HealthBarThreedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_openGLESGraphics : i64 = (deref l_graphics)
    local l_gl : i64 = (jm_getGl10_0 (deref l_openGLESGraphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewPosition : i64 = (jm_getViewPosition_0 (HealthBarThreedAnimation__uget_allbinaryLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionNumber3d : i64 = (jm_getPosition_0 (HealthBarThreedAnimation__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_x (deref l_positionNumber3d) (jd (0.0:f64 - (jf (jd2f (jl2d (jm_getX_0 (deref l_viewPosition))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_z (deref l_positionNumber3d) (jd (0.0:f64 - (jf (jd2f (jl2d (jm_getY_0 (deref l_viewPosition))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_y (deref l_positionNumber3d) (jd2f (jl2d (ji ((jm_getZ_0 (deref l_viewPosition)) + (jm_getHeight_0 (HealthBarThreedAnimation__uget_allbinaryLayer this)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawObject_2__hOO (HealthBarThreedAnimation__uget_object3dProcessor this) (deref l_gl) (HealthBarThreedAnimation__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


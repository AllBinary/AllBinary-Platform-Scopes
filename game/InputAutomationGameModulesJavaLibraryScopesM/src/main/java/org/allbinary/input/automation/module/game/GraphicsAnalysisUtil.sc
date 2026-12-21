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
# jpackage org.allbinary.input.automation.module.game
# jclass GraphicsAnalysisUtil extends Object
global GraphicsAnalysisUtil__sinit = 0:i64
global GraphicsAnalysisUtil__sv_MAX = 0:i64
# jsig GraphicsAnalysisUtil__sget_MAX -> i64
fn GraphicsAnalysisUtil__sget_MAX ()
    returning i64
    (GraphicsAnalysisUtil__clinit)
    return (deref GraphicsAnalysisUtil__sv_MAX)
# jsig GraphicsAnalysisUtil__sset_MAX i64 -> i64
fn GraphicsAnalysisUtil__sset_MAX (v)
    returning i64
    let v = (jI v)
    (GraphicsAnalysisUtil__clinit)
    GraphicsAnalysisUtil__sv_MAX = v
    return v
# jsig GraphicsAnalysisUtil__clinit -> i64
fn GraphicsAnalysisUtil__clinit ()
    returning i64
    if ((deref GraphicsAnalysisUtil__sinit) != 0:i64)
        return 0:i64
    GraphicsAnalysisUtil__sinit = 1:i64
    (Object__clinit)
    GraphicsAnalysisUtil__sv_MAX = 122:i64
    return 0:i64
# jsig GraphicsAnalysisUtil__initFields i64 -> i64
fn GraphicsAnalysisUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GraphicsAnalysisUtil__init_0 i64 -> i64
fn GraphicsAnalysisUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsAnalysisUtil__initFields this)
    return 0:i64
# jsig GraphicsAnalysisUtil__new_0 -> i64
fn GraphicsAnalysisUtil__new_0 ()
    returning i64
    (GraphicsAnalysisUtil__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsAnalysisUtil) (deref jsize_GraphicsAnalysisUtil))
    (GraphicsAnalysisUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicsAnalysisUtil__s_getNominator_4__pOOOO i64 i64 i64 i64 -> i64
fn GraphicsAnalysisUtil__s_getNominator_4__pOOOO (p_bufferedImage p_min_x p_max_x p_y)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_min_x = (jI p_min_x)
    let p_max_x = (jI p_max_x)
    let p_y = (jI p_y)
    (GraphicsAnalysisUtil__clinit)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_min_x : i64 = p_min_x
    local l_max_x : i64 = p_max_x
    local l_y : i64 = p_y
    local l_index : i64 = (jm_intValue_0 (deref l_max_x))
    local jfirst_N67176 : bool = true
    loop ()
        if (not (deref jfirst_N67176))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67176 = false
        if (not (jt (jb ((deref l_index) > (jm_intValue_0 (deref l_min_x))))))
            break;
        local l_colorInteger : i64 = (Integer__s_valueOf_1__hU (jm_getRGB_2__hII (deref l_bufferedImage) (deref l_index) (jm_intValue_0 (deref l_y))))
        if ((deref jexc) != 0:i64)
            break;
        local l_automaticCacheInterface : i64 = (ColorCacheFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_colorCacheable : i64 = (jm_get_1__hO__xInteger (deref l_automaticCacheInterface) (deref l_colorInteger))
        if ((deref jexc) != 0:i64)
            break;
        local l_color : i64 = (jm_getColor_0 (deref l_colorCacheable))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getRed_0 (deref l_color)) < (GraphicsAnalysisUtil__sget_MAX)))) and (jt (jb ((jm_getGreen_0 (deref l_color)) < (GraphicsAnalysisUtil__sget_MAX))))))) and (jt (jb ((jm_getBlue_0 (deref l_color)) < (GraphicsAnalysisUtil__sget_MAX)))))))
            _;
        else
            return (jl2d (ji ((deref l_index) - (jm_intValue_0 (deref l_min_x)))))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jd 0.0:f64)


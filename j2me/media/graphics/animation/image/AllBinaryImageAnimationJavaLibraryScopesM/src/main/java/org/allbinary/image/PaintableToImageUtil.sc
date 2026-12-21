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
# jpackage org.allbinary.image
# jclass PaintableToImageUtil extends Object
global PaintableToImageUtil__sinit = 0:i64
global PaintableToImageUtil__sv_instance = 0:i64
# jsig PaintableToImageUtil__sget_instance -> i64
fn PaintableToImageUtil__sget_instance ()
    returning i64
    (PaintableToImageUtil__clinit)
    return (deref PaintableToImageUtil__sv_instance)
# jsig PaintableToImageUtil__sset_instance i64 -> i64
fn PaintableToImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaintableToImageUtil__clinit)
    PaintableToImageUtil__sv_instance = v
    return v
# jsig PaintableToImageUtil__clinit -> i64
fn PaintableToImageUtil__clinit ()
    returning i64
    if ((deref PaintableToImageUtil__sinit) != 0:i64)
        return 0:i64
    PaintableToImageUtil__sinit = 1:i64
    (Object__clinit)
    PaintableToImageUtil__sv_instance = (PaintableToImageUtil__new_0)
    return 0:i64
# jsig PaintableToImageUtil__initFields i64 -> i64
fn PaintableToImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaintableToImageUtil__init_0 i64 -> i64
fn PaintableToImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PaintableToImageUtil__initFields this)
# jsig PaintableToImageUtil__new_0 -> i64
fn PaintableToImageUtil__new_0 ()
    returning i64
    (PaintableToImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_PaintableToImageUtil) (deref jsize_PaintableToImageUtil))
    (PaintableToImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaintableToImageUtil__s_getImage_3__pOII i64 i64 i64 -> i64
fn PaintableToImageUtil__s_getImage_3__pOII (p_paintableInterface p_width p_height)
    returning i64
    let p_paintableInterface = (jI p_paintableInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (PaintableToImageUtil__clinit)
    local l_paintableInterface : i64 = p_paintableInterface
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_image : i64 = (jm_get_3__hSII (GameFeatureImageCacheFactory__s_getInstance_0) (jr_classNameOf (PaintableToImageUtil__sget_instance)) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_getGraphics_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (deref l_paintableInterface) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)


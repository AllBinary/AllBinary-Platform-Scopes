#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass AnimationFactoryImageScaleUtil extends Object
# jfield AnimationFactoryImageScaleUtil imageScaleUtil
global AnimationFactoryImageScaleUtil__sinit = 0:i64
global AnimationFactoryImageScaleUtil__sv_instance = 0:i64
# jsig AnimationFactoryImageScaleUtil__sget_instance -> i64
fn AnimationFactoryImageScaleUtil__sget_instance ()
    returning i64
    (AnimationFactoryImageScaleUtil__clinit)
    return (deref AnimationFactoryImageScaleUtil__sv_instance)
# jsig AnimationFactoryImageScaleUtil__sset_instance i64 -> i64
fn AnimationFactoryImageScaleUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnimationFactoryImageScaleUtil__clinit)
    AnimationFactoryImageScaleUtil__sv_instance = v
    return v
# jsig AnimationFactoryImageScaleUtil__clinit -> i64
fn AnimationFactoryImageScaleUtil__clinit ()
    returning i64
    if ((deref AnimationFactoryImageScaleUtil__sinit) != 0:i64)
        return 0:i64
    AnimationFactoryImageScaleUtil__sinit = 1:i64
    (Object__clinit)
    AnimationFactoryImageScaleUtil__sv_instance = (AnimationFactoryImageScaleUtil__new_0)
    return 0:i64
# jsig AnimationFactoryImageScaleUtil__initFields i64 -> i64
fn AnimationFactoryImageScaleUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AnimationFactoryImageScaleUtil__uset_imageScaleUtil this (ImageJ2MEScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnimationFactoryImageScaleUtil__init_0 i64 -> i64
fn AnimationFactoryImageScaleUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationFactoryImageScaleUtil__initFields this)
# jsig AnimationFactoryImageScaleUtil__new_0 -> i64
fn AnimationFactoryImageScaleUtil__new_0 ()
    returning i64
    (AnimationFactoryImageScaleUtil__clinit)
    local this : i64 = (jnew (deref jcid_AnimationFactoryImageScaleUtil) (deref jsize_AnimationFactoryImageScaleUtil))
    (AnimationFactoryImageScaleUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationFactoryImageScaleUtil__s_getInstance_0 -> i64
fn AnimationFactoryImageScaleUtil__s_getInstance_0 ()
    returning i64
    (AnimationFactoryImageScaleUtil__clinit)
    return (AnimationFactoryImageScaleUtil__sget_instance)
# jsig AnimationFactoryImageScaleUtil__m_createImage_5__pOIIII__xImage_int_int_int_int i64 i64 i64 i64 i64 i64 -> i64
fn AnimationFactoryImageScaleUtil__m_createImage_5__pOIIII__xImage_int_int_int_int (this p_image p_width p_height p_scaleWidth p_scaleHeight)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_scaleWidth = (jI p_scaleWidth)
    let p_scaleHeight = (jI p_scaleHeight)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_scaleWidth : i64 = p_scaleWidth
    local l_scaleHeight : i64 = p_scaleHeight
    local l_scaledImage : i64 = 0:i64
    if (jt (jb ((jt (jb ((deref l_scaleWidth) != 0:i64))) and (jt (jb ((deref l_scaleHeight) != 0:i64))))))
        local l_scaleX : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleWidth)))) / (jf (jd2f (jl2d (deref l_width)))))))
        local l_scaleY : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleHeight)))) / (jf (jd2f (jl2d (deref l_height)))))))
        if (jt (jb ((jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 1.0:f64))))) and (jt (jb ((jf (deref l_scaleY)) == (jf (jd 1.0:f64)))))))) or (jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 0.0:f64))))) or (jt (jb ((jf (deref l_scaleY)) == (jf (jd 0.0:f64)))))))))))
            l_scaledImage = (deref l_image)
            _;
        else
            local l_scaledWidth : i64 = (jr_d2i (jd2f (jd ((jf (deref l_scaleX)) * (jf (jd2f (jl2d (deref l_width))))))))
            local l_scaledHeight : i64 = (jr_d2i (jd2f (jd ((jf (deref l_scaleY)) * (jf (jd2f (jl2d (deref l_height))))))))
            l_scaledImage = (jm_scale_3__hOII__xImage_int_int (AnimationFactoryImageScaleUtil__uget_imageScaleUtil this) (deref l_image) (deref l_scaledWidth) (deref l_scaledHeight))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        l_scaledImage = (deref l_image)
        _;
    return (deref l_scaledImage)
# jsig AnimationFactoryImageScaleUtil__m_processAdjust_1__pO__xBaseImageAnimationFactory i64 i64 -> i64
fn AnimationFactoryImageScaleUtil__m_processAdjust_1__pO__xBaseImageAnimationFactory (this p_baseImageAnimationFactory)
    returning i64
    let this = (jI this)
    let p_baseImageAnimationFactory = (jI p_baseImageAnimationFactory)
    local l_baseImageAnimationFactory : i64 = p_baseImageAnimationFactory
    local l_scaleProperties : i64 = (jm_getScalePropertiesP_0 (deref l_baseImageAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_scaleWidth (deref l_scaleProperties)) != 0:i64))) and (jt (jb ((jgetf_scaleHeight (deref l_scaleProperties)) != 0:i64))))))
        local l_animationFactoryInitializationVisitor : i64 = (jm_getAnimationFactoryInitializationVisitorP_0 (deref l_baseImageAnimationFactory))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_scaleX : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_scaleWidth (deref l_scaleProperties))))) / (jf (jd2f (jl2d (jgetf_width (deref l_animationFactoryInitializationVisitor))))))))
        local l_scaleY : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_scaleHeight (deref l_scaleProperties))))) / (jf (jd2f (jl2d (jgetf_height (deref l_animationFactoryInitializationVisitor))))))))
        if (jt (jb ((jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 1.0:f64))))) and (jt (jb ((jf (deref l_scaleY)) == (jf (jd 1.0:f64)))))))) or (jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 0.0:f64))))) or (jt (jb ((jf (deref l_scaleY)) == (jf (jd 0.0:f64)))))))))))
            _;
        else
            (jsetf_dx (deref l_animationFactoryInitializationVisitor) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_originalDx (deref l_animationFactoryInitializationVisitor))))) * (jf (deref l_scaleX)))))))
            (jsetf_dy (deref l_animationFactoryInitializationVisitor) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_originalDy (deref l_animationFactoryInitializationVisitor))))) * (jf (deref l_scaleY)))))))
            _;
        _;
    else
        _;
    return 0:i64


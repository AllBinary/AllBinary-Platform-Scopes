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
# jpackage org.allbinary.image.sprite
# jclass AnimationFactorySpriteScaleUtil extends Object
# jfield AnimationFactorySpriteScaleUtil imageCache imageScaleUtil openGLUtil j2seMath openGLESImageExclusionUtil
global AnimationFactorySpriteScaleUtil__sinit = 0:i64
global AnimationFactorySpriteScaleUtil__sv_instance = 0:i64
# jsig AnimationFactorySpriteScaleUtil__sget_instance -> i64
fn AnimationFactorySpriteScaleUtil__sget_instance ()
    returning i64
    (AnimationFactorySpriteScaleUtil__clinit)
    return (deref AnimationFactorySpriteScaleUtil__sv_instance)
# jsig AnimationFactorySpriteScaleUtil__sset_instance i64 -> i64
fn AnimationFactorySpriteScaleUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnimationFactorySpriteScaleUtil__clinit)
    AnimationFactorySpriteScaleUtil__sv_instance = v
    return v
# jsig AnimationFactorySpriteScaleUtil__clinit -> i64
fn AnimationFactorySpriteScaleUtil__clinit ()
    returning i64
    if ((deref AnimationFactorySpriteScaleUtil__sinit) != 0:i64)
        return 0:i64
    AnimationFactorySpriteScaleUtil__sinit = 1:i64
    (Object__clinit)
    AnimationFactorySpriteScaleUtil__sv_instance = (AnimationFactorySpriteScaleUtil__new_0)
    return 0:i64
# jsig AnimationFactorySpriteScaleUtil__initFields i64 -> i64
fn AnimationFactorySpriteScaleUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AnimationFactorySpriteScaleUtil__uset_imageCache this (ImageCacheFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationFactorySpriteScaleUtil__uset_imageScaleUtil this (ImageScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationFactorySpriteScaleUtil__uset_openGLUtil this (OpenGLUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationFactorySpriteScaleUtil__uset_j2seMath this (J2SEMath__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationFactorySpriteScaleUtil__uset_openGLESImageExclusionUtil this (OpenGLESImageExclusionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnimationFactorySpriteScaleUtil__init_0 i64 -> i64
fn AnimationFactorySpriteScaleUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationFactorySpriteScaleUtil__initFields this)
# jsig AnimationFactorySpriteScaleUtil__new_0 -> i64
fn AnimationFactorySpriteScaleUtil__new_0 ()
    returning i64
    (AnimationFactorySpriteScaleUtil__clinit)
    local this : i64 = (jnew (deref jcid_AnimationFactorySpriteScaleUtil) (deref jsize_AnimationFactorySpriteScaleUtil))
    (AnimationFactorySpriteScaleUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationFactorySpriteScaleUtil__s_getInstance_0 -> i64
fn AnimationFactorySpriteScaleUtil__s_getInstance_0 ()
    returning i64
    (AnimationFactorySpriteScaleUtil__clinit)
    return (AnimationFactorySpriteScaleUtil__sget_instance)
# jsig AnimationFactorySpriteScaleUtil__m_createImage_5__pOIIII__xImage_int_int_int_int i64 i64 i64 i64 i64 i64 -> i64
fn AnimationFactorySpriteScaleUtil__m_createImage_5__pOIIII__xImage_int_int_int_int (this p_image p_width p_height p_scaleWidth p_scaleHeight)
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
    local l_spriteFactory : i64 = (SpriteFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sprite : i64 = 0:i64
    local l_scaledImage : i64 = 0:i64
    if (jt (jb ((jt (jb ((deref l_scaleWidth) != 0:i64))) and (jt (jb ((deref l_scaleHeight) != 0:i64))))))
        local l_scaleX : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleWidth)))) / (jf (jd2f (jl2d (deref l_width)))))))
        local l_scaleY : i64 = (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleHeight)))) / (jf (jd2f (jl2d (deref l_height)))))))
        if (jt (jb ((jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 1.0:f64))))) and (jt (jb ((jf (deref l_scaleY)) == (jf (jd 1.0:f64)))))))) or (jt (jb ((jt (jb ((jf (deref l_scaleX)) == (jf (jd 0.0:f64))))) or (jt (jb ((jf (deref l_scaleY)) == (jf (jd 0.0:f64)))))))))))
            l_scaledImage = (jm_addImage_1__hO__xImage (AnimationFactorySpriteScaleUtil__uget_openGLUtil this) (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_sprite = (jm_createSprite_3__hOII__xImage_int_int (deref l_spriteFactory) (deref l_scaledImage) (deref l_width) (deref l_height))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_isCustomScaling_1__hO__xImage (AnimationFactorySpriteScaleUtil__uget_openGLESImageExclusionUtil this) (deref l_image)))
                local l_width2 : i64 = (jm_round_1__hD (AnimationFactorySpriteScaleUtil__uget_j2seMath this) (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleWidth)))) - (jf (jd (bitcast 4602678819172646912:i64 f64)))))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_height2 : i64 = (jm_round_1__hD (AnimationFactorySpriteScaleUtil__uget_j2seMath this) (jd2f (jd ((jf (jd2f (jl2d (deref l_scaleHeight)))) - (jf (jd (bitcast 4602678819172646912:i64 f64)))))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_multiplesOf16Width : i64 = (jidiv (deref l_width2) 16:i64)
                local l_by16Width : i64 = (ji ((deref l_multiplesOf16Width) * 16:i64))
                l_scaleX = (jd2f (jd ((jf (jd2f (jl2d (deref l_by16Width)))) / (jf (jd2f (jl2d (deref l_width)))))))
                local l_multiplesOf16Height : i64 = (jidiv (deref l_height2) 16:i64)
                local l_by16Height : i64 = (ji ((deref l_multiplesOf16Height) * 16:i64))
                l_scaleY = (jd2f (jd ((jf (jd2f (jl2d (deref l_by16Height)))) / (jf (jd2f (jl2d (deref l_height)))))))
                if (jt (jb ((deref l_scaleWidth) < (deref l_width))))
                    l_scaleX = (jd2f (jd ((jf (deref l_scaleX)) * (jf (jd (bitcast 4612474148362177741:i64 f64))))))
                    _;
                if (jt (jb ((deref l_scaleHeight) < (deref l_height))))
                    l_scaleY = (jd2f (jd ((jf (deref l_scaleY)) * (jf (jd (bitcast 4612474148362177741:i64 f64))))))
                    _;
                _;
            l_scaledImage = (jm_createImage2_7__hOODDDDZ (AnimationFactorySpriteScaleUtil__uget_imageScaleUtil this) (AnimationFactorySpriteScaleUtil__uget_imageCache this) (deref l_image) (deref l_scaleX) (jd 1.0:f64) (deref l_scaleY) (jd 1.0:f64) 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_sprite = (jm_createSprite_3__hOII__xImage_int_int (deref l_spriteFactory) (deref l_scaledImage) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) * (jf (deref l_scaleX)))))) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) * (jf (deref l_scaleY)))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        l_scaledImage = (jm_addImage_1__hO__xImage (AnimationFactorySpriteScaleUtil__uget_openGLUtil this) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_sprite = (jm_createSprite_3__hOII__xImage_int_int (deref l_spriteFactory) (deref l_scaledImage) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_sprite)


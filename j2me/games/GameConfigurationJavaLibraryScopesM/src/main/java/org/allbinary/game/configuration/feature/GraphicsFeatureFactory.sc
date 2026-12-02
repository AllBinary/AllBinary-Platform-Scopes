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
# jpackage org.allbinary.game.configuration.feature
# jclass GraphicsFeatureFactory extends Object
# jfield GraphicsFeatureFactory NONE TRANSPARENT_IMAGE_CREATION IMAGE_GRAPHICS IMAGE_ROTATION_ON_THE_FLY IMAGE_TO_ARRAY_GRAPHICS SPRITE_QUARTER_ROTATION_GRAPHICS SPRITE_FULL_GRAPHICS VECTOR_GRAPHICS VECTOR_TO_IMAGE_GRAPHICS
global GraphicsFeatureFactory__sinit = 0:i64
global GraphicsFeatureFactory__sv_instance = 0:i64
# jsig GraphicsFeatureFactory__sget_instance -> i64
fn GraphicsFeatureFactory__sget_instance ()
    returning i64
    (GraphicsFeatureFactory__clinit)
    return (deref GraphicsFeatureFactory__sv_instance)
# jsig GraphicsFeatureFactory__sset_instance i64 -> i64
fn GraphicsFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GraphicsFeatureFactory__clinit)
    GraphicsFeatureFactory__sv_instance = v
    return v
# jsig GraphicsFeatureFactory__clinit -> i64
fn GraphicsFeatureFactory__clinit ()
    returning i64
    if ((deref GraphicsFeatureFactory__sinit) != 0:i64)
        return 0:i64
    GraphicsFeatureFactory__sinit = 1:i64
    (Object__clinit)
    GraphicsFeatureFactory__sv_instance = (GraphicsFeatureFactory__new_0)
    return 0:i64
# jsig GraphicsFeatureFactory__initFields i64 -> i64
fn GraphicsFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GraphicsFeatureFactory__uset_NONE this (GraphicsFeature__new_1 (jgetf_NULL_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_TRANSPARENT_IMAGE_CREATION this (GraphicsFeature__new_1 (jr_str "Transparent Image Creation")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_IMAGE_GRAPHICS this (GraphicsFeature__new_1 (jr_str "Image Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_IMAGE_ROTATION_ON_THE_FLY this (GraphicsFeature__new_1 (jr_str "Image Rotated On The Fly")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_IMAGE_TO_ARRAY_GRAPHICS this (GraphicsFeature__new_1 (jr_str "Image To Array Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_SPRITE_QUARTER_ROTATION_GRAPHICS this (GraphicsFeature__new_1 (jr_str "Sprite Quarter Rotation Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_SPRITE_FULL_GRAPHICS this (GraphicsFeature__new_1 (jr_str "Sprite Full Rotation Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_VECTOR_GRAPHICS this (GraphicsFeature__new_1 (jr_str "BasicArrayList Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__uset_VECTOR_TO_IMAGE_GRAPHICS this (GraphicsFeature__new_1 (jr_str "BasicArrayList To Image Graphics")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicsFeatureFactory__s_getInstance_0 -> i64
fn GraphicsFeatureFactory__s_getInstance_0 ()
    returning i64
    (GraphicsFeatureFactory__clinit)
    return (GraphicsFeatureFactory__sget_instance)
# jsig GraphicsFeatureFactory__init_0 i64 -> i64
fn GraphicsFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsFeatureFactory__initFields this)
    return 0:i64
# jsig GraphicsFeatureFactory__new_0 -> i64
fn GraphicsFeatureFactory__new_0 ()
    returning i64
    (GraphicsFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsFeatureFactory) (deref jsize_GraphicsFeatureFactory))
    (GraphicsFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


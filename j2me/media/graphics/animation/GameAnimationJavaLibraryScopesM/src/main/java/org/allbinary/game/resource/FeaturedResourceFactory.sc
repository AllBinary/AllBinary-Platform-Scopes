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
# jpackage org.allbinary.game.resource
# jclass FeaturedResourceFactory extends Object
# jfield FeaturedResourceFactory logUtil list commonStrings ANIMATION_FEATURES IMAGE_LABEL IMAGE_GRAPHICS_ARRAY IMAGE_GRAPHICS_ROTATION SPRITE_QUARTER SPRITE_FULL IS_LOADING_LEVEL_LABEL IS_FEATURE GAME_FEATURE_CONTROLLED
global FeaturedResourceFactory__sinit = 0:i64
# jsig FeaturedResourceFactory__clinit -> i64
fn FeaturedResourceFactory__clinit ()
    returning i64
    if ((deref FeaturedResourceFactory__sinit) != 0:i64)
        return 0:i64
    FeaturedResourceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FeaturedResourceFactory__initFields i64 -> i64
fn FeaturedResourceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (FeaturedResourceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_ANIMATION_FEATURES this (jr_str "Animation Features: Vector: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_IMAGE_LABEL this (jr_str " Image: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_IMAGE_GRAPHICS_ARRAY this (jr_str "Image Array: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_IMAGE_GRAPHICS_ROTATION this (jr_str "Image Rotate: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_SPRITE_QUARTER this (jr_str " Sprite Quarter: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_SPRITE_FULL this (jr_str " Sprite Full: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_IS_LOADING_LEVEL_LABEL this (jr_str " isLoadingLevel "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_IS_FEATURE this (jr_str " isFeature: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__uset_GAME_FEATURE_CONTROLLED this (jr_str "GameFeatureControlledInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedResourceFactory__init_0 i64 -> i64
fn FeaturedResourceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceFactory__initFields this)
    return 0:i64
# jsig FeaturedResourceFactory__new_0 -> i64
fn FeaturedResourceFactory__new_0 ()
    returning i64
    (FeaturedResourceFactory__clinit)
    local this : i64 = (jnew (deref jcid_FeaturedResourceFactory) (deref jsize_FeaturedResourceFactory))
    (FeaturedResourceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FeaturedResourceFactory__m_init_1__pI i64 i64 -> i64
fn FeaturedResourceFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_size : i64 = (jm_size_0 (FeaturedResourceFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68986 : bool = true
    loop ()
        if (not (deref jfirst_N68986))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68986 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_featureInterface : i64 = (jr_aget (jgetf_objectArray (FeaturedResourceFactory__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_isLoadingLevel : i64 = (jm_isLoadingLevel_1__hI (deref l_featureInterface) (deref l_level))
        if ((deref jexc) != 0:i64)
            break;
        local l_isFeature : i64 = (jm_isFeature_0 (deref l_featureInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (FeaturedResourceFactory__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_appendboolean_1__hZ (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (FeaturedResourceFactory__uget_GAME_FEATURE_CONTROLLED this)) (jm_toString_0 (deref l_featureInterface))) (FeaturedResourceFactory__uget_IS_LOADING_LEVEL_LABEL this)) (jm_getLevelString_1__hI (ResourceLoadingLevelFactory__s_getInstance_0) (deref l_level))) (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))) (deref l_isLoadingLevel)) (FeaturedResourceFactory__uget_IS_FEATURE this)) (deref l_isFeature))) this (jgetf_INIT (FeaturedResourceFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (deref l_isLoadingLevel)) and (jt (deref l_isFeature)))))
            (jm_init_1__hI (deref l_featureInterface) (deref l_level))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsFeatureFactory : i64 = (GraphicsFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_ANIMATION_FEATURES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_VECTOR_GRAPHICS (deref l_graphicsFeatureFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_IMAGE_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_GRAPHICS (deref l_graphicsFeatureFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (FeaturedResourceFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (FeaturedResourceFactory__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_GRAPHICS (deref l_graphicsFeatureFactory))))
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_IMAGE_GRAPHICS_ARRAY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_TO_ARRAY_GRAPHICS (deref l_graphicsFeatureFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_IMAGE_GRAPHICS_ROTATION this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_TO_ARRAY_GRAPHICS (deref l_graphicsFeatureFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_SPRITE_QUARTER this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (deref l_graphicsFeatureFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (FeaturedResourceFactory__uget_SPRITE_FULL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hU (deref l_features) (jgetf_SPRITE_FULL_GRAPHICS (deref l_graphicsFeatureFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (FeaturedResourceFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (FeaturedResourceFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FeaturedResourceFactory__m_clear_0 i64 -> i64
fn FeaturedResourceFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (FeaturedResourceFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedResourceFactory__m_add_1__pO__xGameFeatureControlledInterface i64 i64 -> i64
fn FeaturedResourceFactory__m_add_1__pO__xGameFeatureControlledInterface (this p_featureInterface)
    returning i64
    let this = (jI this)
    let p_featureInterface = (jI p_featureInterface)
    local l_featureInterface : i64 = p_featureInterface
    (jm_putF_3__hSOS (FeaturedResourceFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_1__hO__xGameFeatureControlledInterface (StringUtil__s_getInstance_0) (deref l_featureInterface)))) this (jgetf_ADD (FeaturedResourceFactory__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xGameFeatureControlledInterface (FeaturedResourceFactory__uget_list this) (deref l_featureInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedResourceFactory__m_getList_0 i64 -> i64
fn FeaturedResourceFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (FeaturedResourceFactory__uget_list this)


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
# jpackage org.allbinary.game.layer.resources
# jclass GameGraphicsResourceUtil extends Object
# jfield GameGraphicsResourceUtil logUtil SPRITE QUARTER name
global GameGraphicsResourceUtil__sinit = 0:i64
global GameGraphicsResourceUtil__sv_instance = 0:i64
# jsig GameGraphicsResourceUtil__sget_instance -> i64
fn GameGraphicsResourceUtil__sget_instance ()
    returning i64
    (GameGraphicsResourceUtil__clinit)
    return (deref GameGraphicsResourceUtil__sv_instance)
# jsig GameGraphicsResourceUtil__sset_instance i64 -> i64
fn GameGraphicsResourceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameGraphicsResourceUtil__clinit)
    GameGraphicsResourceUtil__sv_instance = v
    return v
# jsig GameGraphicsResourceUtil__clinit -> i64
fn GameGraphicsResourceUtil__clinit ()
    returning i64
    if ((deref GameGraphicsResourceUtil__sinit) != 0:i64)
        return 0:i64
    GameGraphicsResourceUtil__sinit = 1:i64
    (Object__clinit)
    GameGraphicsResourceUtil__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameGraphicsResourceUtil__initFields i64 -> i64
fn GameGraphicsResourceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GameGraphicsResourceUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGraphicsResourceUtil__uset_SPRITE this (jr_str "_sprite"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGraphicsResourceUtil__uset_QUARTER this (jr_str "_quarter"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGraphicsResourceUtil__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameGraphicsResourceUtil__s_getInstance_0 -> i64
fn GameGraphicsResourceUtil__s_getInstance_0 ()
    returning i64
    (GameGraphicsResourceUtil__clinit)
    if (jt (jb ((GameGraphicsResourceUtil__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameGraphicsResourceUtil__sset_instance (GameGraphicsResourceUtil__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameGraphicsResourceUtil__sget_instance)
# jsig GameGraphicsResourceUtil__init_0 i64 -> i64
fn GameGraphicsResourceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGraphicsResourceUtil__initFields this)
    loop ()
        (GameGraphicsResourceUtil__uset_name this (jm_getString_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameGraphicsResourceUtil__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameGraphicsResourceUtil__new_0 -> i64
fn GameGraphicsResourceUtil__new_0 ()
    returning i64
    (GameGraphicsResourceUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameGraphicsResourceUtil) (deref jsize_GameGraphicsResourceUtil))
    (GameGraphicsResourceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameGraphicsResourceUtil__m_getString_0 i64 -> i64
fn GameGraphicsResourceUtil__m_getString_0 (this)
    returning i64
    let this = (jI this)
    local l_graphicsFeatureFactory : i64 = (GraphicsFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsFeature : i64 = (jgetf_NONE (deref l_graphicsFeatureFactory))
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_TO_ARRAY_GRAPHICS (deref l_graphicsFeatureFactory))))
        l_graphicsFeature = (jgetf_IMAGE_TO_ARRAY_GRAPHICS (deref l_graphicsFeatureFactory))
        _;
    else
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_SPRITE_FULL_GRAPHICS (deref l_graphicsFeatureFactory))))
            l_graphicsFeature = (jgetf_SPRITE_FULL_GRAPHICS (deref l_graphicsFeatureFactory))
            _;
        else
            if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (deref l_graphicsFeatureFactory))))
                l_graphicsFeature = (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (deref l_graphicsFeatureFactory))
                _;
            else
                if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_ROTATION_ON_THE_FLY (deref l_graphicsFeatureFactory))))
                    l_graphicsFeature = (jgetf_IMAGE_ROTATION_ON_THE_FLY (deref l_graphicsFeatureFactory))
                    _;
                _;
            _;
        _;
    return (jm_getStringForFeature_1__hO__xGraphicsFeature this (deref l_graphicsFeature))
# jsig GameGraphicsResourceUtil__m_getStringForFeature_1__pO__xGraphicsFeature i64 i64 -> i64
fn GameGraphicsResourceUtil__m_getStringForFeature_1__pO__xGraphicsFeature (this p_graphicsFeature)
    returning i64
    let this = (jI this)
    let p_graphicsFeature = (jI p_graphicsFeature)
    local l_graphicsFeature : i64 = p_graphicsFeature
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsFeatureFactory : i64 = (GraphicsFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_VECTOR_GRAPHICS (deref l_graphicsFeatureFactory))))
        _;
    else
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_IMAGE_GRAPHICS (deref l_graphicsFeatureFactory))))
            if (jt (jb ((jt (jb ((deref l_graphicsFeature) == (jgetf_IMAGE_TO_ARRAY_GRAPHICS (deref l_graphicsFeatureFactory))))) or (jt (jb ((deref l_graphicsFeature) == (jgetf_IMAGE_ROTATION_ON_THE_FLY (deref l_graphicsFeatureFactory))))))))
                _;
            else
                if (jt (jb ((deref l_graphicsFeature) == (jgetf_SPRITE_FULL_GRAPHICS (deref l_graphicsFeatureFactory)))))
                    (jm_append_1__hS (deref l_stringBuffer) (GameGraphicsResourceUtil__uget_SPRITE this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    if (jt (jb ((deref l_graphicsFeature) == (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (deref l_graphicsFeatureFactory)))))
                        (jm_append_1__hS (deref l_stringBuffer) (GameGraphicsResourceUtil__uget_QUARTER this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_append_1__hS (deref l_stringBuffer) (GameGraphicsResourceUtil__uget_SPRITE this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        (jthrow (Exception__new_1 (jr_str "None/Unknown Sub Image Resource Type Specified")))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                _;
            _;
        else
            if (jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0)))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_OBJ_MODEL (CanvasStrings__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_str "None/Unknown Main Image Resource Type Specified")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig GameGraphicsResourceUtil__m_getName_0 i64 -> i64
fn GameGraphicsResourceUtil__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GameGraphicsResourceUtil__uget_name this)


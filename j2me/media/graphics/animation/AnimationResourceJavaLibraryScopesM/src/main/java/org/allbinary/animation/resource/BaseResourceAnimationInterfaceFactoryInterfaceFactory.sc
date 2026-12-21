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
# jpackage org.allbinary.animation.resource
# jclass BaseResourceAnimationInterfaceFactoryInterfaceFactory extends Object implements FeatureResourceAnimationInterfaceFactoryInterface
# jfield BaseResourceAnimationInterfaceFactoryInterfaceFactory logUtil commonStrings hashtable rectangleHashtable rectangleArrayOfArraysHashtable name initialized
global BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4 i64 i64 i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4 (this p_name p_hashtable p_rectangleHashtable p_rectangleArrayHashtable)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_hashtable = (jI p_hashtable)
    let p_rectangleHashtable = (jI p_rectangleHashtable)
    let p_rectangleArrayHashtable = (jI p_rectangleArrayHashtable)
    local l_name : i64 = p_name
    local l_hashtable : i64 = p_hashtable
    local l_rectangleHashtable : i64 = p_rectangleHashtable
    local l_rectangleArrayHashtable : i64 = p_rectangleArrayHashtable
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__initFields this)
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_hashtable this (deref l_hashtable))
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_rectangleHashtable this (deref l_rectangleHashtable))
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_rectangleArrayOfArraysHashtable this (deref l_rectangleArrayHashtable))
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_name this (deref l_name))
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__new_4 i64 i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__new_4 (p_name p_hashtable p_rectangleHashtable p_rectangleArrayHashtable)
    returning i64
    let p_name = (jI p_name)
    let p_hashtable = (jI p_hashtable)
    let p_rectangleHashtable = (jI p_rectangleHashtable)
    let p_rectangleArrayHashtable = (jI p_rectangleArrayHashtable)
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_BaseResourceAnimationInterfaceFactoryInterfaceFactory) (deref jsize_BaseResourceAnimationInterfaceFactoryInterfaceFactory))
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4 (deref this) p_name p_hashtable p_rectangleHashtable p_rectangleArrayHashtable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getName_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_name this)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Available List of Animations: ")) (jm_toString_0 (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable this)))) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInitialized_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int (this p_imageCache p_level)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_level = (jI p_level)
    local l_imageCache : i64 = p_imageCache
    local l_level : i64 = p_level
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_add_2__pSO__xString_BasicAnimationInterfaceFactoryInterface i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_add_2__pSO__xString_BasicAnimationInterfaceFactoryInterface (this p_resource p_animationInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    local l_resource : i64 = p_resource
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    if (jt (jm_containsKey_1__hO__xAny (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable this) (deref l_resource)))
        (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Resource Already Created: ")) (deref l_resource)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_put_2__hSO__xString_BasicAnimationInterfaceFactoryInterface (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable this) (deref l_resource) (deref l_animationInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_basicAnimationInterfaceFactoryInterfaceCanBeNull : i64 = (jm_get_1__hS (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_basicAnimationInterfaceFactoryInterfaceCanBeNull) == 0:i64)))
        return (NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY)
    return (deref l_basicAnimationInterfaceFactoryInterfaceCanBeNull)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_rectangleCanBeNull : i64 = (jm_get_1__hS (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_rectangleCanBeNull) == 0:i64)))
        return (RectangleFactory__sget_SINGLETON)
    return (deref l_rectangleCanBeNull)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangle_2__pSO__xString_Rectangle i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangle_2__pSO__xString_Rectangle (this p_resource p_rectangle)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_rectangle = (jI p_rectangle)
    local l_resource : i64 = p_resource
    local l_rectangle : i64 = p_rectangle
    (jm_put_2__hSO__xString_Rectangle (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable this) (deref l_resource) (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArrays_1__pS i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArrays_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_valueCanBeNull : i64 = (jm_get_1__hS (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_valueCanBeNull) != 0:i64)))
        local l_rectangleArrayOfArrays : i64 = (deref l_valueCanBeNull)
        return (deref l_rectangleArrayOfArrays)
    else
        return (RectangleFactory__sget_ARRAY_OF_ARRAYS)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangleArrayOfArrays_2__pSA__xString_RectangleAA i64 i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_addRectangleArrayOfArrays_2__pSA__xString_RectangleAA (this p_resource p_rectangleArrayOfArrays)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_rectangleArrayOfArrays = (jI p_rectangleArrayOfArrays)
    local l_resource : i64 = p_resource
    local l_rectangleArrayOfArrays : i64 = p_rectangleArrayOfArrays
    (jm_put_2__hSA__xString_RectangleAA (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable this) (deref l_resource) (deref l_rectangleArrayOfArrays))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory))))))
        return 1:i64
    else
        return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_toString_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_classNameOf this)) (jgetf_SEMICOLON (CommonSeps__s_getInstance_0))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_name this)))
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getHashtable_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_hashtable this)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleHashtable_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleHashtable this)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArraysHashtable_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_getRectangleArrayOfArraysHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_rectangleArrayOfArraysHashtable this)
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_setInitialized_1__pZ i64 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_setInitialized_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uset_initialized this (deref l_initialized))
    return 0:i64
# jsig BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isInitialized_0 i64 -> i64
fn BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__uget_initialized this)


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
# jpackage org.allbinary.game.layer
# jclass CollidableCompositeLayer extends AllBinaryGameLayer implements CollidableInterfaceCompositeInterface
# jfield CollidableCompositeLayer collidableInferface
global CollidableCompositeLayer__sinit = 0:i64
global CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER = 0:i64
# jsig CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER -> i64
fn CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER ()
    returning i64
    (CollidableCompositeLayer__clinit)
    return (deref CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER)
# jsig CollidableCompositeLayer__sset_NULL_COLLIDABLE_COMPOSITE_LAYER i64 -> i64
fn CollidableCompositeLayer__sset_NULL_COLLIDABLE_COMPOSITE_LAYER (v)
    returning i64
    let v = (jI v)
    (CollidableCompositeLayer__clinit)
    CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER = v
    return v
# jsig CollidableCompositeLayer__clinit -> i64
fn CollidableCompositeLayer__clinit ()
    returning i64
    if ((deref CollidableCompositeLayer__sinit) != 0:i64)
        return 0:i64
    CollidableCompositeLayer__sinit = 1:i64
    (AllBinaryGameLayer__clinit)
    CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig CollidableCompositeLayer__initFields i64 -> i64
fn CollidableCompositeLayer__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableCompositeLayer__uset_collidableInferface this (jm_createBehavior_0 (CollidableNeverCollideBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableCompositeLayer__s_getNullInstance_0 -> i64
fn CollidableCompositeLayer__s_getNullInstance_0 ()
    returning i64
    (CollidableCompositeLayer__clinit)
    if (jt (jb ((CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (CollidableCompositeLayer__sset_NULL_COLLIDABLE_COMPOSITE_LAYER (CollidableCompositeLayer__new_4 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RectangleFactory__sget_SINGLETON) (ViewPositionBase__sget_NULL_VIEW_POSITION) (CollidableNeverCollideBehaviorFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER)
# jsig CollidableCompositeLayer__init_4 i64 i64 i64 i64 i64 -> i64
fn CollidableCompositeLayer__init_4 (this p_name p_layerInfo p_viewPosition p_collidableBaseBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    let p_collidableBaseBehaviorFactory = (jI p_collidableBaseBehaviorFactory)
    local l_name : i64 = p_name
    local l_layerInfo : i64 = p_layerInfo
    local l_viewPosition : i64 = p_viewPosition
    local l_collidableBaseBehaviorFactory : i64 = p_collidableBaseBehaviorFactory
    (AllBinaryGameLayer__init_3 this (deref l_name) (deref l_layerInfo) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableCompositeLayer__initFields this)
    if (jt (jb ((deref l_collidableBaseBehaviorFactory) != (CollidableNeverCollideBehaviorFactory__s_getInstance_0))))
        (jm_setCollidableInferface_1__hU this (jm_createBehavior_0 (deref l_collidableBaseBehaviorFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CollidableCompositeLayer__new_4 i64 i64 i64 i64 -> i64
fn CollidableCompositeLayer__new_4 (p_name p_layerInfo p_viewPosition p_collidableBaseBehaviorFactory)
    returning i64
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    let p_collidableBaseBehaviorFactory = (jI p_collidableBaseBehaviorFactory)
    (CollidableCompositeLayer__clinit)
    local this : i64 = (jnew (deref jcid_CollidableCompositeLayer) (deref jsize_CollidableCompositeLayer))
    (CollidableCompositeLayer__init_4 (deref this) p_name p_layerInfo p_viewPosition p_collidableBaseBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableCompositeLayer__m_getArtificialIntelligenceInterface_0 i64 -> i64
fn CollidableCompositeLayer__m_getArtificialIntelligenceInterface_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (CollidableCompositeLayer__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ArtificialIntelligence__s_getInstance_0)
# jsig CollidableCompositeLayer__m_getCollidableInferface_0 i64 -> i64
fn CollidableCompositeLayer__m_getCollidableInferface_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableCompositeLayer__uget_collidableInferface this)
# jsig CollidableCompositeLayer__m_setCollidableInferface_1__pO__xCollidableBaseBehavior i64 i64 -> i64
fn CollidableCompositeLayer__m_setCollidableInferface_1__pO__xCollidableBaseBehavior (this p_collidableInferface)
    returning i64
    let this = (jI this)
    let p_collidableInferface = (jI p_collidableInferface)
    local l_collidableInferface : i64 = p_collidableInferface
    (CollidableCompositeLayer__uset_collidableInferface this (deref l_collidableInferface))
    return 0:i64
# jsig CollidableCompositeLayer__m_implmentsCollidableInterface_0 i64 -> i64
fn CollidableCompositeLayer__m_implmentsCollidableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig CollidableCompositeLayer__m_toStringAppend_1__pO__xStringMaker i64 i64 -> i64
fn CollidableCompositeLayer__m_toStringAppend_1__pO__xStringMaker (this p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_stringBuffer : i64 = p_stringBuffer
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayer__m_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getCollidableInferface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableCompositeLayer__m_toString_0 i64 -> i64
fn CollidableCompositeLayer__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


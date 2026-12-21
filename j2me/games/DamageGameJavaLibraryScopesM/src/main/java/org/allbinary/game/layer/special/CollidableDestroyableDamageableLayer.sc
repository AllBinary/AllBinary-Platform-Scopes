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
# jpackage org.allbinary.game.layer.special
# jclass CollidableDestroyableDamageableLayer extends CollidableCompositeLayer implements DestroyableInterface DamageableInterface PickupCompositeInterface SpecialGameInputInterface
# jfield CollidableDestroyableDamageableLayer groupInterface readyForExplosion initWidth initHeight initX initY initZ partInterfaceArrayP pickupBehavior allBinaryGameLayerManagerP isDraggable isDragged isDropped
global CollidableDestroyableDamageableLayer__sinit = 0:i64
global CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER = 0:i64
# jsig CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER -> i64
fn CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER ()
    returning i64
    (CollidableDestroyableDamageableLayer__clinit)
    return (deref CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER)
# jsig CollidableDestroyableDamageableLayer__sset_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER i64 -> i64
fn CollidableDestroyableDamageableLayer__sset_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER (v)
    returning i64
    let v = (jI v)
    (CollidableDestroyableDamageableLayer__clinit)
    CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER = v
    return v
global CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION = 0:i64
# jsig CollidableDestroyableDamageableLayer__sget_READYFOREXPLOSION -> i64
fn CollidableDestroyableDamageableLayer__sget_READYFOREXPLOSION ()
    returning i64
    (CollidableDestroyableDamageableLayer__clinit)
    return (deref CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION)
# jsig CollidableDestroyableDamageableLayer__sset_READYFOREXPLOSION i64 -> i64
fn CollidableDestroyableDamageableLayer__sset_READYFOREXPLOSION (v)
    returning i64
    let v = (jI v)
    (CollidableDestroyableDamageableLayer__clinit)
    CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION = v
    return v
# jsig CollidableDestroyableDamageableLayer__clinit -> i64
fn CollidableDestroyableDamageableLayer__clinit ()
    returning i64
    if ((deref CollidableDestroyableDamageableLayer__sinit) != 0:i64)
        return 0:i64
    CollidableDestroyableDamageableLayer__sinit = 1:i64
    (CollidableCompositeLayer__clinit)
    CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION = (jr_str "ReadyForExplosion: ")
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__initFields i64 -> i64
fn CollidableDestroyableDamageableLayer__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableDestroyableDamageableLayer__uset_partInterfaceArrayP this (PartInterfaceUtil__s_getZeroArray_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_allBinaryGameLayerManagerP this (AllBinaryGameLayerManager__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_isDraggable this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_isDragged this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_isDropped this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__s_getNullInstance_0 -> i64
fn CollidableDestroyableDamageableLayer__s_getNullInstance_0 ()
    returning i64
    (CollidableDestroyableDamageableLayer__clinit)
    if (jt (jb ((CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (CollidableDestroyableDamageableLayer__sset_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER (CollidableDestroyableDamageableLayer__new_4 (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RectangleFactory__sget_SINGLETON) (ViewPositionBase__sget_NULL_VIEW_POSITION)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER)
# jsig CollidableDestroyableDamageableLayer__init_4 i64 i64 i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__init_4 (this p_groupInterface p_name p_layerInfo p_viewPosition)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    local l_groupInterface : i64 = p_groupInterface
    local l_name : i64 = p_name
    local l_layerInfo : i64 = p_layerInfo
    local l_viewPosition : i64 = p_viewPosition
    (CollidableCompositeLayer__init_4 this (deref l_name) (deref l_layerInfo) (deref l_viewPosition) (CollidableNeverCollideBehaviorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__initFields this)
    (CollidableDestroyableDamageableLayer__uset_initWidth this (jm_getWidth_0 (deref l_layerInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_initHeight this (jm_getHeight_0 (deref l_layerInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableLayer__uset_groupInterface this (deref l_groupInterface))
    (CollidableDestroyableDamageableLayer__uset_pickupBehavior this (PickupBehavior__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__new_4 i64 i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__new_4 (p_groupInterface p_name p_layerInfo p_viewPosition)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    (CollidableDestroyableDamageableLayer__clinit)
    local this : i64 = (jnew (deref jcid_CollidableDestroyableDamageableLayer) (deref jsize_CollidableDestroyableDamageableLayer))
    (CollidableDestroyableDamageableLayer__init_4 (deref this) p_groupInterface p_name p_layerInfo p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableDestroyableDamageableLayer__m_initPosition_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_initPosition_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPosition_3__hIII this (CollidableDestroyableDamageableLayer__uget_initX this) (CollidableDestroyableDamageableLayer__uget_initY this) (CollidableDestroyableDamageableLayer__uget_initZ this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_initPositionXYZ_3__pIII i64 i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_initPositionXYZ_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (CollidableDestroyableDamageableLayer__uset_initX this (deref l_x))
    (CollidableDestroyableDamageableLayer__uset_initY this (deref l_y))
    (CollidableDestroyableDamageableLayer__uset_initZ this (deref l_z))
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (CollidableCompositeLayer__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_damage_2__pII i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CollidableDestroyableDamageableLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_getDamage_1__pI i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CollidableDestroyableDamageableLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_isDestroyed_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CollidableDestroyableDamageableLayer__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_getGroupInterface_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getGroupInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_groupInterface this)
# jsig CollidableDestroyableDamageableLayer__m_setGroupInterface_1__pA__xGroupA i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_setGroupInterface_1__pA__xGroupA (this p_teamInterface)
    returning i64
    let this = (jI this)
    let p_teamInterface = (jI p_teamInterface)
    local l_teamInterface : i64 = p_teamInterface
    (CollidableDestroyableDamageableLayer__uset_groupInterface this (deref l_teamInterface))
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (CollidableDestroyableDamageableLayer__uset_allBinaryGameLayerManagerP this (deref l_allBinaryGameLayerManager))
    if (jt (jb ((CollidableDestroyableDamageableLayer__uget_allBinaryGameLayerManagerP this) == 0:i64)))
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_isReadyForExplosion_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_isReadyForExplosion_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_readyForExplosion this)
# jsig CollidableDestroyableDamageableLayer__m_setReadyForExplosion_1__pZ i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_setReadyForExplosion_1__pZ (this p_isReadyForExplosion)
    returning i64
    let this = (jI this)
    let p_isReadyForExplosion = (jI p_isReadyForExplosion)
    local l_isReadyForExplosion : i64 = p_isReadyForExplosion
    (CollidableDestroyableDamageableLayer__uset_readyForExplosion this (deref l_isReadyForExplosion))
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_getInitWidth_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getInitWidth_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_initWidth this)
# jsig CollidableDestroyableDamageableLayer__m_getInitHeight_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getInitHeight_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_initHeight this)
# jsig CollidableDestroyableDamageableLayer__m_getInitX_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getInitX_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_initX this)
# jsig CollidableDestroyableDamageableLayer__m_getInitY_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getInitY_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_initY this)
# jsig CollidableDestroyableDamageableLayer__m_up_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_up_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_down_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_down_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_right_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_right_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_left_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_left_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_strafeLeft_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_strafeLeft_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_strafeRight_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_strafeRight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_fire_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_fire_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_special1_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_special1_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_special2_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_special2_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_special3_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_special3_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_special4_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_special4_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_special5_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_special5_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_upAnalog_1__pI i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_upAnalog_1__pI (this p_yAnalogValue)
    returning i64
    let this = (jI this)
    let p_yAnalogValue = (jI p_yAnalogValue)
    local l_yAnalogValue : i64 = p_yAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_downAnalog_1__pI i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_downAnalog_1__pI (this p_yAnalogValue)
    returning i64
    let this = (jI this)
    let p_yAnalogValue = (jI p_yAnalogValue)
    local l_yAnalogValue : i64 = p_yAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_rightAnalog_1__pI i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_rightAnalog_1__pI (this p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_xAnalogValue : i64 = p_xAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_leftAnalog_1__pI i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_leftAnalog_1__pI (this p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_xAnalogValue : i64 = p_xAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_rightTrigger_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int i64 i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_rightTrigger_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int (this p_layerManager p_gameKeyEvent p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    local l_xAnalogValue : i64 = p_xAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_leftTrigger_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int i64 i64 i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_leftTrigger_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int (this p_layerManager p_gameKeyEvent p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    local l_xAnalogValue : i64 = p_xAnalogValue
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_onDestroyed_1__pO__xDestroyedEvent i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_onDestroyed_1__pO__xDestroyedEvent (this p_destroyedEvent)
    returning i64
    let this = (jI this)
    let p_destroyedEvent = (jI p_destroyedEvent)
    local l_destroyedEvent : i64 = p_destroyedEvent
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_getPickupBehavior_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getPickupBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_pickupBehavior this)
# jsig CollidableDestroyableDamageableLayer__m_setPickupBehavior_1__pO__xPickupBehavior i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_setPickupBehavior_1__pO__xPickupBehavior (this p_pickupBehavior)
    returning i64
    let this = (jI this)
    let p_pickupBehavior = (jI p_pickupBehavior)
    local l_pickupBehavior : i64 = p_pickupBehavior
    (CollidableDestroyableDamageableLayer__uset_pickupBehavior this (deref l_pickupBehavior))
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_addPart_1__pO__xPickedUpLayerInterfaceFactoryInterface i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_addPart_1__pO__xPickedUpLayerInterfaceFactoryInterface (this p_pickedUpLayerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_pickedUpLayerInterfaceFactoryInterface = (jI p_pickedUpLayerInterfaceFactoryInterface)
    local l_pickedUpLayerInterfaceFactoryInterface : i64 = p_pickedUpLayerInterfaceFactoryInterface
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_setPartInterfaceArray_1__pA__xPartInterfaceA i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_setPartInterfaceArray_1__pA__xPartInterfaceA (this p_partInterfaceArray)
    returning i64
    let this = (jI this)
    let p_partInterfaceArray = (jI p_partInterfaceArray)
    local l_partInterfaceArray : i64 = p_partInterfaceArray
    (CollidableDestroyableDamageableLayer__uset_partInterfaceArrayP this (deref l_partInterfaceArray))
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_getPartInterfaceArray_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_getPartInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableDestroyableDamageableLayer__uget_partInterfaceArrayP this)
# jsig CollidableDestroyableDamageableLayer__m_toStringAppend_1__pO__xStringMaker i64 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_toStringAppend_1__pO__xStringMaker (this p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_stringBuffer : i64 = p_stringBuffer
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableCompositeLayer__m_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupInterfaceArray : i64 = (jm_getGroupInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_groupInterfaceArray))
    local l_index : i64 = 0:i64
    local jfirst_N82088 : bool = true
    loop ()
        if (not (deref jfirst_N82088))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82088 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jr_aget (deref l_groupInterfaceArray) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pickupBehavior : i64 = (jm_getPickupBehavior_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_pickupBehavior) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_pickupBehavior)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (CollidableDestroyableDamageableLayer__sget_READYFOREXPLOSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (CollidableDestroyableDamageableLayer__uget_readyForExplosion this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT (CollidableDestroyableDamageableLayer__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (CollidableDestroyableDamageableLayer__uget_initX this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (CollidableDestroyableDamageableLayer__uget_initX this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (CollidableDestroyableDamageableLayer__uget_initZ this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableLayer__m_toString_0 i64 -> i64
fn CollidableDestroyableDamageableLayer__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


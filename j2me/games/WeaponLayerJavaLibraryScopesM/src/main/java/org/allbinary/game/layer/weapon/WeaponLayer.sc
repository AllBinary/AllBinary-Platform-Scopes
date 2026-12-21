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
# jpackage org.allbinary.game.layer.weapon
# jclass WeaponLayer extends MultiPlayerGameLayer implements TickableInterface
# jfield WeaponLayer animationInterface initAnimationInterface destroyedAnimationInterface sourceLayerInterface totalDamage initDamage destroyed scoreableInterface movement weaponProperties multiPlayerType collidableWeaponBehavior
global WeaponLayer__sinit = 0:i64
# jsig WeaponLayer__clinit -> i64
fn WeaponLayer__clinit ()
    returning i64
    if ((deref WeaponLayer__sinit) != 0:i64)
        return 0:i64
    WeaponLayer__sinit = 1:i64
    (MultiPlayerGameLayer__clinit)
    return 0:i64
# jsig WeaponLayer__initFields i64 -> i64
fn WeaponLayer__initFields (this)
    returning i64
    let this = (jI this)
    (WeaponLayer__uset_animationInterface this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_sourceLayerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_destroyed this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_scoreableInterface this (NoScoreable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_weaponProperties this (WeaponProperties__sget_NULL_WEAPON_PROPERTIES))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_collidableWeaponBehavior this (CollidableWeaponBehavior__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn WeaponLayer__init_8 (this p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_multiPlayerType = (jI p_multiPlayerType)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    local l_name : i64 = p_name
    local l_remoteInfo : i64 = p_remoteInfo
    local l_multiPlayerType : i64 = p_multiPlayerType
    local l_movement : i64 = p_movement
    local l_animationInterface : i64 = p_animationInterface
    local l_destroyedAnimationInterface : i64 = p_destroyedAnimationInterface
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    (MultiPlayerGameLayer__init_5 this (deref l_remoteInfo) (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)) (deref l_name) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__initFields this)
    (WeaponLayer__uset_initAnimationInterface this (deref l_animationInterface))
    (jm_setAnimationInterface_1__hO__xAnimation this (deref l_animationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_destroyedAnimationInterface this (deref l_destroyedAnimationInterface))
    (WeaponLayer__uset_movement this (deref l_movement))
    (WeaponLayer__uset_multiPlayerType this (deref l_multiPlayerType))
    return 0:i64
# jsig WeaponLayer__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn WeaponLayer__new_8 (p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    returning i64
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_multiPlayerType = (jI p_multiPlayerType)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    (WeaponLayer__clinit)
    local this : i64 = (jnew (deref jcid_WeaponLayer) (deref jsize_WeaponLayer))
    (WeaponLayer__init_8 (deref this) p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeaponLayer__m_setCollidableInferface_1__pO__xCollidableBaseBehavior i64 i64 -> i64
fn WeaponLayer__m_setCollidableInferface_1__pO__xCollidableBaseBehavior (this p_collidableInferface)
    returning i64
    let this = (jI this)
    let p_collidableInferface = (jI p_collidableInferface)
    local l_collidableInferface : i64 = p_collidableInferface
    (MultiPlayerGameLayer__m_setCollidableInferface_1__hO__xCollidableBaseBehavior this (deref l_collidableInferface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_collidableWeaponBehavior this (jm_getCollidableInferface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_initXYZ_3__pIII i64 i64 i64 i64 -> i64
fn WeaponLayer__m_initXYZ_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (WeaponLayer__uset_x this (deref l_x))
    (WeaponLayer__uset_y this (deref l_y))
    (WeaponLayer__uset_z this (deref l_z))
    return 0:i64
# jsig WeaponLayer__m_init_5__pOIIOO__xAllBinaryLayer_int_int_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 -> i64
fn WeaponLayer__m_init_5__pOIIOO__xAllBinaryLayer_int_int_WeaponProperties_ScoreableInterface (this p_sourceLayerInterface p_angle p_otherAngle p_weaponProperties p_scoreable)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreable = (jI p_scoreable)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreable : i64 = p_scoreable
    (jm_setWeaponPropertiesP_1__hO__xWeaponProperties this (deref l_weaponProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setReadyForExplosion_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hO this (jm_getInitAnimationInterfaceP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer this (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xAllBinaryLayer (WeaponLayer__uget_collidableWeaponBehavior this) (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGroupInterfaces_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_scoreable) != 0:i64)))
        (WeaponLayer__uset_scoreableInterface this (deref l_scoreable))
        _;
    (WeaponLayer__uset_totalDamage this 0:i64)
    (WeaponLayer__uset_initDamage this (jm_getDamage_0 (deref l_weaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDestroyed_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_3__hUII (WeaponLayer__uget_movement this) (jm_getSpeed_0 (deref l_weaponProperties)) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_setGroupInterfaces_0 i64 -> i64
fn WeaponLayer__m_setGroupInterfaces_0 (this)
    returning i64
    let this = (jI this)
    local l_basicGroupFactory : i64 = (BasicGroupFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_aget (jm_getGroupInterface_0 (WeaponLayer__uget_sourceLayerInterface this)) 0:i64) == (jgetf_ENEMY (deref l_basicGroupFactory)))))
        (jm_setGroupInterface_1__hU this (jgetf_ENEMY_ARRAY (deref l_basicGroupFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setGroupInterface_1__hU this (jm_getGroupInterface_0 (WeaponLayer__uget_sourceLayerInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WeaponLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn WeaponLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jb ((jt (jm_isExhausted_0 this)) and (jt (jnot (jm_isDestroyed_0 this))))))
        if (jt (jm_isReadyForExplosion_0 this))
            local l_indexedAnimationInterface : i64 = (jm_getAnimationInterface_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_currentFrame : i64 = (jm_getFrame_0 (deref l_indexedAnimationInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_currentFrame) < (ji ((jm_getAnimationSize_0 (deref l_indexedAnimationInterface)) - 1:i64)))))
                (jm_nextFrame_0 (deref l_indexedAnimationInterface))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_setDestroyed_1__hZ this 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_collidableWeaponBehavior : i64 = (jm_getCollidableInferface_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isCollided_0 (deref l_collidableWeaponBehavior)))
                (jm_setAnimationInterface_1__hO this (WeaponLayer__uget_destroyedAnimationInterface this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_stop_0 (jm_getMovement_0 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_setReadyForExplosion_1__hZ this 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_setDestroyed_1__hZ this 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    (jm_process_1__hO (WeaponLayer__uget_movement this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayer__uset_totalDamage this (ji ((WeaponLayer__uget_totalDamage this) + (jm_getDissipation_0 (WeaponLayer__uget_weaponProperties this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_isDestroyed_0 i64 -> i64
fn WeaponLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_destroyed this)
# jsig WeaponLayer__m_damage_2__pII i64 i64 i64 -> i64
fn WeaponLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    (WeaponLayer__uset_totalDamage this (ji ((WeaponLayer__uget_totalDamage this) + (ji ((deref l_damage) * (deref l_damage))))))
    return 0:i64
# jsig WeaponLayer__m_givePoints_1__pI i64 i64 -> i64
fn WeaponLayer__m_givePoints_1__pI (this p_total)
    returning i64
    let this = (jI this)
    let p_total = (jI p_total)
    local l_total : i64 = p_total
    (jm_addPoints_1__hI (WeaponLayer__uget_scoreableInterface this) (ji ((jm_getCompetitionValue_0 (GameConfigurationUtil__s_getInstance_0)) * (deref l_total))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_isExhausted_0 i64 -> i64
fn WeaponLayer__m_isExhausted_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((WeaponLayer__uget_totalDamage this) > (jm_getInitDamage_0 this)))) or (jt (jb ((WeaponLayer__uget_totalDamage this) < 0:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig WeaponLayer__m_getDamage_1__pI i64 i64 -> i64
fn WeaponLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    if (jt (jnot (jm_isExhausted_0 this)))
        local l_total : i64 = (ji ((jm_getInitDamage_0 this) - (WeaponLayer__uget_totalDamage this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_givePoints_1__hI this (deref l_total))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_total)
    return 0:i64
# jsig WeaponLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn WeaponLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (WeaponLayer__uset_destroyed this (deref l_destroyed))
    if (jt (jm_isDestroyed_0 this))
        (WeaponLayer__uset_scoreableInterface this (NoScoreable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (DestroyedLayerProcessor__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WeaponLayer__m_getInitDamage_0 i64 -> i64
fn WeaponLayer__m_getInitDamage_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_initDamage this)
# jsig WeaponLayer__m_setAnimationInterface_1__pO__xAnimation i64 i64 -> i64
fn WeaponLayer__m_setAnimationInterface_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (WeaponLayer__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig WeaponLayer__m_getAnimationInterface_0 i64 -> i64
fn WeaponLayer__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_animationInterface this)
# jsig WeaponLayer__m_getInitAnimationInterfaceP_0 i64 -> i64
fn WeaponLayer__m_getInitAnimationInterfaceP_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_initAnimationInterface this)
# jsig WeaponLayer__m_setInitAnimationInterfaceP_1__pO__xAnimation i64 i64 -> i64
fn WeaponLayer__m_setInitAnimationInterfaceP_1__pO__xAnimation (this p_initAnimationInterface)
    returning i64
    let this = (jI this)
    let p_initAnimationInterface = (jI p_initAnimationInterface)
    local l_initAnimationInterface : i64 = p_initAnimationInterface
    (WeaponLayer__uset_initAnimationInterface this (deref l_initAnimationInterface))
    return 0:i64
# jsig WeaponLayer__m_getDestroyedAnimationInterface_0 i64 -> i64
fn WeaponLayer__m_getDestroyedAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_destroyedAnimationInterface this)
# jsig WeaponLayer__m_getOwnerLayerInterface_0 i64 -> i64
fn WeaponLayer__m_getOwnerLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_sourceLayerInterface this)
# jsig WeaponLayer__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer i64 i64 -> i64
fn WeaponLayer__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (WeaponLayer__uset_sourceLayerInterface this (deref l_sourceLayerInterface))
    return 0:i64
# jsig WeaponLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn WeaponLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (WeaponLayer__uget_animationInterface this) (deref l_graphics) (ji ((jm_getX_0 (deref l_viewPosition)) - (jm_getHalfWidth_0 this))) (ji ((jm_getY_0 (deref l_viewPosition)) - (jm_getHalfHeight_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn WeaponLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (WeaponLayer__uget_animationInterface this) (deref l_graphics) (ji ((jm_getX_0 (deref l_viewPosition)) - (jm_getHalfWidth_0 this))) (ji ((jm_getY_0 (deref l_viewPosition)) - (jm_getHalfHeight_0 this))) (ji ((jm_getZ_0 (deref l_viewPosition)) - (jm_getHalfDepth_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayer__m_getMovement_0 i64 -> i64
fn WeaponLayer__m_getMovement_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_movement this)
# jsig WeaponLayer__m_setMovement_1__pO__xMovement i64 i64 -> i64
fn WeaponLayer__m_setMovement_1__pO__xMovement (this p_movement)
    returning i64
    let this = (jI this)
    let p_movement = (jI p_movement)
    local l_movement : i64 = p_movement
    (WeaponLayer__uset_movement this (deref l_movement))
    return 0:i64
# jsig WeaponLayer__m_getType_0 i64 -> i64
fn WeaponLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__s_getStaticType_0)
# jsig WeaponLayer__s_getStaticType_0 -> i64
fn WeaponLayer__s_getStaticType_0 ()
    returning i64
    (WeaponLayer__clinit)
    return 0:i64
# jsig WeaponLayer__m_getMultiPlayerType_0 i64 -> i64
fn WeaponLayer__m_getMultiPlayerType_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_multiPlayerType this)
# jsig WeaponLayer__m_setWeaponPropertiesP_1__pO__xWeaponProperties i64 i64 -> i64
fn WeaponLayer__m_setWeaponPropertiesP_1__pO__xWeaponProperties (this p_weaponProperties)
    returning i64
    let this = (jI this)
    let p_weaponProperties = (jI p_weaponProperties)
    local l_weaponProperties : i64 = p_weaponProperties
    (WeaponLayer__uset_weaponProperties this (deref l_weaponProperties))
    return 0:i64
# jsig WeaponLayer__m_getWeaponPropertiesP_0 i64 -> i64
fn WeaponLayer__m_getWeaponPropertiesP_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponLayer__uget_weaponProperties this)
# jsig WeaponLayer__m_implmentsTickableInterface_0 i64 -> i64
fn WeaponLayer__m_implmentsTickableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig WeaponLayer__m_set_1__pO__xGL i64 i64 -> i64
fn WeaponLayer__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jm_set_1__hO__xGL (WeaponLayer__uget_initAnimationInterface this) (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.part.weapon
# jclass BasicProjectileWeaponPart extends BasicWeaponPart
# jfield BasicProjectileWeaponPart weaponLayerCircularStaticPool
global BasicProjectileWeaponPart__sinit = 0:i64
# jsig BasicProjectileWeaponPart__clinit -> i64
fn BasicProjectileWeaponPart__clinit ()
    returning i64
    if ((deref BasicProjectileWeaponPart__sinit) != 0:i64)
        return 0:i64
    BasicProjectileWeaponPart__sinit = 1:i64
    (BasicWeaponPart__clinit)
    return 0:i64
# jsig BasicProjectileWeaponPart__initFields i64 -> i64
fn BasicProjectileWeaponPart__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicProjectileWeaponPart__s_createBasicProjectileWeaponPart_2__pOO i64 i64 -> i64
fn BasicProjectileWeaponPart__s_createBasicProjectileWeaponPart_2__pOO (p_animationInterface p_weaponLayerCircularStaticPool)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    (BasicProjectileWeaponPart__clinit)
    local l_animationInterface : i64 = p_animationInterface
    local l_weaponLayerCircularStaticPool : i64 = p_weaponLayerCircularStaticPool
    return (BasicProjectileWeaponPart__new_6 (deref l_animationInterface) (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER) (deref l_weaponLayerCircularStaticPool) (WeaponProperties__sget_NULL_WEAPON_PROPERTIES) (NoScoreable__s_getInstance_0) (RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP))
# jsig BasicProjectileWeaponPart__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicProjectileWeaponPart__init_6 (this p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    local l_animationInterface : i64 = p_animationInterface
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_weaponLayerCircularStaticPool : i64 = p_weaponLayerCircularStaticPool
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreableInterface : i64 = p_scoreableInterface
    local l_relativeRelationship : i64 = p_relativeRelationship
    (BasicWeaponPart__init_5 this (deref l_animationInterface) (deref l_sourceLayerInterface) (deref l_weaponProperties) (deref l_scoreableInterface) (deref l_relativeRelationship))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProjectileWeaponPart__initFields this)
    (BasicProjectileWeaponPart__uset_weaponLayerCircularStaticPool this (deref l_weaponLayerCircularStaticPool))
    return 0:i64
# jsig BasicProjectileWeaponPart__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn BasicProjectileWeaponPart__new_6 (p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    (BasicProjectileWeaponPart__clinit)
    local this : i64 = (jnew (deref jcid_BasicProjectileWeaponPart) (deref jsize_BasicProjectileWeaponPart))
    (BasicProjectileWeaponPart__init_6 (deref this) p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_weaponProperties p_scoreableInterface p_relativeRelationship)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 -> i64
fn BasicProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface (this p_allbinaryLayerManager p_angle p_otherAngle p_weaponProperties p_scoreableInterface)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreableInterface : i64 = p_scoreableInterface
    local l_weaponLayer : i64 = (jm_getInstanceWeaponLayer_8__hUIIIIIOO (BasicProjectileWeaponPart__uget_weaponLayerCircularStaticPool this) (jm_getOwnerLayerInterface_0 this) (jm_getX_0 (BasicProjectileWeaponPart__uget_relativeRelationship this)) (jm_getY_0 (BasicProjectileWeaponPart__uget_relativeRelationship this)) (jm_getZ_0 (BasicProjectileWeaponPart__uget_relativeRelationship this)) (deref l_angle) (deref l_otherAngle) (deref l_weaponProperties) (deref l_scoreableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_allbinaryLayerManager) (jr_strOf (deref l_weaponLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass StraightMultiProjectileWeaponPart extends BasicWeaponPart
# jfield StraightMultiProjectileWeaponPart weaponLayerCircularStaticPool total noDecimalTrigTable
global StraightMultiProjectileWeaponPart__sinit = 0:i64
# jsig StraightMultiProjectileWeaponPart__clinit -> i64
fn StraightMultiProjectileWeaponPart__clinit ()
    returning i64
    if ((deref StraightMultiProjectileWeaponPart__sinit) != 0:i64)
        return 0:i64
    StraightMultiProjectileWeaponPart__sinit = 1:i64
    (BasicWeaponPart__clinit)
    return 0:i64
# jsig StraightMultiProjectileWeaponPart__initFields i64 -> i64
fn StraightMultiProjectileWeaponPart__initFields (this)
    returning i64
    let this = (jI this)
    (StraightMultiProjectileWeaponPart__uset_noDecimalTrigTable this (NoDecimalTrigTable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StraightMultiProjectileWeaponPart__s_createStraightMultiProjectileWeaponPart_2__pOO i64 i64 -> i64
fn StraightMultiProjectileWeaponPart__s_createStraightMultiProjectileWeaponPart_2__pOO (p_animationInterface p_weaponLayerCircularStaticPool)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    (StraightMultiProjectileWeaponPart__clinit)
    local l_animationInterface : i64 = p_animationInterface
    local l_weaponLayerCircularStaticPool : i64 = p_weaponLayerCircularStaticPool
    return (StraightMultiProjectileWeaponPart__new_7 (deref l_animationInterface) (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER) (deref l_weaponLayerCircularStaticPool) 2:i64 (WeaponProperties__sget_NULL_WEAPON_PROPERTIES) (NoScoreable__s_getInstance_0) (RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP))
# jsig StraightMultiProjectileWeaponPart__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn StraightMultiProjectileWeaponPart__init_7 (this p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    let p_total = (jI p_total)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    local l_animationInterface : i64 = p_animationInterface
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_weaponLayerCircularStaticPool : i64 = p_weaponLayerCircularStaticPool
    local l_total : i64 = p_total
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreableInterface : i64 = p_scoreableInterface
    local l_relativeRelationship : i64 = p_relativeRelationship
    (BasicWeaponPart__init_5 this (deref l_animationInterface) (deref l_sourceLayerInterface) (deref l_weaponProperties) (deref l_scoreableInterface) (deref l_relativeRelationship))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StraightMultiProjectileWeaponPart__initFields this)
    (StraightMultiProjectileWeaponPart__uset_total this (deref l_total))
    (StraightMultiProjectileWeaponPart__uset_weaponLayerCircularStaticPool this (deref l_weaponLayerCircularStaticPool))
    return 0:i64
# jsig StraightMultiProjectileWeaponPart__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn StraightMultiProjectileWeaponPart__new_7 (p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    let p_total = (jI p_total)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    (StraightMultiProjectileWeaponPart__clinit)
    local this : i64 = (jnew (deref jcid_StraightMultiProjectileWeaponPart) (deref jsize_StraightMultiProjectileWeaponPart))
    (StraightMultiProjectileWeaponPart__init_7 (deref this) p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StraightMultiProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 -> i64
fn StraightMultiProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface (this p_allbinaryLayerManager p_angle p_otherAngle p_weaponProperties p_scoreableInterface)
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
    local l_sourceLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_reducedWidth : i64 = (jidiv (ji ((jm_getWidth_0 (deref l_sourceLayerInterface)) * 8:i64)) 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jishr (deref l_reducedWidth) 1:i64)
    local l_x : i64 = (jm_getX_0 (StraightMultiProjectileWeaponPart__uget_relativeRelationship this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 (StraightMultiProjectileWeaponPart__uget_relativeRelationship this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sine : i64 = 0:i64
    local l_beamX : i64 = 0:i64
    local l_cosine : i64 = 0:i64
    local l_beamY : i64 = 0:i64
    local l_weaponLayer : i64 = 0:i64
    local l_increment : i64 = (jidiv (deref l_reducedWidth) (ji ((StraightMultiProjectileWeaponPart__uget_total this) - 1:i64)))
    local l_next : i64 = (ji (0:i64 - (deref l_halfWidth)))
    local l_index : i64 = 0:i64
    local jfirst_N74375 : bool = true
    loop ()
        if (not (deref jfirst_N74375))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74375 = false
        if (not (jt (jb ((deref l_index) < (StraightMultiProjectileWeaponPart__uget_total this)))))
            break;
        l_sine = (jlmul (deref l_next) (jm_sin_1__hI (StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable this) (deref l_angle)))
        if ((deref jexc) != 0:i64)
            break;
        l_beamX = (ji (jldiv (deref l_sine) (jgetf_SCALE (StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable this))))
        l_cosine = (jlmul (deref l_next) (jm_cos_1__hI (StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable this) (deref l_angle)))
        if ((deref jexc) != 0:i64)
            break;
        l_beamY = (ji (0:i64 - (ji (jldiv (deref l_cosine) (jgetf_SCALE (StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable this))))))
        l_weaponLayer = (jm_getInstanceWeaponLayer_8__hOIIIIIOO__xAllBinaryLayer_int_int_int_int_int_WeaponProperties_ScoreableInterface (StraightMultiProjectileWeaponPart__uget_weaponLayerCircularStaticPool this) (deref l_sourceLayerInterface) (ji ((deref l_x) + (deref l_beamX))) (ji ((deref l_y) + (deref l_beamY))) 0:i64 (deref l_angle) (deref l_otherAngle) (deref l_weaponProperties) (deref l_scoreableInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_allbinaryLayerManager) (jr_strOf (deref l_weaponLayer)))
        if ((deref jexc) != 0:i64)
            break;
        l_next = (ji ((deref l_next) + (deref l_increment)))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


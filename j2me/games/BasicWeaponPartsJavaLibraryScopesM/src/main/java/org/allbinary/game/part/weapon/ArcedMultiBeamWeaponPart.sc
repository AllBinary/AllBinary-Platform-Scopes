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
# jclass ArcedMultiBeamWeaponPart extends BasicWeaponPart
# jfield ArcedMultiBeamWeaponPart weaponLayerCircularStaticPool total TOTAL_ANGLE
global ArcedMultiBeamWeaponPart__sinit = 0:i64
# jsig ArcedMultiBeamWeaponPart__clinit -> i64
fn ArcedMultiBeamWeaponPart__clinit ()
    returning i64
    if ((deref ArcedMultiBeamWeaponPart__sinit) != 0:i64)
        return 0:i64
    ArcedMultiBeamWeaponPart__sinit = 1:i64
    (BasicWeaponPart__clinit)
    return 0:i64
# jsig ArcedMultiBeamWeaponPart__initFields i64 -> i64
fn ArcedMultiBeamWeaponPart__initFields (this)
    returning i64
    let this = (jI this)
    (ArcedMultiBeamWeaponPart__uset_TOTAL_ANGLE this (ji (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArcedMultiBeamWeaponPart__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ArcedMultiBeamWeaponPart__init_7 (this p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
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
    (ArcedMultiBeamWeaponPart__initFields this)
    (ArcedMultiBeamWeaponPart__uset_total this (deref l_total))
    (ArcedMultiBeamWeaponPart__uset_weaponLayerCircularStaticPool this (deref l_weaponLayerCircularStaticPool))
    return 0:i64
# jsig ArcedMultiBeamWeaponPart__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ArcedMultiBeamWeaponPart__new_7 (p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponLayerCircularStaticPool = (jI p_weaponLayerCircularStaticPool)
    let p_total = (jI p_total)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    (ArcedMultiBeamWeaponPart__clinit)
    local this : i64 = (jnew (deref jcid_ArcedMultiBeamWeaponPart) (deref jsize_ArcedMultiBeamWeaponPart))
    (ArcedMultiBeamWeaponPart__init_7 (deref this) p_animationInterface p_sourceLayerInterface p_weaponLayerCircularStaticPool p_total p_weaponProperties p_scoreableInterface p_relativeRelationship)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArcedMultiBeamWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 -> i64
fn ArcedMultiBeamWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface (this p_allbinaryLayerManager p_angle p_otherAngle p_weaponProperties p_scoreableInterface)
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
    local l_increment : i64 = (jr_i16 (jidiv (ji ((ArcedMultiBeamWeaponPart__uget_total this) - 1:i64)) (ArcedMultiBeamWeaponPart__uget_TOTAL_ANGLE this)))
    local l_minAngle : i64 = (jr_i16 (ji ((deref l_angle) - (jishr (ji ((deref l_increment) * (ArcedMultiBeamWeaponPart__uget_total this))) 1:i64))))
    local l_next : i64 = 0:i64
    local l_weaponLayer : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73868 : bool = true
    loop ()
        if (not (deref jfirst_N73868))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73868 = false
        if (not (jt (jb ((deref l_index) < (ArcedMultiBeamWeaponPart__uget_total this)))))
            break;
        l_weaponLayer = (jm_getInstanceWeaponLayer_8__hUIIIIIOO (ArcedMultiBeamWeaponPart__uget_weaponLayerCircularStaticPool this) (jm_getOwnerLayerInterface_0 this) (jm_getX_0 (ArcedMultiBeamWeaponPart__uget_relativeRelationship this)) (jm_getY_0 (ArcedMultiBeamWeaponPart__uget_relativeRelationship this)) 0:i64 (ji ((deref l_minAngle) + (deref l_increment))) (deref l_otherAngle) (deref l_weaponProperties) (deref l_scoreableInterface))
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


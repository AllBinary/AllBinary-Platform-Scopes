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
# jclass BasicWeaponPart extends Object implements PartInterface SalvoInterface
# jfield BasicWeaponPart animationInterface ownerLayerInterface weaponProperties scoreableInterface relativeRelationship
global BasicWeaponPart__sinit = 0:i64
global BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART = 0:i64
# jsig BasicWeaponPart__sget_NULL_BASIC_WEAPON_PART -> i64
fn BasicWeaponPart__sget_NULL_BASIC_WEAPON_PART ()
    returning i64
    (BasicWeaponPart__clinit)
    return (deref BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART)
# jsig BasicWeaponPart__sset_NULL_BASIC_WEAPON_PART i64 -> i64
fn BasicWeaponPart__sset_NULL_BASIC_WEAPON_PART (v)
    returning i64
    let v = (jI v)
    (BasicWeaponPart__clinit)
    BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART = v
    return v
# jsig BasicWeaponPart__clinit -> i64
fn BasicWeaponPart__clinit ()
    returning i64
    if ((deref BasicWeaponPart__sinit) != 0:i64)
        return 0:i64
    BasicWeaponPart__sinit = 1:i64
    (Object__clinit)
    BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART = (BasicWeaponPart__s_createBasicWeaponPart_1__hU (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    return 0:i64
# jsig BasicWeaponPart__initFields i64 -> i64
fn BasicWeaponPart__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWeaponPart__uset_animationInterface this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__uset_ownerLayerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__uset_weaponProperties this (WeaponProperties__sget_NULL_WEAPON_PROPERTIES))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__uset_scoreableInterface this (NoScoreable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__uset_relativeRelationship this (RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPart__s_createBasicWeaponPart_1__pO i64 -> i64
fn BasicWeaponPart__s_createBasicWeaponPart_1__pO (p_animationInterface)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    (BasicWeaponPart__clinit)
    local l_animationInterface : i64 = p_animationInterface
    return (BasicWeaponPart__new_5 (deref l_animationInterface) (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER) (WeaponProperties__sget_NULL_WEAPON_PROPERTIES) (NoScoreable__s_getInstance_0) (RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP))
# jsig BasicWeaponPart__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn BasicWeaponPart__init_5 (this p_animationInterface p_sourceLayerInterface p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    local l_animationInterface : i64 = p_animationInterface
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreableInterface : i64 = p_scoreableInterface
    local l_relativeRelationship : i64 = p_relativeRelationship
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__initFields this)
    (jm_init_4__hOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship this (deref l_sourceLayerInterface) (deref l_weaponProperties) (deref l_scoreableInterface) (deref l_relativeRelationship))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hO__xAnimation this (deref l_animationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPart__new_5 i64 i64 i64 i64 i64 -> i64
fn BasicWeaponPart__new_5 (p_animationInterface p_sourceLayerInterface p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    (BasicWeaponPart__clinit)
    local this : i64 = (jnew (deref jcid_BasicWeaponPart) (deref jsize_BasicWeaponPart))
    (BasicWeaponPart__init_5 (deref this) p_animationInterface p_sourceLayerInterface p_weaponProperties p_scoreableInterface p_relativeRelationship)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWeaponPart__m_init_4__pOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship i64 i64 i64 i64 i64 -> i64
fn BasicWeaponPart__m_init_4__pOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship (this p_sourceLayerInterface p_weaponProperties p_scoreableInterface p_relativeRelationship)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreableInterface = (jI p_scoreableInterface)
    let p_relativeRelationship = (jI p_relativeRelationship)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreableInterface : i64 = p_scoreableInterface
    local l_relativeRelationship : i64 = p_relativeRelationship
    (jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer this (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWeaponProperties_1__hO__xWeaponProperties this (deref l_weaponProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPart__uset_scoreableInterface this (deref l_scoreableInterface))
    (BasicWeaponPart__uset_relativeRelationship this (deref l_relativeRelationship))
    return 0:i64
# jsig BasicWeaponPart__m_process_3__pOII__xAllBinaryLayerManager_short_short i64 i64 i64 i64 -> i64
fn BasicWeaponPart__m_process_3__pOII__xAllBinaryLayerManager_short_short (this p_allbinaryLayerManager p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (jm_processScore_5__hOIIOO this (deref l_allbinaryLayerManager) (deref l_angle) (deref l_otherAngle) (jm_getWeaponProperties_0 this) (BasicWeaponPart__uget_scoreableInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 -> i64
fn BasicWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface (this p_allbinaryLayerManager p_angle p_otherAngle p_weaponProperties p_scoreableInterface)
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
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPart__m_getOwnerLayerInterface_0 i64 -> i64
fn BasicWeaponPart__m_getOwnerLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWeaponPart__uget_ownerLayerInterface this)
# jsig BasicWeaponPart__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer i64 i64 -> i64
fn BasicWeaponPart__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer (this p_ownerLayerInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    (BasicWeaponPart__uset_ownerLayerInterface this (deref l_ownerLayerInterface))
    return 0:i64
# jsig BasicWeaponPart__m_getAnimationInterface_0 i64 -> i64
fn BasicWeaponPart__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWeaponPart__uget_animationInterface this)
# jsig BasicWeaponPart__m_setAnimationInterface_1__pO__xAnimation i64 i64 -> i64
fn BasicWeaponPart__m_setAnimationInterface_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (BasicWeaponPart__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig BasicWeaponPart__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BasicWeaponPart__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 (jm_getOwnerLayerInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewX : i64 = (jm_getX_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewY : i64 = (jm_getY_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (BasicWeaponPart__uget_animationInterface this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPart__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn BasicWeaponPart__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig BasicWeaponPart__m_getWeaponProperties_0 i64 -> i64
fn BasicWeaponPart__m_getWeaponProperties_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWeaponPart__uget_weaponProperties this)
# jsig BasicWeaponPart__m_setWeaponProperties_1__pO__xWeaponProperties i64 i64 -> i64
fn BasicWeaponPart__m_setWeaponProperties_1__pO__xWeaponProperties (this p_weaponProperties)
    returning i64
    let this = (jI this)
    let p_weaponProperties = (jI p_weaponProperties)
    local l_weaponProperties : i64 = p_weaponProperties
    (BasicWeaponPart__uset_weaponProperties this (deref l_weaponProperties))
    return 0:i64


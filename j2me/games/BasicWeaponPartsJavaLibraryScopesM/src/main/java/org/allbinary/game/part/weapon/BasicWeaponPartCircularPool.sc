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
# jclass BasicWeaponPartCircularPool extends Object
# jfield BasicWeaponPartCircularPool lockObject basicWeaponPart
global BasicWeaponPartCircularPool__sinit = 0:i64
global BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL = 0:i64
# jsig BasicWeaponPartCircularPool__sget_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL -> i64
fn BasicWeaponPartCircularPool__sget_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL ()
    returning i64
    (BasicWeaponPartCircularPool__clinit)
    return (deref BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL)
# jsig BasicWeaponPartCircularPool__sset_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL i64 -> i64
fn BasicWeaponPartCircularPool__sset_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL (v)
    returning i64
    let v = (jI v)
    (BasicWeaponPartCircularPool__clinit)
    BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL = v
    return v
# jsig BasicWeaponPartCircularPool__clinit -> i64
fn BasicWeaponPartCircularPool__clinit ()
    returning i64
    if ((deref BasicWeaponPartCircularPool__sinit) != 0:i64)
        return 0:i64
    BasicWeaponPartCircularPool__sinit = 1:i64
    (Object__clinit)
    BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL = (BasicWeaponPartCircularPool__new_0)
    return 0:i64
# jsig BasicWeaponPartCircularPool__initFields i64 -> i64
fn BasicWeaponPartCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWeaponPartCircularPool__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeaponPartCircularPool__uset_basicWeaponPart this (BasicWeaponPart__sget_NULL_BASIC_WEAPON_PART))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPartCircularPool__init_0 i64 -> i64
fn BasicWeaponPartCircularPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicWeaponPartCircularPool__initFields this)
# jsig BasicWeaponPartCircularPool__new_0 -> i64
fn BasicWeaponPartCircularPool__new_0 ()
    returning i64
    (BasicWeaponPartCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_BasicWeaponPartCircularPool) (deref jsize_BasicWeaponPartCircularPool))
    (BasicWeaponPartCircularPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWeaponPartCircularPool__m_init_1__pO__xBasicWeaponPartFactoryInterface i64 i64 -> i64
fn BasicWeaponPartCircularPool__m_init_1__pO__xBasicWeaponPartFactoryInterface (this p_basicWeaponPartFactoryInterface)
    returning i64
    let this = (jI this)
    let p_basicWeaponPartFactoryInterface = (jI p_basicWeaponPartFactoryInterface)
    local l_basicWeaponPartFactoryInterface : i64 = p_basicWeaponPartFactoryInterface
    (BasicWeaponPartCircularPool__uset_basicWeaponPart this (jm_getInstance_0 (deref l_basicWeaponPartFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeaponPartCircularPool__m_getInstance_4__pOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship i64 i64 i64 i64 i64 -> i64
fn BasicWeaponPartCircularPool__m_getInstance_4__pOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship (this p_sourceLayerInterface p_weaponProperties p_scoreableInterface p_relativeRelationship)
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
    (jm_init_4__hOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship (BasicWeaponPartCircularPool__uget_basicWeaponPart this) (deref l_sourceLayerInterface) (deref l_weaponProperties) (deref l_scoreableInterface) (deref l_relativeRelationship))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicWeaponPartCircularPool__uget_basicWeaponPart this)


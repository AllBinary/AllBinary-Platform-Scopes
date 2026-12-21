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
# jclass WeaponLayerCircularPool extends AllBinaryLayerCircularPool
global WeaponLayerCircularPool__sinit = 0:i64
# jsig WeaponLayerCircularPool__clinit -> i64
fn WeaponLayerCircularPool__clinit ()
    returning i64
    if ((deref WeaponLayerCircularPool__sinit) != 0:i64)
        return 0:i64
    WeaponLayerCircularPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    return 0:i64
# jsig WeaponLayerCircularPool__initFields i64 -> i64
fn WeaponLayerCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WeaponLayerCircularPool__init_0 i64 -> i64
fn WeaponLayerCircularPool__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerCircularPool__initFields this)
    return 0:i64
# jsig WeaponLayerCircularPool__new_0 -> i64
fn WeaponLayerCircularPool__new_0 ()
    returning i64
    (WeaponLayerCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_WeaponLayerCircularPool) (deref jsize_WeaponLayerCircularPool))
    (WeaponLayerCircularPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeaponLayerCircularPool__m_getInstanceWeaponLayer_8__pOIIIIIOO__xAllBinaryLayer_int_int_int_int_int_WeaponProperties_ScoreableInterface i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn WeaponLayerCircularPool__m_getInstanceWeaponLayer_8__pOIIIIIOO__xAllBinaryLayer_int_int_int_int_int_WeaponProperties_ScoreableInterface (this p_sourceLayerInterface p_x p_y p_z p_angle p_otherAngle p_weaponProperties p_scoreable)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_scoreable = (jI p_scoreable)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_weaponProperties : i64 = p_weaponProperties
    local l_scoreable : i64 = p_scoreable
    local l_weaponLayer : i64 = (AllBinaryLayerCircularPool__m_getNextInstance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initXYZ_3__hIII (deref l_weaponLayer) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_5__hOIIOO__xAllBinaryLayer_int_int_WeaponProperties_ScoreableInterface (deref l_weaponLayer) (deref l_sourceLayerInterface) (deref l_angle) (deref l_otherAngle) (deref l_weaponProperties) (deref l_scoreable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_weaponLayer)


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.behavior.topview
# jclass CharacterFrictionProperties extends FrictionProperties
# jfield CharacterFrictionProperties WATER_FRICTION_NOMINATOR AIR_FRICTION_NOMINATOR COLLISION_FRICTION_NOMINATOR
global CharacterFrictionProperties__sinit = 0:i64
# jsig CharacterFrictionProperties__clinit -> i64
fn CharacterFrictionProperties__clinit ()
    returning i64
    if ((deref CharacterFrictionProperties__sinit) != 0:i64)
        return 0:i64
    CharacterFrictionProperties__sinit = 1:i64
    (FrictionProperties__clinit)
    return 0:i64
# jsig CharacterFrictionProperties__initFields i64 -> i64
fn CharacterFrictionProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CharacterFrictionProperties__init_3 i64 i64 i64 i64 -> i64
fn CharacterFrictionProperties__init_3 (this p_airFriction p_waterFriction p_collisionFriction)
    returning i64
    let this = (jI this)
    let p_airFriction = (jI p_airFriction)
    let p_waterFriction = (jI p_waterFriction)
    let p_collisionFriction = (jI p_collisionFriction)
    local l_airFriction : i64 = p_airFriction
    local l_waterFriction : i64 = p_waterFriction
    local l_collisionFriction : i64 = p_collisionFriction
    (FrictionProperties__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterFrictionProperties__initFields this)
    (CharacterFrictionProperties__uset_AIR_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_airFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterFrictionProperties__uset_COLLISION_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_collisionFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterFrictionProperties__uset_WATER_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_waterFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CharacterFrictionProperties__new_3 i64 i64 i64 -> i64
fn CharacterFrictionProperties__new_3 (p_airFriction p_waterFriction p_collisionFriction)
    returning i64
    let p_airFriction = (jI p_airFriction)
    let p_waterFriction = (jI p_waterFriction)
    let p_collisionFriction = (jI p_collisionFriction)
    (CharacterFrictionProperties__clinit)
    local this : i64 = (jnew (deref jcid_CharacterFrictionProperties) (deref jsize_CharacterFrictionProperties))
    (CharacterFrictionProperties__init_3 (deref this) p_airFriction p_waterFriction p_collisionFriction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CharacterFrictionProperties__m_getWATER_FRICTION_NOMINATOR_0 i64 -> i64
fn CharacterFrictionProperties__m_getWATER_FRICTION_NOMINATOR_0 (this)
    returning i64
    let this = (jI this)
    return (CharacterFrictionProperties__uget_WATER_FRICTION_NOMINATOR this)
# jsig CharacterFrictionProperties__m_getAIR_FRICTION_NOMINATOR_0 i64 -> i64
fn CharacterFrictionProperties__m_getAIR_FRICTION_NOMINATOR_0 (this)
    returning i64
    let this = (jI this)
    return (CharacterFrictionProperties__uget_AIR_FRICTION_NOMINATOR this)
# jsig CharacterFrictionProperties__m_getCOLLISION_FRICTION_NOMINATOR_0 i64 -> i64
fn CharacterFrictionProperties__m_getCOLLISION_FRICTION_NOMINATOR_0 (this)
    returning i64
    let this = (jI this)
    return (CharacterFrictionProperties__uget_COLLISION_FRICTION_NOMINATOR this)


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
# jclass AnalogInputBuilder extends Object
global AnalogInputBuilder__sinit = 0:i64
global AnalogInputBuilder__sv_instance = 0:i64
# jsig AnalogInputBuilder__sget_instance -> i64
fn AnalogInputBuilder__sget_instance ()
    returning i64
    (AnalogInputBuilder__clinit)
    return (deref AnalogInputBuilder__sv_instance)
# jsig AnalogInputBuilder__sset_instance i64 -> i64
fn AnalogInputBuilder__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnalogInputBuilder__clinit)
    AnalogInputBuilder__sv_instance = v
    return v
# jsig AnalogInputBuilder__clinit -> i64
fn AnalogInputBuilder__clinit ()
    returning i64
    if ((deref AnalogInputBuilder__sinit) != 0:i64)
        return 0:i64
    AnalogInputBuilder__sinit = 1:i64
    (Object__clinit)
    AnalogInputBuilder__sv_instance = (AnalogInputBuilder__new_0)
    return 0:i64
# jsig AnalogInputBuilder__initFields i64 -> i64
fn AnalogInputBuilder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnalogInputBuilder__init_0 i64 -> i64
fn AnalogInputBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnalogInputBuilder__initFields this)
# jsig AnalogInputBuilder__new_0 -> i64
fn AnalogInputBuilder__new_0 ()
    returning i64
    (AnalogInputBuilder__clinit)
    local this : i64 = (jnew (deref jcid_AnalogInputBuilder) (deref jsize_AnalogInputBuilder))
    (AnalogInputBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogInputBuilder__s_getInstance_0 -> i64
fn AnalogInputBuilder__s_getInstance_0 ()
    returning i64
    (AnalogInputBuilder__clinit)
    return (AnalogInputBuilder__sget_instance)
# jsig AnalogInputBuilder__m_disable_2__pAO__xGameInputProcessorA_CollidableDestroyableDamageableLayer i64 i64 i64 -> i64
fn AnalogInputBuilder__m_disable_2__pAO__xGameInputProcessorA_CollidableDestroyableDamageableLayer (this p_inputProcessorArray p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_inputProcessorArray = (jI p_inputProcessorArray)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_inputProcessorArray : i64 = p_inputProcessorArray
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_UP) (SpecialUpGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_DOWN) (SpecialDownGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_RIGHT) (SpecialRightGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_LEFT) (SpecialLeftGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_KEY_NUM0) (Special1GameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_KEY_NUM5) (Special3GameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogInputBuilder__m_enable_2__pAO__xGameInputProcessorA_CollidableDestroyableDamageableLayer i64 i64 i64 -> i64
fn AnalogInputBuilder__m_enable_2__pAO__xGameInputProcessorA_CollidableDestroyableDamageableLayer (this p_inputProcessorArray p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_inputProcessorArray = (jI p_inputProcessorArray)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_inputProcessorArray : i64 = p_inputProcessorArray
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_UP) (SpecialAnalogUpGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_DOWN) (SpecialAnalogDownGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_RIGHT) (SpecialAnalogRightGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_LEFT) (SpecialAnalogLeftGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_KEY_NUM0) (SpecialAnalogLeftTriggerGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_inputProcessorArray) (Canvas__sget_KEY_NUM5) (SpecialAnalogRightTriggerGameInputProcessor__new_1 (deref l_collidableDestroyableDamageableLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


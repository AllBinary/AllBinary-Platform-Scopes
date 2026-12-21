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
# jpackage org.allbinary.game.input
# jclass PCGameInputMapping extends PersistentInputMapping
global PCGameInputMapping__sinit = 0:i64
# jsig PCGameInputMapping__clinit -> i64
fn PCGameInputMapping__clinit ()
    returning i64
    if ((deref PCGameInputMapping__sinit) != 0:i64)
        return 0:i64
    PCGameInputMapping__sinit = 1:i64
    (PersistentInputMapping__clinit)
    return 0:i64
# jsig PCGameInputMapping__initFields i64 -> i64
fn PCGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PCGameInputMapping__init_0 i64 -> i64
fn PCGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PersistentInputMapping__init_1 this (jgetf_SAVED_INPUT_CONFIGURATION_RECORD_ID (GamePersistanceStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCGameInputMapping__initFields this)
    return 0:i64
# jsig PCGameInputMapping__new_0 -> i64
fn PCGameInputMapping__new_0 ()
    returning i64
    (PCGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_PCGameInputMapping) (deref jsize_PCGameInputMapping))
    (PCGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCGameInputMapping__m_init_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn PCGameInputMapping__m_init_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_putF_3__hSOS (PCGameInputMapping__uget_logUtil this) (jgetf_START (PCGameInputMapping__uget_commonStrings this)) this (jgetf_INIT (PCGameInputMapping__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCKeyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__m_init_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getTotalMapped_0 this) == 0:i64))) or (jt (jm_isDefaultNew_0 this)))))
        (jm_addMapping_1__hU (jm_getInputMapping_0 this) (jm_getDefault_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_save_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PCGameInputMapping__m_isDelete_1__pO__xInput i64 i64 -> i64
fn PCGameInputMapping__m_isDelete_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_DEL (PCKeyFactory__s_getInstance_0)))))
        return 1:i64
    else
        return 0:i64
# jsig PCGameInputMapping__m_isSystemInput_1__pO__xInput i64 i64 -> i64
fn PCGameInputMapping__m_isSystemInput_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return 0:i64


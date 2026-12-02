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
# jpackage org.allbinary.game.configuration
# jclass GameConfigurationGauge extends Gauge
global GameConfigurationGauge__sinit = 0:i64
# jsig GameConfigurationGauge__clinit -> i64
fn GameConfigurationGauge__clinit ()
    returning i64
    if ((deref GameConfigurationGauge__sinit) != 0:i64)
        return 0:i64
    GameConfigurationGauge__sinit = 1:i64
    (Gauge__clinit)
    return 0:i64
# jsig GameConfigurationGauge__initFields i64 -> i64
fn GameConfigurationGauge__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameConfigurationGauge__init_1 i64 i64 -> i64
fn GameConfigurationGauge__init_1 (this p_gameConfiguration)
    returning i64
    let this = (jI this)
    let p_gameConfiguration = (jI p_gameConfiguration)
    local l_gameConfiguration : i64 = p_gameConfiguration
    (Gauge__init_4 this (jm_getName_0 (deref l_gameConfiguration)) (jm_booleanValue_0 (jm_isModifiable_0 (deref l_gameConfiguration))) (ji ((jm_intValue_0 (jm_getMaxValue_0 (deref l_gameConfiguration))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))) (ji ((jm_intValue_0 (jm_getValue_0 (deref l_gameConfiguration))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationGauge__initFields this)
    return 0:i64
# jsig GameConfigurationGauge__new_1 i64 -> i64
fn GameConfigurationGauge__new_1 (p_gameConfiguration)
    returning i64
    let p_gameConfiguration = (jI p_gameConfiguration)
    (GameConfigurationGauge__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationGauge) (deref jsize_GameConfigurationGauge))
    (GameConfigurationGauge__init_1 (deref this) p_gameConfiguration)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


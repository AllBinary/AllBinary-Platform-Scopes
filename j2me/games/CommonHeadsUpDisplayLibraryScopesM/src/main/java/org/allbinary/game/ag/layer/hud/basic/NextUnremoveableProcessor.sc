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
# jpackage org.allbinary.game.ag.layer.hud.basic
# jclass NextUnremoveableProcessor extends Processor
# jfield NextUnremoveableProcessor updateMeasurementProcessor
global NextUnremoveableProcessor__sinit = 0:i64
# jsig NextUnremoveableProcessor__clinit -> i64
fn NextUnremoveableProcessor__clinit ()
    returning i64
    if ((deref NextUnremoveableProcessor__sinit) != 0:i64)
        return 0:i64
    NextUnremoveableProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig NextUnremoveableProcessor__initFields i64 -> i64
fn NextUnremoveableProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NextUnremoveableProcessor__init_1 i64 i64 -> i64
fn NextUnremoveableProcessor__init_1 (this p_updateMeasurementProcessor)
    returning i64
    let this = (jI this)
    let p_updateMeasurementProcessor = (jI p_updateMeasurementProcessor)
    local l_updateMeasurementProcessor : i64 = p_updateMeasurementProcessor
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NextUnremoveableProcessor__initFields this)
    (NextUnremoveableProcessor__uset_updateMeasurementProcessor this (deref l_updateMeasurementProcessor))
    return 0:i64
# jsig NextUnremoveableProcessor__new_1 i64 -> i64
fn NextUnremoveableProcessor__new_1 (p_updateMeasurementProcessor)
    returning i64
    let p_updateMeasurementProcessor = (jI p_updateMeasurementProcessor)
    (NextUnremoveableProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NextUnremoveableProcessor) (deref jsize_NextUnremoveableProcessor))
    (NextUnremoveableProcessor__init_1 (deref this) p_updateMeasurementProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NextUnremoveableProcessor__m_process_0 i64 -> i64
fn NextUnremoveableProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_setNextUnremoveableProcess_0 (NextUnremoveableProcessor__uget_updateMeasurementProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
# jclass BasicGenerator extends TransformInfoObjectConfigGenerator
# jfield BasicGenerator logUtil
global BasicGenerator__sinit = 0:i64
# jsig BasicGenerator__clinit -> i64
fn BasicGenerator__clinit ()
    returning i64
    if ((deref BasicGenerator__sinit) != 0:i64)
        return 0:i64
    BasicGenerator__sinit = 1:i64
    (TransformInfoObjectConfigGenerator__clinit)
    return 0:i64
# jsig BasicGenerator__initFields i64 -> i64
fn BasicGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGenerator__init_0 i64 -> i64
fn BasicGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGenerator__initFields this)
    return 0:i64
# jsig BasicGenerator__new_0 -> i64
fn BasicGenerator__new_0 ()
    returning i64
    (BasicGenerator__clinit)
    local this : i64 = (jnew (deref jcid_BasicGenerator) (deref jsize_BasicGenerator))
    (BasicGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGenerator__m_process_1__pS i64 i64 -> i64
fn BasicGenerator__m_process_1__pS (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicGenerator__uget_logUtil this) (jr_str "Processing") this (jgetf_PROCESS (BasicGenerator__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_input)


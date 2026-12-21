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
# jpackage org.allbinary.game.ag.ai
# jclass ThrustAIVisitor extends Visitor
# jfield ThrustAIVisitor logUtil TRUE
global ThrustAIVisitor__sinit = 0:i64
# jsig ThrustAIVisitor__clinit -> i64
fn ThrustAIVisitor__clinit ()
    returning i64
    if ((deref ThrustAIVisitor__sinit) != 0:i64)
        return 0:i64
    ThrustAIVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig ThrustAIVisitor__initFields i64 -> i64
fn ThrustAIVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (ThrustAIVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThrustAIVisitor__uset_TRUE this (jgetf_TRUE (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThrustAIVisitor__init_0 i64 -> i64
fn ThrustAIVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThrustAIVisitor__initFields this)
    return 0:i64
# jsig ThrustAIVisitor__new_0 -> i64
fn ThrustAIVisitor__new_0 ()
    returning i64
    (ThrustAIVisitor__clinit)
    local this : i64 = (jnew (deref jcid_ThrustAIVisitor) (deref jsize_ThrustAIVisitor))
    (ThrustAIVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThrustAIVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn ThrustAIVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    loop ()
        local l_basicAI : i64 = (deref l_anyType)
        (jm_processKeyAI_1__hU (deref l_basicAI) (Canvas__sget_UP))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ThrustAIVisitor__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_VISIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThrustAIVisitor__uget_TRUE this)


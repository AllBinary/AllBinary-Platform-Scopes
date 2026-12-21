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
# jclass LastKeyAIVisitor extends Visitor
# jfield LastKeyAIVisitor logUtil TRUE
global LastKeyAIVisitor__sinit = 0:i64
# jsig LastKeyAIVisitor__clinit -> i64
fn LastKeyAIVisitor__clinit ()
    returning i64
    if ((deref LastKeyAIVisitor__sinit) != 0:i64)
        return 0:i64
    LastKeyAIVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig LastKeyAIVisitor__initFields i64 -> i64
fn LastKeyAIVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (LastKeyAIVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LastKeyAIVisitor__uset_TRUE this (jgetf_TRUE (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LastKeyAIVisitor__init_0 i64 -> i64
fn LastKeyAIVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LastKeyAIVisitor__initFields this)
    return 0:i64
# jsig LastKeyAIVisitor__new_0 -> i64
fn LastKeyAIVisitor__new_0 ()
    returning i64
    (LastKeyAIVisitor__clinit)
    local this : i64 = (jnew (deref jcid_LastKeyAIVisitor) (deref jsize_LastKeyAIVisitor))
    (LastKeyAIVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LastKeyAIVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn LastKeyAIVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    loop ()
        local l_basicAI : i64 = (deref l_anyType)
        local l_key : i64 = (jm_getLastKey_0 (deref l_basicAI))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_key) != -1:i64)))
            (jm_processKeyAI_1__hI (deref l_basicAI) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (LastKeyAIVisitor__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_VISIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LastKeyAIVisitor__uget_TRUE this)


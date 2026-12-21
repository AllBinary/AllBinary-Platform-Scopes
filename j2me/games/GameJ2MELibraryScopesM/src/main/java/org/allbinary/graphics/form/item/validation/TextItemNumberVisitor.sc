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
# jpackage org.allbinary.graphics.form.item.validation
# jclass TextItemNumberVisitor extends Visitor
# jfield TextItemNumberVisitor logUtil
global TextItemNumberVisitor__sinit = 0:i64
# jsig TextItemNumberVisitor__clinit -> i64
fn TextItemNumberVisitor__clinit ()
    returning i64
    if ((deref TextItemNumberVisitor__sinit) != 0:i64)
        return 0:i64
    TextItemNumberVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig TextItemNumberVisitor__initFields i64 -> i64
fn TextItemNumberVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (TextItemNumberVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextItemNumberVisitor__init_0 i64 -> i64
fn TextItemNumberVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextItemNumberVisitor__initFields this)
    return 0:i64
# jsig TextItemNumberVisitor__new_0 -> i64
fn TextItemNumberVisitor__new_0 ()
    returning i64
    (TextItemNumberVisitor__clinit)
    local this : i64 = (jnew (deref jcid_TextItemNumberVisitor) (deref jsize_TextItemNumberVisitor))
    (TextItemNumberVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextItemNumberVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn TextItemNumberVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_value : i64 = (deref l_anyType)
    if (jt (jb ((jm_length_0 (deref l_value)) < 2:i64)))
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isNumber_1__hS (deref l_stringValidationUtil) (deref l_value)))
            return (jgetf_TRUE (BooleanFactory__s_getInstance_0))
        else
            loop ()
                (jm_fireError_1__hS (TextNotificationUtil__s_getInstance_0) (jr_str "Numbers Only"))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (TextItemNumberVisitor__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_VISIT (deref l_commonStrings)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jgetf_FALSE (BooleanFactory__s_getInstance_0))
    else
        return (jgetf_FALSE (BooleanFactory__s_getInstance_0))


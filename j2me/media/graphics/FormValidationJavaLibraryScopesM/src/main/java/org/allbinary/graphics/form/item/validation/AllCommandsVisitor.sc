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
# jclass AllCommandsVisitor extends Visitor
global AllCommandsVisitor__sinit = 0:i64
# jsig AllCommandsVisitor__clinit -> i64
fn AllCommandsVisitor__clinit ()
    returning i64
    if ((deref AllCommandsVisitor__sinit) != 0:i64)
        return 0:i64
    AllCommandsVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig AllCommandsVisitor__initFields i64 -> i64
fn AllCommandsVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllCommandsVisitor__init_0 i64 -> i64
fn AllCommandsVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllCommandsVisitor__initFields this)
    return 0:i64
# jsig AllCommandsVisitor__new_0 -> i64
fn AllCommandsVisitor__new_0 ()
    returning i64
    (AllCommandsVisitor__clinit)
    local this : i64 = (jnew (deref jcid_AllCommandsVisitor) (deref jsize_AllCommandsVisitor))
    (AllCommandsVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllCommandsVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn AllCommandsVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jgetf_TRUE (BooleanFactory__s_getInstance_0))


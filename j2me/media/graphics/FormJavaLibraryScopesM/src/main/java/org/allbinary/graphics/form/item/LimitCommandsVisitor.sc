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
# jpackage org.allbinary.graphics.form.item
# jclass LimitCommandsVisitor extends Visitor
# jfield LimitCommandsVisitor isNotSmallDisplay
global LimitCommandsVisitor__sinit = 0:i64
# jsig LimitCommandsVisitor__clinit -> i64
fn LimitCommandsVisitor__clinit ()
    returning i64
    if ((deref LimitCommandsVisitor__sinit) != 0:i64)
        return 0:i64
    LimitCommandsVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig LimitCommandsVisitor__initFields i64 -> i64
fn LimitCommandsVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LimitCommandsVisitor__init_0 i64 -> i64
fn LimitCommandsVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LimitCommandsVisitor__initFields this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LimitCommandsVisitor__uset_isNotSmallDisplay this (jb ((jt (jb ((jt (jm_isPortrait_0 (deref l_displayInfo))) and (jt (jb ((jm_getLastHeight_0 (deref l_displayInfo)) > (jgetf_SMALL_WIDTH (ScreenInfo__s_getInstance_0)))))))) or (jt (jb ((jt (jnot (jm_isPortrait_0 (deref l_displayInfo)))) and (jt (jb ((jm_getLastHeight_0 (deref l_displayInfo)) > (jgetf_SMALL_HEIGHT (ScreenInfo__s_getInstance_0)))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LimitCommandsVisitor__new_0 -> i64
fn LimitCommandsVisitor__new_0 ()
    returning i64
    (LimitCommandsVisitor__clinit)
    local this : i64 = (jnew (deref jcid_LimitCommandsVisitor) (deref jsize_LimitCommandsVisitor))
    (LimitCommandsVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LimitCommandsVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn LimitCommandsVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_command : i64 = (deref l_anyType)
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (LimitCommandsVisitor__uget_isNotSmallDisplay this)) or (jt (jb ((jm_getPriority_0 (deref l_command)) == 1:i64)))))) or (jt (jb ((deref l_command) == (jgetf_EXIT_COMMAND (GameCommandsFactory__s_getInstance_0)))))))) or (jt (jb ((deref l_command) == (jgetf_EXIT_WITHOUT_PROGRESS_COMMAND (GameCommandsFactory__s_getInstance_0))))))))
        return (jgetf_TRUE (deref l_booleanFactory))
    else
        return (jgetf_FALSE (deref l_booleanFactory))


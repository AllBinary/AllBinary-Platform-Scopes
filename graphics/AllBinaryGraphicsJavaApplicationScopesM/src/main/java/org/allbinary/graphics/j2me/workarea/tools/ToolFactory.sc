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
# jpackage org.allbinary.graphics.j2me.workarea.tools
# jclass ToolFactory extends Object
# jfield ToolFactory logUtil commonStrings selectedTool tool SELECTED_LABEL
global ToolFactory__sinit = 0:i64
global ToolFactory__sv_instance = 0:i64
# jsig ToolFactory__sget_instance -> i64
fn ToolFactory__sget_instance ()
    returning i64
    (ToolFactory__clinit)
    return (deref ToolFactory__sv_instance)
# jsig ToolFactory__sset_instance i64 -> i64
fn ToolFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ToolFactory__clinit)
    ToolFactory__sv_instance = v
    return v
# jsig ToolFactory__clinit -> i64
fn ToolFactory__clinit ()
    returning i64
    if ((deref ToolFactory__sinit) != 0:i64)
        return 0:i64
    ToolFactory__sinit = 1:i64
    (Object__clinit)
    ToolFactory__sv_instance = (ToolFactory__new_0)
    return 0:i64
# jsig ToolFactory__initFields i64 -> i64
fn ToolFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ToolFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolFactory__uset_selectedTool this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolFactory__uset_tool this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolFactory__uset_SELECTED_LABEL this (jr_str "Selected: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolFactory__init_0 i64 -> i64
fn ToolFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ToolFactory__initFields this)
# jsig ToolFactory__new_0 -> i64
fn ToolFactory__new_0 ()
    returning i64
    (ToolFactory__clinit)
    local this : i64 = (jnew (deref jcid_ToolFactory) (deref jsize_ToolFactory))
    (ToolFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolFactory__s_getInstance_0 -> i64
fn ToolFactory__s_getInstance_0 ()
    returning i64
    (ToolFactory__clinit)
    return (ToolFactory__sget_instance)
# jsig ToolFactory__m_setSelectedTool_1__pS i64 i64 -> i64
fn ToolFactory__m_setSelectedTool_1__pS (this p_tool)
    returning i64
    let this = (jI this)
    let p_tool = (jI p_tool)
    local l_tool : i64 = p_tool
    loop ()
        (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_concat (ToolFactory__uget_SELECTED_LABEL this) (deref l_tool)))
        if ((deref jexc) != 0:i64)
            break;
        (ToolFactory__uset_tool this (deref l_tool))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ToolFactory__uget_logUtil this) (jgetf_EXCEPTION (ToolFactory__uget_commonStrings this)) this (jr_str "setSelectionTool") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolFactory__m_getSelectedToolFactory_0 i64 -> i64
fn ToolFactory__m_getSelectedToolFactory_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_concat (jr_str "Tool In Use: ") (ToolFactory__uget_tool this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ToolFactory__uget_tool this) != 0:i64)))
        (ToolFactory__uset_selectedTool this (jm_getInstance_1__hS (GraphicItemFactory__s_getInstance_0) (ToolFactory__uget_tool this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ToolFactory__uget_logUtil this) (jr_concat (jr_str "New Tool: ") (jr_strOf (ToolFactory__uget_selectedTool this))) this (jr_str "getSelectedToolFactory"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ToolFactory__uget_selectedTool this)
    else
        return 0:i64


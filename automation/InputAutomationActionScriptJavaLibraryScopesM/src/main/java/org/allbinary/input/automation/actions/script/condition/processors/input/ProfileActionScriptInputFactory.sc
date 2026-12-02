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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass ProfileActionScriptInputFactory extends Object
global ProfileActionScriptInputFactory__sinit = 0:i64
# jsig ProfileActionScriptInputFactory__clinit -> i64
fn ProfileActionScriptInputFactory__clinit ()
    returning i64
    if ((deref ProfileActionScriptInputFactory__sinit) != 0:i64)
        return 0:i64
    ProfileActionScriptInputFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ProfileActionScriptInputFactory__initFields i64 -> i64
fn ProfileActionScriptInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProfileActionScriptInputFactory__init_0 i64 -> i64
fn ProfileActionScriptInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProfileActionScriptInputFactory__initFields this)
    return 0:i64
# jsig ProfileActionScriptInputFactory__new_0 -> i64
fn ProfileActionScriptInputFactory__new_0 ()
    returning i64
    (ProfileActionScriptInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProfileActionScriptInputFactory) (deref jsize_ProfileActionScriptInputFactory))
    (ProfileActionScriptInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProfileActionScriptInputFactory__s_getInstance_1__pO i64 -> i64
fn ProfileActionScriptInputFactory__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (ProfileActionScriptInputFactory__clinit)
    local l_node : i64 = p_node
    local l_profileActionScriptInputInterface : i64 = 0:i64
    if (jt (jb ((DomSearchHelper__s_getNodeNoThrow_2__hSU (KeyboardActionScriptInputData__sget_NAME) (jm_getChildNodes_0 (deref l_node))) != 0:i64)))
        l_profileActionScriptInputInterface = (KeyboardActionScriptInput__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((DomSearchHelper__s_getNodeNoThrow_2__hSU (MouseActionScriptInputData__sget_NAME) (jm_getChildNodes_0 (deref l_node))) != 0:i64)))
            l_profileActionScriptInputInterface = (MouseActionScriptInput__new_1 (deref l_node))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "No Such ActionScript Input")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_profileActionScriptInputInterface)


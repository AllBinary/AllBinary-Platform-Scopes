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
# jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
# jclass ProfileActionScriptOutputFactory extends Object
global ProfileActionScriptOutputFactory__sinit = 0:i64
# jsig ProfileActionScriptOutputFactory__clinit -> i64
fn ProfileActionScriptOutputFactory__clinit ()
    returning i64
    if ((deref ProfileActionScriptOutputFactory__sinit) != 0:i64)
        return 0:i64
    ProfileActionScriptOutputFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ProfileActionScriptOutputFactory__initFields i64 -> i64
fn ProfileActionScriptOutputFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProfileActionScriptOutputFactory__init_0 i64 -> i64
fn ProfileActionScriptOutputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProfileActionScriptOutputFactory__initFields this)
    return 0:i64
# jsig ProfileActionScriptOutputFactory__new_0 -> i64
fn ProfileActionScriptOutputFactory__new_0 ()
    returning i64
    (ProfileActionScriptOutputFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProfileActionScriptOutputFactory) (deref jsize_ProfileActionScriptOutputFactory))
    (ProfileActionScriptOutputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProfileActionScriptOutputFactory__s_getInstance_1__pO i64 -> i64
fn ProfileActionScriptOutputFactory__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (ProfileActionScriptOutputFactory__clinit)
    local l_node : i64 = p_node
    local l_profileActionScriptOutputInterface : i64 = 0:i64
    if (jt (jb ((DomSearchHelper__s_getNodeNoThrow_2__hSU (ImageActionScriptOutputData__sget_NAME) (jm_getChildNodes_0 (deref l_node))) != 0:i64)))
        l_profileActionScriptOutputInterface = (ImageActionScriptOutput__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "No Such ActionScript Output")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_profileActionScriptOutputInterface)


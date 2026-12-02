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
# jpackage org.allbinary.game.input
# jclass GameInputProcessorUtil extends Object
global GameInputProcessorUtil__sinit = 0:i64
# jsig GameInputProcessorUtil__clinit -> i64
fn GameInputProcessorUtil__clinit ()
    returning i64
    if ((deref GameInputProcessorUtil__sinit) != 0:i64)
        return 0:i64
    GameInputProcessorUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInputProcessorUtil__initFields i64 -> i64
fn GameInputProcessorUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputProcessorUtil__init_0 i64 -> i64
fn GameInputProcessorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInputProcessorUtil__initFields this)
# jsig GameInputProcessorUtil__new_0 -> i64
fn GameInputProcessorUtil__new_0 ()
    returning i64
    (GameInputProcessorUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameInputProcessorUtil) (deref jsize_GameInputProcessorUtil))
    (GameInputProcessorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputProcessorUtil__s_init_1__pA i64 -> i64
fn GameInputProcessorUtil__s_init_1__pA (p_inputProcessorArray)
    returning i64
    let p_inputProcessorArray = (jI p_inputProcessorArray)
    (GameInputProcessorUtil__clinit)
    local l_inputProcessorArray : i64 = p_inputProcessorArray
    local l_noInputProcessor : i64 = (GameInputProcessor__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66597 : bool = true
    loop ()
        if (not (deref jfirst_N66597))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66597 = false
        if (not (jt (jb ((deref l_index) < (deref l_total)))))
            break;
        local l_inputProcessorCanBeNull : i64 = (jr_aget (deref l_inputProcessorArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_inputProcessorCanBeNull) == 0:i64)))
            (jr_aset (deref l_inputProcessorArray) (deref l_index) (deref l_noInputProcessor))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


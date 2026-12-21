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
# jpackage org.allbinary.canvas
# jclass CustomGameMenuUtil extends Object
global CustomGameMenuUtil__sinit = 0:i64
# jsig CustomGameMenuUtil__clinit -> i64
fn CustomGameMenuUtil__clinit ()
    returning i64
    if ((deref CustomGameMenuUtil__sinit) != 0:i64)
        return 0:i64
    CustomGameMenuUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomGameMenuUtil__initFields i64 -> i64
fn CustomGameMenuUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomGameMenuUtil__init_0 i64 -> i64
fn CustomGameMenuUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomGameMenuUtil__initFields this)
# jsig CustomGameMenuUtil__new_0 -> i64
fn CustomGameMenuUtil__new_0 ()
    returning i64
    (CustomGameMenuUtil__clinit)
    local this : i64 = (jnew (deref jcid_CustomGameMenuUtil) (deref jsize_CustomGameMenuUtil))
    (CustomGameMenuUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomGameMenuUtil__s_add_1__pO i64 -> i64
fn CustomGameMenuUtil__s_add_1__pO (p_canvas)
    returning i64
    let p_canvas = (jI p_canvas)
    (CustomGameMenuUtil__clinit)
    local l_canvas : i64 = p_canvas
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AppletUtil__s_isAppletLoader_1__hO__xMyCanvas (deref l_canvas)))
        _;
    else
        if (jt (J2MEUtil__s_isHTML_0))
            _;
        else
            (jm_addCommand_1__hU (deref l_canvas) (jgetf_EXIT_COMMAND (deref l_gameCommandsFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64


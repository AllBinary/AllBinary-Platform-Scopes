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
# jpackage org.allbinary.input
# jclass KeyUtil extends Object
global KeyUtil__sinit = 0:i64
# jsig KeyUtil__clinit -> i64
fn KeyUtil__clinit ()
    returning i64
    if ((deref KeyUtil__sinit) != 0:i64)
        return 0:i64
    KeyUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyUtil__initFields i64 -> i64
fn KeyUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyUtil__init_0 i64 -> i64
fn KeyUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyUtil__initFields this)
    return 0:i64
# jsig KeyUtil__new_0 -> i64
fn KeyUtil__new_0 ()
    returning i64
    (KeyUtil__clinit)
    local this : i64 = (jnew (deref jcid_KeyUtil) (deref jsize_KeyUtil))
    (KeyUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyUtil__s_isNormallyDisplayed_1__pI i64 -> i64
fn KeyUtil__s_isNormallyDisplayed_1__pI (p_keyCode)
    returning i64
    let p_keyCode = (jI p_keyCode)
    (KeyUtil__clinit)
    local l_keyCode : i64 = p_keyCode
    local jcont_N65655 : bool = false
    loop ()
        local jswitch_N65655 : i64 = (deref l_keyCode)
        if (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_SPACE)) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_COMMA))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_MINUS))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_PERIOD))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_SLASH))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_0))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_1))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_2))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_3))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_4))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_5))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_6))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_7))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_8))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_9))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_SEMICOLON))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_EQUALS))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_A))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_B))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_C))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_D))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_E))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_F))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_G))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_H))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_I))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_J))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_K))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_L))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_M))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_N))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_O))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_P))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_Q))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_R))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_S))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_T))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_U))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_V))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_W))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_X))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_Y))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_Z))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_OPEN_BRACKET))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_BACK_SLASH))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_CLOSE_BRACKET))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD0))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD1))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD2))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD3))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD4))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD5))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD6))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD7))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD8))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_NUMPAD9))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_MULTIPLY))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_ADD))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_SEPARATER))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_SUBTRACT))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_DECIMAL))) or ((deref jswitch_N65655) == (AwtKeyEvent__sget_VK_DIVIDE)))
            return 1:i64
        else
            return 0:i64


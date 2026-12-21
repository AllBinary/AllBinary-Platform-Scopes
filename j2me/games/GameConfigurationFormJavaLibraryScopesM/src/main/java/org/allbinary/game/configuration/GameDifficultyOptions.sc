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
# jpackage org.allbinary.game.configuration
# jclass GameDifficultyOptions extends CommandForm
# jfield GameDifficultyOptions meUtil list
global GameDifficultyOptions__sinit = 0:i64
# jsig GameDifficultyOptions__clinit -> i64
fn GameDifficultyOptions__clinit ()
    returning i64
    if ((deref GameDifficultyOptions__sinit) != 0:i64)
        return 0:i64
    GameDifficultyOptions__sinit = 1:i64
    (CommandForm__clinit)
    return 0:i64
# jsig GameDifficultyOptions__initFields i64 -> i64
fn GameDifficultyOptions__initFields (this)
    returning i64
    let this = (jI this)
    (GameDifficultyOptions__uset_meUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn GameDifficultyOptions__init_5 (this p_commandListener p_title p_list p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_list = (jI p_list)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_list : i64 = p_list
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CommandForm__init_4 this (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameDifficultyOptions__initFields this)
    (jm_putF_3__hSOS (GameDifficultyOptions__uget_logUtil this) (jgetf_START (GameDifficultyOptions__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GameDifficultyOptions__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameDifficultyOptions__uset_list this (deref l_list))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameDifficultyFactory : i64 = (GameDifficultyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedId_1__hI this (jm_getLevel_0 (deref l_gameDifficultyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__new_5 i64 i64 i64 i64 i64 -> i64
fn GameDifficultyOptions__new_5 (p_commandListener p_title p_list p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_list = (jI p_list)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (GameDifficultyOptions__clinit)
    local this : i64 = (jnew (deref jcid_GameDifficultyOptions) (deref jsize_GameDifficultyOptions))
    (GameDifficultyOptions__init_5 (deref this) p_commandListener p_title p_list p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameDifficultyOptions__m_open_0 i64 -> i64
fn GameDifficultyOptions__m_open_0 (this)
    returning i64
    let this = (jI this)
    (CommandForm__m_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_close_0 i64 -> i64
fn GameDifficultyOptions__m_close_0 (this)
    returning i64
    let this = (jI this)
    (CommandForm__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_save_0 i64 -> i64
fn GameDifficultyOptions__m_save_0 (this)
    returning i64
    let this = (jI this)
    local l_gameDifficultyFactory : i64 = (GameDifficultyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLevel_1__hI (deref l_gameDifficultyFactory) (jm_getSelectedId_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn GameDifficultyOptions__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_update_0 i64 -> i64
fn GameDifficultyOptions__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_deleteAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_3__hOSI this (GameDifficultyOptions__uget_list this) (jr_str "Difficulty") (Choice__sget_EXCLUSIVE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandForm__m_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_add_3__pOSI__xBasicArrayList_String_int i64 i64 i64 i64 -> i64
fn GameDifficultyOptions__m_add_3__pOSI__xBasicArrayList_String_int (this p_list p_name p_option)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_name = (jI p_name)
    let p_option = (jI p_option)
    local l_list : i64 = p_list
    local l_name : i64 = p_name
    local l_option : i64 = p_option
    local l_choiceGroup : i64 = (jm_getChoiceGroup_3__hOSI__xBasicArrayList_String_int this (deref l_list) (deref l_name) (deref l_option))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        (jm_setSelectedIndex_2__hIZ (deref l_choiceGroup) 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_appendItem_2__hOO (GameDifficultyOptions__uget_meUtil this) this (deref l_choiceGroup))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_getChoiceGroup_3__pOSI__xBasicArrayList_String_int i64 i64 i64 i64 -> i64
fn GameDifficultyOptions__m_getChoiceGroup_3__pOSI__xBasicArrayList_String_int (this p_list p_name p_option)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_name = (jI p_name)
    let p_option = (jI p_option)
    local l_list : i64 = p_list
    local l_name : i64 = p_name
    local l_option : i64 = p_option
    local l_METHOD_NAME : i64 = (jr_str "addChoiceGroup")
    local l_NAME : i64 = (jr_str "Adding Choice: ")
    local l_choiceGroup : i64 = (ChoiceGroup__new_4 (deref l_name) (deref l_option) (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_anyType : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N80178 : bool = true
    loop ()
        if (not (deref jfirst_N80178))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N80178 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_anyType = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameDifficultyOptions__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_NAME)) (jm_toString_0 (deref l_anyType)))) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_2__hSU (deref l_choiceGroup) (jm_toString_0 (deref l_anyType)) (NullImage__sget_NULL_IMAGE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_choiceGroup)
# jsig GameDifficultyOptions__m_setSelectedId_1__pI i64 i64 -> i64
fn GameDifficultyOptions__m_setSelectedId_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_choiceGroup : i64 = (jm_get_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedIndex_2__hIZ (deref l_choiceGroup) (deref l_id) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyOptions__m_getSelectedId_0 i64 -> i64
fn GameDifficultyOptions__m_getSelectedId_0 (this)
    returning i64
    let this = (jI this)
    local l_choiceGroup : i64 = (jm_get_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getSelectedIndex_0 (deref l_choiceGroup))
# jsig GameDifficultyOptions__m_getSelectedText_0 i64 -> i64
fn GameDifficultyOptions__m_getSelectedText_0 (this)
    returning i64
    let this = (jI this)
    local l_choiceGroup : i64 = (jm_get_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = (jm_intValue_0 (Integer__s_valueOfString_1 (jm_getString_1__hI (deref l_choiceGroup) (jm_getSelectedIndex_0 (deref l_choiceGroup)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_value)


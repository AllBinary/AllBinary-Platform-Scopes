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
# jclass LoadGameForm extends CommandForm
# jfield LoadGameForm meUtil areChoices
global LoadGameForm__sinit = 0:i64
# jsig LoadGameForm__clinit -> i64
fn LoadGameForm__clinit ()
    returning i64
    if ((deref LoadGameForm__sinit) != 0:i64)
        return 0:i64
    LoadGameForm__sinit = 1:i64
    (CommandForm__clinit)
    return 0:i64
# jsig LoadGameForm__initFields i64 -> i64
fn LoadGameForm__initFields (this)
    returning i64
    let this = (jI this)
    (LoadGameForm__uset_meUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoadGameForm__init_4 i64 i64 i64 i64 i64 -> i64
fn LoadGameForm__init_4 (this p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CommandForm__init_4 this (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LoadGameForm__initFields this)
    (jm_putF_3__hSOS (LoadGameForm__uget_logUtil this) (jgetf_START (LoadGameForm__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (LoadGameForm__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoadGameForm__new_4 i64 i64 i64 i64 -> i64
fn LoadGameForm__new_4 (p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (LoadGameForm__clinit)
    local this : i64 = (jnew (deref jcid_LoadGameForm) (deref jsize_LoadGameForm))
    (LoadGameForm__init_4 (deref this) p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LoadGameForm__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn LoadGameForm__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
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
    (jm_addCommand_1__hU this (jgetf_LOAD_FILE (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_DELETE_FILE (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoadGameForm__m_update_0 i64 -> i64
fn LoadGameForm__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (jm_getIds_0 (GamePersistanceSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_deleteAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        (jm_add_3__hOSI__xBasicArrayList_String_int this (deref l_list) (jr_str "Select A Saved Game") (Choice__sget_EXCLUSIVE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (LoadGameForm__uset_areChoices this 1:i64)
        _;
    else
        (jm_appendItem_2__hOO (LoadGameForm__uget_meUtil this) this (StringItem__new_3 (jr_str "No Saved Games") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (LcduiItem__sget_PLAIN)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (LoadGameForm__uset_areChoices this 0:i64)
        _;
    (CommandForm__m_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoadGameForm__m_add_3__pOSI__xBasicArrayList_String_int i64 i64 i64 i64 -> i64
fn LoadGameForm__m_add_3__pOSI__xBasicArrayList_String_int (this p_list p_name p_option)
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
    (jm_appendItem_2__hOO (LoadGameForm__uget_meUtil this) this (deref l_choiceGroup))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoadGameForm__m_getChoiceGroup_3__pOSI__xBasicArrayList_String_int i64 i64 i64 i64 -> i64
fn LoadGameForm__m_getChoiceGroup_3__pOSI__xBasicArrayList_String_int (this p_list p_name p_option)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_name = (jI p_name)
    let p_option = (jI p_option)
    local l_list : i64 = p_list
    local l_name : i64 = p_name
    local l_option : i64 = p_option
    local l_METHOD_NAME : i64 = (jr_str "getChoiceGroup")
    local l_ADDING_CHOICE : i64 = (jr_str "Adding Choice: ")
    local l_choiceGroup : i64 = (ChoiceGroup__new_4 (deref l_name) (deref l_option) (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N81226 : bool = true
    loop ()
        if (not (deref jfirst_N81226))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81226 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (LoadGameForm__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_ADDING_CHOICE)) (jm_toString_0 (deref l_anyType)))) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_2__hSU (deref l_choiceGroup) (jm_toString_0 (deref l_anyType)) (NullImage__sget_NULL_IMAGE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_choiceGroup)
# jsig LoadGameForm__m_getSelectedId_0 i64 -> i64
fn LoadGameForm__m_getSelectedId_0 (this)
    returning i64
    let this = (jI this)
    if (jt (LoadGameForm__uget_areChoices this))
        local l_choiceGroup : i64 = (jm_get_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getSelectedIndex_0 (deref l_choiceGroup))
    else
        return -1:i64
# jsig LoadGameForm__m_getSelectedText_0 i64 -> i64
fn LoadGameForm__m_getSelectedText_0 (this)
    returning i64
    let this = (jI this)
    if (jt (LoadGameForm__uget_areChoices this))
        local l_choiceGroup : i64 = (jm_get_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_value : i64 = (jm_intValue_0 (Integer__s_valueOfString_1 (jm_getString_1__hI (deref l_choiceGroup) (jm_getSelectedIndex_0 (deref l_choiceGroup)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_value)
    else
        return -1:i64


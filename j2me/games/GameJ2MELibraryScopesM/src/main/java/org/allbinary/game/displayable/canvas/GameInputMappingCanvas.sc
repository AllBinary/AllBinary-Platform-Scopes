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
# jpackage org.allbinary.game.displayable.canvas
# jclass GameInputMappingCanvas extends GameCommandCanvas implements InputMappingInterface
# jfield GameInputMappingCanvas paintable helpPaintable colorFillPaintable inputMapping NONE abeClientInformation selectedGameKey selectedInput inputFactory
global GameInputMappingCanvas__sinit = 0:i64
global GameInputMappingCanvas__sv_NAME = 0:i64
# jsig GameInputMappingCanvas__sget_NAME -> i64
fn GameInputMappingCanvas__sget_NAME ()
    returning i64
    (GameInputMappingCanvas__clinit)
    return (deref GameInputMappingCanvas__sv_NAME)
# jsig GameInputMappingCanvas__sset_NAME i64 -> i64
fn GameInputMappingCanvas__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GameInputMappingCanvas__clinit)
    GameInputMappingCanvas__sv_NAME = v
    return v
global GameInputMappingCanvas__sv_DISPLAY = 0:i64
# jsig GameInputMappingCanvas__sget_DISPLAY -> i64
fn GameInputMappingCanvas__sget_DISPLAY ()
    returning i64
    (GameInputMappingCanvas__clinit)
    return (deref GameInputMappingCanvas__sv_DISPLAY)
# jsig GameInputMappingCanvas__sset_DISPLAY i64 -> i64
fn GameInputMappingCanvas__sset_DISPLAY (v)
    returning i64
    let v = (jI v)
    (GameInputMappingCanvas__clinit)
    GameInputMappingCanvas__sv_DISPLAY = v
    return v
global GameInputMappingCanvas__sv_DEFAULT = 0:i64
# jsig GameInputMappingCanvas__sget_DEFAULT -> i64
fn GameInputMappingCanvas__sget_DEFAULT ()
    returning i64
    (GameInputMappingCanvas__clinit)
    return (deref GameInputMappingCanvas__sv_DEFAULT)
# jsig GameInputMappingCanvas__sset_DEFAULT i64 -> i64
fn GameInputMappingCanvas__sset_DEFAULT (v)
    returning i64
    let v = (jI v)
    (GameInputMappingCanvas__clinit)
    GameInputMappingCanvas__sv_DEFAULT = v
    return v
# jsig GameInputMappingCanvas__clinit -> i64
fn GameInputMappingCanvas__clinit ()
    returning i64
    if ((deref GameInputMappingCanvas__sinit) != 0:i64)
        return 0:i64
    GameInputMappingCanvas__sinit = 1:i64
    (GameCommandCanvas__clinit)
    GameInputMappingCanvas__sv_NAME = (jr_str "GameInputMappingCanvas")
    GameInputMappingCanvas__sv_DISPLAY = (Command__new_4 (jr_str "Controls") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 2:i64)
    GameInputMappingCanvas__sv_DEFAULT = (Command__new_4 (jr_str "Default") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 2:i64)
    return 0:i64
# jsig GameInputMappingCanvas__initFields i64 -> i64
fn GameInputMappingCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputMappingCanvas__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_selectedGameKey this (GameInputMappingCanvas__uget_NONE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_selectedInput this (GameInputMappingCanvas__uget_NONE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_inputFactory this (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__init_4 i64 i64 i64 i64 i64 -> i64
fn GameInputMappingCanvas__init_4 (this p_abeClientInformation p_commandListener p_allBinaryGameLayerManager p_helpPaintable)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_helpPaintable = (jI p_helpPaintable)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_commandListener : i64 = p_commandListener
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_helpPaintable : i64 = p_helpPaintable
    (GameCommandCanvas__init_4 this (deref l_commandListener) (GameInputMappingCanvas__sget_NAME) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__initFields this)
    (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jgetf_START (GameInputMappingCanvas__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GameInputMappingCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_helpPaintable) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Help Paintable Exception")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (GameInputMappingCanvas__uset_abeClientInformation this (deref l_abeClientInformation))
    (GameInputMappingCanvas__uset_helpPaintable this (deref l_helpPaintable))
    (GameInputMappingCanvas__uset_inputMapping this (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_paintable this (ProcessPaintable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_colorFillPaintable this (jm_getInstance_2__hUZ (ColorFillPaintableFactory__s_getInstance_0) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__new_4 i64 i64 i64 i64 -> i64
fn GameInputMappingCanvas__new_4 (p_abeClientInformation p_commandListener p_allBinaryGameLayerManager p_helpPaintable)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_helpPaintable = (jI p_helpPaintable)
    (GameInputMappingCanvas__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMappingCanvas) (deref jsize_GameInputMappingCanvas))
    (GameInputMappingCanvas__init_4 (deref this) p_abeClientInformation p_commandListener p_allBinaryGameLayerManager p_helpPaintable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMappingCanvas__m_close_0 i64 -> i64
fn GameInputMappingCanvas__m_close_0 (this)
    returning i64
    let this = (jI this)
    (GameCommandCanvas__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (GameInputMappingCanvas__uget_paintable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_selectedGameKey this (GameInputMappingCanvas__uget_NONE this))
    (GameInputMappingCanvas__uset_selectedInput this (GameInputMappingCanvas__uget_NONE this))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn GameInputMappingCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (GameCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hO this (GameInputMappingCanvas__sget_DEFAULT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (GameInputMappingInstructionsCanvas__sget_DISPLAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_keyPressed_1__pI i64 i64 -> i64
fn GameInputMappingCanvas__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_keyReleased_1__pI i64 i64 -> i64
fn GameInputMappingCanvas__m_keyReleased_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyReleasedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_keyRepeated_1__pI i64 i64 -> i64
fn GameInputMappingCanvas__m_keyRepeated_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyRepeatedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn GameInputMappingCanvas__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_addGameKey_2__hIZ this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_addGameKey_2__pIZ i64 i64 i64 -> i64
fn GameInputMappingCanvas__m_addGameKey_2__pIZ (this p_keyCode p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_repeated : i64 = p_repeated
    loop ()
        (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Raw Device Key Code: ")) (Integer__s_toHexString_1__hI (deref l_keyCode)))) this (jgetf_ADD_KEY_EVENT (GameInputMappingCanvas__uget_gameInputStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (GameInputMappingCanvas__uget_inputToGameKeyMapping this) this (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        local l_input : i64 = (jm_getInstanceById_1__hI (GameInputMappingCanvas__uget_inputFactory this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_processInputMapping_2__hOO__xGameKey_Input this (deref l_gameKey) (deref l_input))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameInputMappingCanvas__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_ADD_KEY_EVENT (GameInputMappingCanvas__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_processInputMapping_2__pOO__xGameKey_Input i64 i64 i64 -> i64
fn GameInputMappingCanvas__m_processInputMapping_2__pOO__xGameKey_Input (this p_gameKey p_input)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    let p_input = (jI p_input)
    local l_gameKey : i64 = p_gameKey
    local l_input : i64 = p_input
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Start Passed GameKey: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xGameKey (GameInputMappingCanvas__uget_stringUtil this) (deref l_gameKey)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Input: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (GameInputMappingCanvas__uget_stringUtil this) (deref l_input)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_PROCESS (GameInputMappingCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((GameInputMappingCanvas__uget_selectedGameKey this) != (GameInputMappingCanvas__uget_NONE this))))
        (jm_gameActionCrud_2__hOO__xGameKey_Input this (deref l_gameKey) (deref l_input))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setSelectedAction_1__hO__xGameKey this (deref l_gameKey))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInputMappingCanvas__m_setSelectedAction_1__pO__xGameKey i64 i64 -> i64
fn GameInputMappingCanvas__m_setSelectedAction_1__pO__xGameKey (this p_gameKey)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    local l_gameKey : i64 = p_gameKey
    (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Selected GameKey: ")) (jm_toString_1__hO__xGameKey (GameInputMappingCanvas__uget_stringUtil this) (deref l_gameKey)))) this (jr_str "setSelectedAction"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingCanvas__uset_selectedGameKey this (deref l_gameKey))
    (GameInputMappingCanvas__uset_selectedInput this (GameInputMappingCanvas__uget_NONE this))
    (jm_update_2__hOO (GameInputMappingCanvas__uget_helpPaintable this) (GameInputMappingCanvas__uget_selectedGameKey this) (GameInputMappingCanvas__uget_selectedInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onChangeRepaint_1__hO (GameInputMappingCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_gameActionCrud_2__pOO__xGameKey_Input i64 i64 i64 -> i64
fn GameInputMappingCanvas__m_gameActionCrud_2__pOO__xGameKey_Input (this p_gameKey p_input)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    let p_input = (jI p_input)
    local l_gameKey : i64 = p_gameKey
    local l_input : i64 = p_input
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Start GameKey: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedGameKey this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Input: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedInput this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "gameActionCrud"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((GameInputMappingCanvas__uget_selectedInput this) == (GameInputMappingCanvas__uget_NONE this))))
        local l_list : i64 = (jm_getMappedInput_1__hO (jm_getInputMapping_0 (GameInputMappingCanvas__uget_inputMapping this)) (GameInputMappingCanvas__uget_selectedGameKey this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_isInputAlreadyMappedToSelectedAction : i64 = (jm_contains_1__hO__xInput (deref l_list) (deref l_input))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (deref l_isInputAlreadyMappedToSelectedAction))
            (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Already Mapped Input: ")) (jm_toString_1__hO__xInput (GameInputMappingCanvas__uget_stringUtil this) (deref l_input)))) this (jr_str "gameActionCrud"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (GameInputMappingCanvas__uset_selectedInput this (deref l_input))
            (jm_update_2__hOO (GameInputMappingCanvas__uget_helpPaintable this) (GameInputMappingCanvas__uget_selectedGameKey this) (GameInputMappingCanvas__uget_selectedInput this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_onChangeRepaint_1__hO (GameInputMappingCanvas__uget_repaintBehavior this) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_addNewMapping_2__hOO__xGameKey_Input this (deref l_gameKey) (deref l_input))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jm_isDelete_1__hO__xInput (GameInputMappingCanvas__uget_inputMapping this) (deref l_input)))
            (jm_deleteCurrentMapping_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_setSelectedAction_1__hO__xGameKey this (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig GameInputMappingCanvas__m_addNewMapping_2__pOO__xGameKey_Input i64 i64 i64 -> i64
fn GameInputMappingCanvas__m_addNewMapping_2__pOO__xGameKey_Input (this p_gameKey p_input)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    let p_input = (jI p_input)
    local l_gameKey : i64 = p_gameKey
    local l_input : i64 = p_input
    local l_METHOD_NAME : i64 = (jr_str "addNewMapping")
    (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jgetf_START (GameInputMappingCanvas__uget_commonStrings this)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isInputAlreadyMapped : i64 = (jm_isMapped_1__hO__xInput (jm_getInputMapping_0 (GameInputMappingCanvas__uget_inputMapping this)) (deref l_input))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (deref l_isInputAlreadyMapped))) and (jt (jnot (jm_isSystemInput_1__hO__xInput (GameInputMappingCanvas__uget_inputMapping this) (deref l_input)))))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Add Key Mapping : GameKey: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedGameKey this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Input: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedInput this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hOO (jm_getInputMapping_0 (GameInputMappingCanvas__uget_inputMapping this)) (GameInputMappingCanvas__uget_selectedGameKey this) (deref l_input))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (GameInputMappingCanvas__uset_selectedInput this (deref l_input))
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jr_str "Unable to add Mapping since one already exists or is MENU, HOME, or BACK key and setting selected action to what it is already mapped to") this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedAction_1__hO__xGameKey this (deref l_gameKey))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInputMappingCanvas__m_deleteCurrentMapping_0 i64 -> i64
fn GameInputMappingCanvas__m_deleteCurrentMapping_0 (this)
    returning i64
    let this = (jI this)
    local l_METHOD_NAME : i64 = (jr_str "deleteCurrentMapping")
    local l_list : i64 = (jm_getMappedInput_1__hO (jm_getInputMapping_0 (GameInputMappingCanvas__uget_inputMapping this)) (GameInputMappingCanvas__uget_selectedGameKey this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 1:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Start GameKey: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Remove Key Mapping: GameKey: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedGameKey this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Input: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (GameInputMappingCanvas__uget_stringUtil this) (GameInputMappingCanvas__uget_selectedInput this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_2__hOO (jm_getInputMapping_0 (GameInputMappingCanvas__uget_inputMapping this)) (GameInputMappingCanvas__uget_selectedGameKey this) (GameInputMappingCanvas__uget_selectedInput this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (GameInputMappingCanvas__uset_selectedInput this (GameInputMappingCanvas__uget_NONE this))
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameInputMappingCanvas__uget_logUtil this) (jr_str "Can't Remove Last Key Mapping") this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInputMappingCanvas__m_setDefault_0 i64 -> i64
fn GameInputMappingCanvas__m_setDefault_0 (this)
    returning i64
    let this = (jI this)
    (jm_setDefault_1__hO (GameInputMappingCanvas__uget_inputMapping this) (GameInputMappingCanvas__uget_abeClientInformation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hOO (GameInputMappingCanvas__uget_helpPaintable this) (GameInputMappingCanvas__uget_NONE this) (GameInputMappingCanvas__uget_NONE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onChangeRepaint_1__hO (GameInputMappingCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_update_0 i64 -> i64
fn GameInputMappingCanvas__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_1__hO (GameInputMappingCanvas__uget_inputMapping this) (GameInputMappingCanvas__uget_abeClientInformation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hOO (GameInputMappingCanvas__uget_helpPaintable this) (GameInputMappingCanvas__uget_selectedGameKey this) (GameInputMappingCanvas__uget_selectedInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onChangeRepaint_1__hO (GameInputMappingCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameInputMappingCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (GameInputMappingCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (GameInputMappingCanvas__uget_helpPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (GameInputMappingCanvas__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


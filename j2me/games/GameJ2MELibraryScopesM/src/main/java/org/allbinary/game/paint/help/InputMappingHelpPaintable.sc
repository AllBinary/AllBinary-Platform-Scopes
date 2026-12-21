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
# jpackage org.allbinary.game.paint.help
# jclass InputMappingHelpPaintable extends HelpPaintable
# jfield InputMappingHelpPaintable logUtil commonStrings commonSeps stringUtil basicColorFactory NONE EMPTY_STRING gameInputMappingArray keyMappingArray actionBasicColor inputBasicColorArray selectedBasicColor updateMyFontProperties
global InputMappingHelpPaintable__sinit = 0:i64
global InputMappingHelpPaintable__sv_AND = 0:i64
# jsig InputMappingHelpPaintable__sget_AND -> i64
fn InputMappingHelpPaintable__sget_AND ()
    returning i64
    (InputMappingHelpPaintable__clinit)
    return (deref InputMappingHelpPaintable__sv_AND)
# jsig InputMappingHelpPaintable__sset_AND i64 -> i64
fn InputMappingHelpPaintable__sset_AND (v)
    returning i64
    let v = (jI v)
    (InputMappingHelpPaintable__clinit)
    InputMappingHelpPaintable__sv_AND = v
    return v
global InputMappingHelpPaintable__sv_SEP = 0:i64
# jsig InputMappingHelpPaintable__sget_SEP -> i64
fn InputMappingHelpPaintable__sget_SEP ()
    returning i64
    (InputMappingHelpPaintable__clinit)
    return (deref InputMappingHelpPaintable__sv_SEP)
# jsig InputMappingHelpPaintable__sset_SEP i64 -> i64
fn InputMappingHelpPaintable__sset_SEP (v)
    returning i64
    let v = (jI v)
    (InputMappingHelpPaintable__clinit)
    InputMappingHelpPaintable__sv_SEP = v
    return v
global InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND = 0:i64
# jsig InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND -> i64
fn InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND ()
    returning i64
    (InputMappingHelpPaintable__clinit)
    return (deref InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND)
# jsig InputMappingHelpPaintable__sset_MORE_THAN_TWO_IN_LIST_AND i64 -> i64
fn InputMappingHelpPaintable__sset_MORE_THAN_TWO_IN_LIST_AND (v)
    returning i64
    let v = (jI v)
    (InputMappingHelpPaintable__clinit)
    InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND = v
    return v
# jsig InputMappingHelpPaintable__clinit -> i64
fn InputMappingHelpPaintable__clinit ()
    returning i64
    if ((deref InputMappingHelpPaintable__sinit) != 0:i64)
        return 0:i64
    InputMappingHelpPaintable__sinit = 1:i64
    (HelpPaintable__clinit)
    InputMappingHelpPaintable__sv_AND = (jr_str " and ")
    InputMappingHelpPaintable__sv_SEP = (jr_str ", ")
    InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND = (jr_str ", and ")
    return 0:i64
# jsig InputMappingHelpPaintable__initFields i64 -> i64
fn InputMappingHelpPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (InputMappingHelpPaintable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_keyMappingArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_actionBasicColor this (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_inputBasicColorArray this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_updateMyFontProperties this (UpdateMyFontProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMappingHelpPaintable__init_3 i64 i64 i64 i64 -> i64
fn InputMappingHelpPaintable__init_3 (this p_gameInputMappingArray p_backgroundBasicColor p_basicColor)
    returning i64
    let this = (jI this)
    let p_gameInputMappingArray = (jI p_gameInputMappingArray)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_basicColor = (jI p_basicColor)
    local l_gameInputMappingArray : i64 = p_gameInputMappingArray
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_basicColor : i64 = p_basicColor
    (HelpPaintable__init_3 this (jr_str "Input Mapping") (deref l_backgroundBasicColor) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__initFields this)
    (InputMappingHelpPaintable__uset_gameInputMappingArray this (deref l_gameInputMappingArray))
    (jm_update_2__hOO this (InputMappingHelpPaintable__uget_NONE this) (InputMappingHelpPaintable__uget_NONE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_backgroundBasicColor) == (jgetf_WHITE (InputMappingHelpPaintable__uget_basicColorFactory this))))) or (jt (jb ((deref l_basicColor) == (jgetf_WHITE (InputMappingHelpPaintable__uget_basicColorFactory this))))))))
        (InputMappingHelpPaintable__uset_selectedBasicColor this (jgetf_RED (InputMappingHelpPaintable__uget_basicColorFactory this)))
        _;
    else
        (InputMappingHelpPaintable__uset_selectedBasicColor this (jgetf_WHITE (InputMappingHelpPaintable__uget_basicColorFactory this)))
        _;
    return 0:i64
# jsig InputMappingHelpPaintable__new_3 i64 i64 i64 -> i64
fn InputMappingHelpPaintable__new_3 (p_gameInputMappingArray p_backgroundBasicColor p_basicColor)
    returning i64
    let p_gameInputMappingArray = (jI p_gameInputMappingArray)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_basicColor = (jI p_basicColor)
    (InputMappingHelpPaintable__clinit)
    local this : i64 = (jnew (deref jcid_InputMappingHelpPaintable) (deref jsize_InputMappingHelpPaintable))
    (InputMappingHelpPaintable__init_3 (deref this) p_gameInputMappingArray p_backgroundBasicColor p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputMappingHelpPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn InputMappingHelpPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_updateMyFontProperties : i64 = (UpdateMyFontProperties__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_charHeight (deref l_updateMyFontProperties) (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputInfo : i64 = (InputMappingHelpPaintable__uget_inputInfo this)
    local l_size : i64 = (jr_alen (deref l_inputInfo))
    (jsetf_actionStringArray (deref l_updateMyFontProperties) (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_keymappingBeginWidthArray (deref l_updateMyFontProperties) (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_actionStringDeltaXArray (deref l_updateMyFontProperties) (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_inputDeltaXArray (deref l_updateMyFontProperties) (jr_newArray2 (deref l_size) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_sepArray (deref l_updateMyFontProperties) (jr_newArray2 (deref l_size) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_sepWidthArray (deref l_updateMyFontProperties) (jr_newArray2 (deref l_size) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = 0:i64
    local l_keyMappings : i64 = 0:i64
    local l_actionString : i64 = 0:i64
    local l_input : i64 = 0:i64
    local l_size2 : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73813 : bool = true
    loop ()
        if (not (deref jfirst_N73813))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73813 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_list = (jr_aget (InputMappingHelpPaintable__uget_keyMappingArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_keyMappings = (jm_get_1__hO__xBasicArrayList this (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        l_actionString = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jr_aget (deref l_inputInfo) (deref l_index))) (jgetf_COLON (InputMappingHelpPaintable__uget_commonSeps this))) (jgetf_SPACE (InputMappingHelpPaintable__uget_commonSeps this))) (jgetf_SPACE (InputMappingHelpPaintable__uget_commonSeps this))))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_actionStringArray (deref l_updateMyFontProperties)) (deref l_index) (deref l_actionString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_keymappingBeginWidthArray (deref l_updateMyFontProperties)) (deref l_index) (jishr (jm_stringWidth_1__hS (deref l_font) (jm_toString_0 (jm_append_1__hS (jm_append_1__hU (deref l_stringMaker) (jr_aget (jgetf_actionStringArray (deref l_updateMyFontProperties)) (deref l_index))) (deref l_keyMappings)))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_actionStringDeltaXArray (deref l_updateMyFontProperties)) (deref l_index) (jm_stringWidth_1__hS (deref l_font) (deref l_actionString)))
        if ((deref jexc) != 0:i64)
            break;
        l_size2 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_inputDeltaXArray (deref l_updateMyFontProperties)) (deref l_index) (jr_newArray (deref l_size2)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index) (jr_newArray (deref l_size2)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jgetf_sepWidthArray (deref l_updateMyFontProperties)) (deref l_index) (jr_newArray (deref l_size2)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N74608 : bool = true
        loop ()
            if (not (deref jfirst_N74608))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N74608 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            l_input = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index2))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (jgetf_inputDeltaXArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (jm_stringWidth_1__hS (deref l_font) (jm_getName_0 (deref l_input))))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (InputMappingHelpPaintable__uget_EMPTY_STRING this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((ji ((deref l_index2) + 1:i64)) < (jm_size_0 (deref l_list)))))
                if (jt (jb ((jm_size_0 (deref l_list)) == 2:i64)))
                    (jr_aset (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (InputMappingHelpPaintable__sget_AND))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((ji ((deref l_index2) + 2:i64)) == (jm_size_0 (deref l_list)))))
                        (jr_aset (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jr_aset (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (InputMappingHelpPaintable__sget_SEP))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            if (jt (jb ((jr_aget (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2)) != (InputMappingHelpPaintable__uget_EMPTY_STRING this))))
                (jr_aset (jr_aget (jgetf_sepWidthArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2) (jm_stringWidth_1__hU (deref l_font) (jr_aget (jr_aget (jgetf_sepArray (deref l_updateMyFontProperties)) (deref l_index)) (deref l_index2))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_updateMyFontProperties this (deref l_updateMyFontProperties))
    (HelpPaintable__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMappingHelpPaintable__m_update_2__pOO__xGameKey_Input i64 i64 i64 -> i64
fn InputMappingHelpPaintable__m_update_2__pOO__xGameKey_Input (this p_selectedGameKey p_selectedInput)
    returning i64
    let this = (jI this)
    let p_selectedGameKey = (jI p_selectedGameKey)
    let p_selectedInput = (jI p_selectedInput)
    local l_selectedGameKey : i64 = p_selectedGameKey
    local l_selectedInput : i64 = p_selectedInput
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputMappingHelpPaintable__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jr_str "selected GameKey: ")) (jm_toString_1__hO__xGameKey (InputMappingHelpPaintable__uget_stringUtil this) (deref l_selectedGameKey))) (jr_str " Input: ")) (jm_toString_1__hO__xInput (InputMappingHelpPaintable__uget_stringUtil this) (deref l_selectedInput)))) this (jgetf_UPDATE (InputMappingHelpPaintable__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyMapping : i64 = (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (InputMappingHelpPaintable__uget_gameInputMappingArray this))
    local l_keyInfo : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyMappingArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionBasicColor : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputBasicColorArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameInputMapping : i64 = 0:i64
    local l_gameKey : i64 = 0:i64
    local l_list : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76295 : bool = true
    loop ()
        if (not (deref jfirst_N76295))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76295 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameInputMapping = (jr_aget (InputMappingHelpPaintable__uget_gameInputMappingArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_gameKey = (jm_getGameKey_0 (deref l_gameInputMapping))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (jm_getMappedInput_1__hO__xGameKey (jm_getInputMapping_0 (deref l_gameKeyMapping)) (deref l_gameKey))
        if ((deref jexc) != 0:i64)
            break;
        local l_size2 : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_inputBasicColorArray) (deref l_index) (jr_newArray (deref l_size2)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N76523 : bool = true
        loop ()
            if (not (deref jfirst_N76523))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N76523 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            (jr_aset (jr_aget (deref l_inputBasicColorArray) (deref l_index)) (deref l_index2) (InputMappingHelpPaintable__uget_basicColor this))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) == (deref l_selectedGameKey))))
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (InputMappingHelpPaintable__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jr_str "Found: selected GameKey: ")) (jm_toString_1__hO__xGameKey (InputMappingHelpPaintable__uget_stringUtil this) (deref l_selectedGameKey)))) this (jgetf_UPDATE (InputMappingHelpPaintable__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_actionBasicColor) (deref l_index) (InputMappingHelpPaintable__uget_selectedBasicColor this))
            if ((deref jexc) != 0:i64)
                break;
            local l_indexOfSelectedInput : i64 = (jm_indexOf_1__hO__xInput (deref l_list) (deref l_selectedInput))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_indexOfSelectedInput) >= 0:i64)))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (InputMappingHelpPaintable__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jr_str "Found: selected Input: ")) (jm_toString_1__hO__xInput (InputMappingHelpPaintable__uget_stringUtil this) (deref l_selectedInput)))) this (jgetf_UPDATE (InputMappingHelpPaintable__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (jr_aget (deref l_inputBasicColorArray) (deref l_index)) (deref l_indexOfSelectedInput) (InputMappingHelpPaintable__uget_selectedBasicColor this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jr_aset (deref l_actionBasicColor) (deref l_index) (InputMappingHelpPaintable__uget_basicColor this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jr_aset (deref l_keyInfo) (deref l_index) (jm_getName_0 (deref l_gameInputMapping)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_keyMappingArray) (deref l_index) (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_keyMappingArray this (deref l_keyMappingArray))
    (InputMappingHelpPaintable__uset_actionBasicColor this (deref l_actionBasicColor))
    (InputMappingHelpPaintable__uset_inputBasicColorArray this (deref l_inputBasicColorArray))
    (HelpPaintable__m_setInputInfoP_1__hA__xStringA this (deref l_keyInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingHelpPaintable__uset_myFontProcessor this (InputMappingHelpPaintable__uget_updateMyFontProcessor this))
    return 0:i64
# jsig InputMappingHelpPaintable__m_get_1__pO__xBasicArrayList i64 i64 -> i64
fn InputMappingHelpPaintable__m_get_1__pO__xBasicArrayList (this p_keyList)
    returning i64
    let this = (jI this)
    let p_keyList = (jI p_keyList)
    local l_keyList : i64 = p_keyList
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_key : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_keyList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77712 : bool = true
    loop ()
        if (not (deref jfirst_N77712))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77712 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_key = (jr_aget (jgetf_objectArray (deref l_keyList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_key)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((ji ((deref l_index) + 1:i64)) < (jm_size_0 (deref l_keyList)))))
            if (jt (jb ((jm_size_0 (deref l_keyList)) == 2:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (InputMappingHelpPaintable__sget_AND))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((ji ((deref l_index) + 2:i64)) == (jm_size_0 (deref l_keyList)))))
                    (jm_append_1__hS (deref l_stringBuffer) (InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_append_1__hS (deref l_stringBuffer) (InputMappingHelpPaintable__sget_SEP))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig InputMappingHelpPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn InputMappingHelpPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (InputMappingHelpPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (InputMappingHelpPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (InputMappingHelpPaintable__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hUUIU (deref l_graphics) (InputMappingHelpPaintable__uget_title this) (ji ((deref l_halfWidth) - (InputMappingHelpPaintable__uget_titleBeginWidth this))) (jgetf_charHeight (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (InputMappingHelpPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputInfo : i64 = (InputMappingHelpPaintable__uget_inputInfo this)
    local l_size : i64 = (jr_alen (deref l_inputInfo))
    local l_y : i64 = 0:i64
    local l_deltaX : i64 = 0:i64
    local l_size2 : i64 = 0:i64
    local l_actionString : i64 = 0:i64
    local l_input : i64 = 0:i64
    local l_list : i64 = 0:i64
    local l_sep : i64 = 0:i64
    local l_beginWidth : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78746 : bool = true
    loop ()
        if (not (deref jfirst_N78746))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78746 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_y = (ji ((ji ((deref l_index) + 3:i64)) * (jgetf_charHeight (InputMappingHelpPaintable__uget_updateMyFontProperties this))))
        l_deltaX = 0:i64
        l_list = (jr_aget (InputMappingHelpPaintable__uget_keyMappingArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_size2 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        l_beginWidth = (jr_aget (jgetf_keymappingBeginWidthArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jr_aget (InputMappingHelpPaintable__uget_actionBasicColor this) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        l_actionString = (jr_aget (jgetf_actionStringArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawString_4__hSIIU (deref l_graphics) (deref l_actionString) (ji ((ji ((deref l_halfWidth) - (deref l_beginWidth))) + (deref l_deltaX))) (deref l_y) (InputMappingHelpPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        l_deltaX = (ji ((deref l_deltaX) + (jr_aget (jgetf_actionStringDeltaXArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N79208 : bool = true
        loop ()
            if (not (deref jfirst_N79208))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N79208 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            l_input = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index2))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jr_aget (jr_aget (InputMappingHelpPaintable__uget_inputBasicColorArray this) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_4__hSIIU (deref l_graphics) (jm_getName_0 (deref l_input)) (ji ((ji ((deref l_halfWidth) - (deref l_beginWidth))) + (deref l_deltaX))) (deref l_y) (InputMappingHelpPaintable__uget_anchor this))
            if ((deref jexc) != 0:i64)
                break;
            l_deltaX = (ji ((deref l_deltaX) + (jr_aget (jr_aget (jgetf_inputDeltaXArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            l_sep = (jr_aget (jr_aget (jgetf_sepArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index)) (deref l_index2))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (InputMappingHelpPaintable__uget_basicColor this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_4__hSIIU (deref l_graphics) (deref l_sep) (ji ((ji ((deref l_halfWidth) - (deref l_beginWidth))) + (deref l_deltaX))) (deref l_y) (InputMappingHelpPaintable__uget_anchor this))
            if ((deref jexc) != 0:i64)
                break;
            l_deltaX = (ji ((deref l_deltaX) + (jr_aget (jr_aget (jgetf_sepWidthArray (InputMappingHelpPaintable__uget_updateMyFontProperties this)) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


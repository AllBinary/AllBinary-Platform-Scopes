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
# jclass BasicInputMappingHelpPaintable extends HelpPaintable
# jfield BasicInputMappingHelpPaintable gameInputMappingArray NONE
global BasicInputMappingHelpPaintable__sinit = 0:i64
# jsig BasicInputMappingHelpPaintable__clinit -> i64
fn BasicInputMappingHelpPaintable__clinit ()
    returning i64
    if ((deref BasicInputMappingHelpPaintable__sinit) != 0:i64)
        return 0:i64
    BasicInputMappingHelpPaintable__sinit = 1:i64
    (HelpPaintable__clinit)
    return 0:i64
# jsig BasicInputMappingHelpPaintable__initFields i64 -> i64
fn BasicInputMappingHelpPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (BasicInputMappingHelpPaintable__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicInputMappingHelpPaintable__init_2 i64 i64 i64 -> i64
fn BasicInputMappingHelpPaintable__init_2 (this p_gameInputMappingArray p_basicColor)
    returning i64
    let this = (jI this)
    let p_gameInputMappingArray = (jI p_gameInputMappingArray)
    let p_basicColor = (jI p_basicColor)
    local l_gameInputMappingArray : i64 = p_gameInputMappingArray
    local l_basicColor : i64 = p_basicColor
    (HelpPaintable__init_3 this (jr_str "Help Screen") (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicInputMappingHelpPaintable__initFields this)
    (BasicInputMappingHelpPaintable__uset_gameInputMappingArray this (deref l_gameInputMappingArray))
    (jm_update_2__hOO this (BasicInputMappingHelpPaintable__uget_NONE this) (BasicInputMappingHelpPaintable__uget_NONE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicInputMappingHelpPaintable__new_2 i64 i64 -> i64
fn BasicInputMappingHelpPaintable__new_2 (p_gameInputMappingArray p_basicColor)
    returning i64
    let p_gameInputMappingArray = (jI p_gameInputMappingArray)
    let p_basicColor = (jI p_basicColor)
    (BasicInputMappingHelpPaintable__clinit)
    local this : i64 = (jnew (deref jcid_BasicInputMappingHelpPaintable) (deref jsize_BasicInputMappingHelpPaintable))
    (BasicInputMappingHelpPaintable__init_2 (deref this) p_gameInputMappingArray p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicInputMappingHelpPaintable__m_update_2__pOO__xGameKey_Input i64 i64 i64 -> i64
fn BasicInputMappingHelpPaintable__m_update_2__pOO__xGameKey_Input (this p_selectedGameKey p_selectedInput)
    returning i64
    let this = (jI this)
    let p_selectedGameKey = (jI p_selectedGameKey)
    let p_selectedInput = (jI p_selectedInput)
    local l_selectedGameKey : i64 = p_selectedGameKey
    local l_selectedInput : i64 = p_selectedInput
    local l_gameKeyMapping : i64 = (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_EQUAL : i64 = (jr_str " = ")
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (BasicInputMappingHelpPaintable__uget_gameInputMappingArray this))
    local l_keyInfo : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameInputMapping : i64 = 0:i64
    local l_gameKey : i64 = 0:i64
    local l_list : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69665 : bool = true
    loop ()
        if (not (deref jfirst_N69665))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69665 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameInputMapping = (jr_aget (BasicInputMappingHelpPaintable__uget_gameInputMappingArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_gameKey = (jm_getGameKey_0 (deref l_gameInputMapping))
        if ((deref jexc) != 0:i64)
            break;
        l_list = (jm_getMappedInput_1__hO__xGameKey (jm_getInputMapping_0 (deref l_gameKeyMapping)) (deref l_gameKey))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_keyInfo) (deref l_index) (jm_toString_0 (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_getName_0 (deref l_gameInputMapping))) (deref l_EQUAL)) (jr_strOf (jm_get_1__hO__xBasicArrayList this (deref l_list))))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__m_setInputInfoP_1__hA__xStringA this (deref l_keyInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicInputMappingHelpPaintable__m_get_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicInputMappingHelpPaintable__m_get_1__pO__xBasicArrayList (this p_keyList)
    returning i64
    let this = (jI this)
    let p_keyList = (jI p_keyList)
    local l_keyList : i64 = p_keyList
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_AND : i64 = (jr_str "and ")
    local l_key : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_keyList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70340 : bool = true
    loop ()
        if (not (deref jfirst_N70340))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70340 = false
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
                (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps))) (deref l_AND))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((ji ((deref l_index) + 2:i64)) == (jm_size_0 (deref l_keyList)))))
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_AND))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


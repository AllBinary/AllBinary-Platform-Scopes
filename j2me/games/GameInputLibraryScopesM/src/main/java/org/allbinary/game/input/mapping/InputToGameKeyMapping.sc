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
# jpackage org.allbinary.game.input.mapping
# jclass InputToGameKeyMapping extends InputMapping
# jfield InputToGameKeyMapping gameKeyFactory mappedGameKeys platformToGameKeyMapping negativePlatformToGameKeyMapping
global InputToGameKeyMapping__sinit = 0:i64
global InputToGameKeyMapping__sv_instance = 0:i64
# jsig InputToGameKeyMapping__sget_instance -> i64
fn InputToGameKeyMapping__sget_instance ()
    returning i64
    (InputToGameKeyMapping__clinit)
    return (deref InputToGameKeyMapping__sv_instance)
# jsig InputToGameKeyMapping__sset_instance i64 -> i64
fn InputToGameKeyMapping__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputToGameKeyMapping__clinit)
    InputToGameKeyMapping__sv_instance = v
    return v
# jsig InputToGameKeyMapping__clinit -> i64
fn InputToGameKeyMapping__clinit ()
    returning i64
    if ((deref InputToGameKeyMapping__sinit) != 0:i64)
        return 0:i64
    InputToGameKeyMapping__sinit = 1:i64
    (InputMapping__clinit)
    InputToGameKeyMapping__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig InputToGameKeyMapping__initFields i64 -> i64
fn InputToGameKeyMapping__initFields (this)
    returning i64
    let this = (jI this)
    (InputToGameKeyMapping__uset_gameKeyFactory this (GameKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputToGameKeyMapping__uset_mappedGameKeys this (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jgetf_UP (InputToGameKeyMapping__uget_gameKeyFactory this))) (jr_aput ja1 1:i64 (jgetf_DOWN (InputToGameKeyMapping__uget_gameKeyFactory this))) (jr_aput ja1 2:i64 (jgetf_LEFT (InputToGameKeyMapping__uget_gameKeyFactory this))) (jr_aput ja1 3:i64 (jgetf_RIGHT (InputToGameKeyMapping__uget_gameKeyFactory this))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputToGameKeyMapping__uset_platformToGameKeyMapping this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputToGameKeyMapping__uset_negativePlatformToGameKeyMapping this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__s_getNullInstance_0 -> i64
fn InputToGameKeyMapping__s_getNullInstance_0 ()
    returning i64
    (InputToGameKeyMapping__clinit)
    if (jt (jb ((InputToGameKeyMapping__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (InputToGameKeyMapping__sset_instance (InputToGameKeyMapping__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (InputToGameKeyMapping__sget_instance)
# jsig InputToGameKeyMapping__init_0 i64 -> i64
fn InputToGameKeyMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (InputMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputToGameKeyMapping__initFields this)
    (jm_putF_3__hSOS (InputToGameKeyMapping__uget_logUtil this) (jgetf_START (InputToGameKeyMapping__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (InputToGameKeyMapping__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__new_0 -> i64
fn InputToGameKeyMapping__new_0 ()
    returning i64
    (InputToGameKeyMapping__clinit)
    local this : i64 = (jnew (deref jcid_InputToGameKeyMapping) (deref jsize_InputToGameKeyMapping))
    (InputToGameKeyMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputToGameKeyMapping__m_clear_0 i64 -> i64
fn InputToGameKeyMapping__m_clear_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (ji ((jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this)) - 1:i64))
    local jfirst_N75587 : bool = true
    loop ()
        if (not (deref jfirst_N75587))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75587 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_index) (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_removeAll_0 i64 -> i64
fn InputToGameKeyMapping__m_removeAll_0 (this)
    returning i64
    let this = (jI this)
    (InputMapping__m_removeAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_addMapping_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn InputToGameKeyMapping__m_addMapping_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    local l_index : i64 = (ji ((jm_getMaxMappable_0 (deref l_inputToGameKeyMapping)) - 1:i64))
    local jfirst_N75823 : bool = true
    loop ()
        if (not (deref jfirst_N75823))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75823 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_input : i64 = (jm_getInstance_1__hI (deref l_inputToGameKeyMapping) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_input) != (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this)))))
            (jm_addAll_2__hOU this (deref l_input) (jm_getMappedInput_1__hO__xInput (deref l_inputToGameKeyMapping) (deref l_input)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_addAll_2__pOO__xInput_BasicArrayList i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_addAll_2__pOO__xInput_BasicArrayList (this p_input p_list)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_list = (jI p_list)
    local l_input : i64 = p_input
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N76142 : bool = true
    loop ()
        if (not (deref jfirst_N76142))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N76142 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_mappedToInput : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_2__hOO__xInput_Input this (deref l_input) (deref l_mappedToInput))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_add_2__pOO__xInput_Input i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_add_2__pOO__xInput_Input (this p_input p_mappedToInput)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_mappedToInput = (jI p_mappedToInput)
    local l_input : i64 = p_input
    local l_mappedToInput : i64 = p_mappedToInput
    (InputMapping__m_add_2__hOO__xInput_Input this (deref l_input) (deref l_mappedToInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hOO__xInput_Input this (deref l_input) (deref l_mappedToInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_remove_2__pOO__xInput_Input i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_remove_2__pOO__xInput_Input (this p_input p_mappedToInput)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_mappedToInput = (jI p_mappedToInput)
    local l_input : i64 = p_input
    local l_mappedToInput : i64 = p_mappedToInput
    (jm_putF_3__hSOS (InputToGameKeyMapping__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_1__hO__xInput (StringUtil__s_getInstance_0) (deref l_input))) (jr_str " == ")) (jm_toString_1__hO__xInput (StringUtil__s_getInstance_0) (deref l_mappedToInput)))) this (jr_str "InputToGameKeyMapping::remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMapping__m_remove_2__hOO__xInput_Input this (deref l_input) (deref l_mappedToInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_2__hOU this (deref l_input) (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_set_2__pOO__xInput_Input i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_set_2__pOO__xInput_Input (this p_input p_mappedToInput)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_mappedToInput = (jI p_mappedToInput)
    local l_input : i64 = p_input
    local l_mappedToInput : i64 = p_mappedToInput
    local l_id : i64 = (jm_getId_0 (deref l_mappedToInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_id) >= 0:i64))) and (jt (jb ((deref l_id) < (jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this))))))))
        (jr_aset (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_id) (deref l_input))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputToGameKeyMapping__m_getMaxMappable_0 i64 -> i64
fn InputToGameKeyMapping__m_getMaxMappable_0 (this)
    returning i64
    let this = (jI this)
    return (jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this))
# jsig InputToGameKeyMapping__m_getReverseInstance_1__pI i64 i64 -> i64
fn InputToGameKeyMapping__m_getReverseInstance_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77256 : bool = true
    loop ()
        if (not (deref jfirst_N77256))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77256 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this))))))
            break;
        if (jt (jb ((jm_getId_0 (jr_aget (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_index))) == (deref l_id))))
            local l_input : i64 = (jm_getInstanceById_1__hI (deref l_inputFactory) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_input) != 0:i64)))
                (jm_add_1__hO__xInput (deref l_list) (deref l_input))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig InputToGameKeyMapping__m_initGameKey_2__pOO__xCanvas_GameKey i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_initGameKey_2__pOO__xCanvas_GameKey (this p_canvas p_gameKey)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_gameKey = (jI p_gameKey)
    local l_canvas : i64 = p_canvas
    local l_gameKey : i64 = p_gameKey
    local l_key : i64 = (jm_getKeyCode_1__hI (deref l_canvas) (jm_getId_0 (deref l_gameKey)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_key) < 0:i64))) and (jt (jb ((ji (0:i64 - (deref l_key))) < (jr_alen (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this))))))))
        (jr_aset (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this) (ji (0:i64 - (deref l_key))) (deref l_gameKey))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_key) > 0:i64)))
            if (jt (jb ((jr_aget (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_key)) == (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this)))))
                (jr_aset (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_key) (deref l_gameKey))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (PreLogUtil__s_putOE_4__hSOSO (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_toString_0 (deref l_gameKey))) (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))) (deref l_key))) this (jgetf_INIT (InputToGameKeyMapping__uget_commonStrings this)) (Exception__new_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig InputToGameKeyMapping__m_getSmallestCanvasGameKeyCode_1__pO__xCanvas i64 i64 -> i64
fn InputToGameKeyMapping__m_getSmallestCanvasGameKeyCode_1__pO__xCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    local l_nextKey : i64 = 0:i64
    local l_smallestKey : i64 = 0:i64
    local l_index : i64 = (jr_alen (InputToGameKeyMapping__uget_mappedGameKeys this))
    local jfirst_N78165 : bool = true
    loop ()
        jfirst_N78165 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_nextKey = (jm_getKeyCode_1__hI (deref l_canvas) (jm_getId_0 (jr_aget (InputToGameKeyMapping__uget_mappedGameKeys this) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nextKey) < (deref l_smallestKey))))
            l_smallestKey = (deref l_nextKey)
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_smallestKey)
# jsig InputToGameKeyMapping__m_init_1__pO__xCanvas i64 i64 -> i64
fn InputToGameKeyMapping__m_init_1__pO__xCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    loop ()
        local l_negativePlatformToGameKeyMapping : i64 = (jr_newArray 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_smallestKey : i64 = (jm_getSmallestCanvasGameKeyCode_1__hO__xCanvas this (deref l_canvas))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_smallestKey) < 0:i64)))
            l_smallestKey = (ji ((deref l_smallestKey) - 1:i64))
            if (jt (jb ((deref l_smallestKey) < -256:i64)))
                l_smallestKey = -256:i64
                _;
            l_negativePlatformToGameKeyMapping = (jr_newArray (ji (0:i64 - (deref l_smallestKey))))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = (jr_alen (deref l_negativePlatformToGameKeyMapping))
            local jfirst_N78690 : bool = true
            loop ()
                jfirst_N78690 = false
                if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
                    break;
                (jr_aset (deref l_negativePlatformToGameKeyMapping) (deref l_index) (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (InputToGameKeyMapping__uset_negativePlatformToGameKeyMapping this (deref l_negativePlatformToGameKeyMapping))
            _;
        local l_index : i64 = (jr_alen (InputToGameKeyMapping__uget_mappedGameKeys this))
        local jfirst_N78840 : bool = true
        loop ()
            jfirst_N78840 = false
            if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
                break;
            (jm_initGameKey_2__hOO this (deref l_canvas) (jr_aget (InputToGameKeyMapping__uget_mappedGameKeys this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Throwable)))
        local l_t : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputToGameKeyMapping__uget_logUtil this) (jgetf_EXCEPTION (InputToGameKeyMapping__uget_commonStrings this)) this (jgetf_INIT (InputToGameKeyMapping__uget_commonStrings this)) (deref l_t))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputToGameKeyMapping__m_getInstanceForCanvas_2__pOI__xCanvas_int i64 i64 i64 -> i64
fn InputToGameKeyMapping__m_getInstanceForCanvas_2__pOI__xCanvas_int (this p_canvas p_id)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_id = (jI p_id)
    local l_canvas : i64 = p_canvas
    local l_id : i64 = p_id
    if (jt (jb ((jt (jb ((deref l_id) >= 0:i64))) and (jt (jb ((deref l_id) < (jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this))))))))
        return (jr_aget (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_id))
    else
        if (jt (jb ((jt (jb ((deref l_id) < 0:i64))) and (jt (jb ((ji (0:i64 - (deref l_id))) < (jr_alen (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this))))))))
            return (jr_aget (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this) (ji (0:i64 - (deref l_id))))
        else
            return (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this))
# jsig InputToGameKeyMapping__m_getInstance_1__pI i64 i64 -> i64
fn InputToGameKeyMapping__m_getInstance_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    if (jt (jb ((jt (jb ((deref l_id) >= 0:i64))) and (jt (jb ((deref l_id) < (jr_alen (InputToGameKeyMapping__uget_platformToGameKeyMapping this))))))))
        return (jr_aget (InputToGameKeyMapping__uget_platformToGameKeyMapping this) (deref l_id))
    else
        if (jt (jb ((jt (jb ((deref l_id) < 0:i64))) and (jt (jb ((ji (0:i64 - (deref l_id))) < (jr_alen (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this))))))))
            return (jr_aget (InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping this) (ji (0:i64 - (deref l_id))))
        else
            return (jgetf_NONE (InputToGameKeyMapping__uget_gameKeyFactory this))


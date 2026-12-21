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
# jclass DirectionalAnalogLocationInputProcessor extends AnalogLocationInputProcessor implements GameKeyEventSourceInterface
# jfield DirectionalAnalogLocationInputProcessor logUtil inputProcessorArray gameKeyFactory leftGameKeyEvent rightGameKeyEvent upGameKeyEvent downGameKeyEvent leftTriggerGameKeyEvent rightTriggerGameKeyEvent
global DirectionalAnalogLocationInputProcessor__sinit = 0:i64
# jsig DirectionalAnalogLocationInputProcessor__clinit -> i64
fn DirectionalAnalogLocationInputProcessor__clinit ()
    returning i64
    if ((deref DirectionalAnalogLocationInputProcessor__sinit) != 0:i64)
        return 0:i64
    DirectionalAnalogLocationInputProcessor__sinit = 1:i64
    (AnalogLocationInputProcessor__clinit)
    return 0:i64
# jsig DirectionalAnalogLocationInputProcessor__initFields i64 -> i64
fn DirectionalAnalogLocationInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (DirectionalAnalogLocationInputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_gameKeyFactory this (GameKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_leftGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_rightGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_upGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_downGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_leftTriggerGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__uset_rightTriggerGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionalAnalogLocationInputProcessor__init_1 i64 i64 -> i64
fn DirectionalAnalogLocationInputProcessor__init_1 (this p_inputProcessorArray)
    returning i64
    let this = (jI this)
    let p_inputProcessorArray = (jI p_inputProcessorArray)
    local l_inputProcessorArray : i64 = p_inputProcessorArray
    (AnalogLocationInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionalAnalogLocationInputProcessor__initFields this)
    (DirectionalAnalogLocationInputProcessor__uset_inputProcessorArray this (deref l_inputProcessorArray))
    loop ()
        (DirectionalAnalogLocationInputProcessor__uset_leftGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_LEFT (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        (DirectionalAnalogLocationInputProcessor__uset_rightGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_RIGHT (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        (DirectionalAnalogLocationInputProcessor__uset_upGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_UP (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        (DirectionalAnalogLocationInputProcessor__uset_downGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_DOWN (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        (DirectionalAnalogLocationInputProcessor__uset_leftTriggerGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_KEY_NUM0 (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        (DirectionalAnalogLocationInputProcessor__uset_rightTriggerGameKeyEvent this (jm_getInstanceForInput_2__hOU (GameKeyEventFactory__s_getInstance_0) this (jgetf_KEY_NUM5 (DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory this))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (DirectionalAnalogLocationInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionalAnalogLocationInputProcessor__new_1 i64 -> i64
fn DirectionalAnalogLocationInputProcessor__new_1 (p_inputProcessorArray)
    returning i64
    let p_inputProcessorArray = (jI p_inputProcessorArray)
    (DirectionalAnalogLocationInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_DirectionalAnalogLocationInputProcessor) (deref jsize_DirectionalAnalogLocationInputProcessor))
    (DirectionalAnalogLocationInputProcessor__init_1 (deref this) p_inputProcessorArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectionalAnalogLocationInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInput i64 i64 i64 -> i64
fn DirectionalAnalogLocationInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInput (this p_allbinaryLayerManager p_analogLocationInput)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_analogLocationInput = (jI p_analogLocationInput)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_analogLocationInput : i64 = p_analogLocationInput
    loop ()
        local l_customGPoint : i64 = 0:i64
        l_customGPoint = (jm_getCustomGPoint_0 (deref l_analogLocationInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (jm_getX_0 (deref l_customGPoint))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (jm_getY_0 (deref l_customGPoint))
        if ((deref jexc) != 0:i64)
            break;
        local l_leftTrigger : i64 = (jm_getLeftTrigger_0 (deref l_analogLocationInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_rightTrigger : i64 = (jm_getRightTrigger_0 (deref l_analogLocationInput))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_x) < 0:i64)))
            (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_leftGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_leftGameKeyEvent this) (deref l_x))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_x) > 0:i64)))
                (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_rightGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_rightGameKeyEvent this) (deref l_x))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((deref l_y) < 0:i64)))
            (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_downGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_downGameKeyEvent this) (deref l_y))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_y) > 0:i64)))
                (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_upGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_upGameKeyEvent this) (deref l_y))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((deref l_leftTrigger) > 0:i64)))
            (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_leftTriggerGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_leftTriggerGameKeyEvent this) (deref l_leftTrigger))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_rightTrigger) > 0:i64)))
            (jm_processAnalog_3__hOOI (jr_aget (DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray this) (jm_getKey_0 (DirectionalAnalogLocationInputProcessor__uget_rightTriggerGameKeyEvent this))) (deref l_allbinaryLayerManager) (DirectionalAnalogLocationInputProcessor__uget_rightTriggerGameKeyEvent this) (deref l_rightTrigger))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (DirectionalAnalogLocationInputProcessor__uget_logUtil this) (jr_str "Unable to process analog input") this (jgetf_PROCESS (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionalAnalogLocationInputProcessor__m_getSourceId_0 i64 -> i64
fn DirectionalAnalogLocationInputProcessor__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


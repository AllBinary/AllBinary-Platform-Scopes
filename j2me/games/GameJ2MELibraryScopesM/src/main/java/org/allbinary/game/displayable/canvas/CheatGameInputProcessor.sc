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
# jclass CheatGameInputProcessor extends PlayerGameInput
# jfield CheatGameInputProcessor PROCESS_GAME gameCanvas gameKeyFactory
global CheatGameInputProcessor__sinit = 0:i64
global CheatGameInputProcessor__sv_inputProcessor = 0:i64
# jsig CheatGameInputProcessor__sget_inputProcessor -> i64
fn CheatGameInputProcessor__sget_inputProcessor ()
    returning i64
    (CheatGameInputProcessor__clinit)
    return (deref CheatGameInputProcessor__sv_inputProcessor)
# jsig CheatGameInputProcessor__sset_inputProcessor i64 -> i64
fn CheatGameInputProcessor__sset_inputProcessor (v)
    returning i64
    let v = (jI v)
    (CheatGameInputProcessor__clinit)
    CheatGameInputProcessor__sv_inputProcessor = v
    return v
# jsig CheatGameInputProcessor__clinit -> i64
fn CheatGameInputProcessor__clinit ()
    returning i64
    if ((deref CheatGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    CheatGameInputProcessor__sinit = 1:i64
    (PlayerGameInput__clinit)
    CheatGameInputProcessor__sv_inputProcessor = (SpecialGameInputFactory__sget_NO_SPECIAL_GAME_INPUT)
    return 0:i64
# jsig CheatGameInputProcessor__initFields i64 -> i64
fn CheatGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (CheatGameInputProcessor__uset_PROCESS_GAME this (jr_str "processGame"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CheatGameInputProcessor__uset_gameKeyFactory this (GameKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CheatGameInputProcessor__init_1 i64 i64 -> i64
fn CheatGameInputProcessor__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (PlayerGameInput__init_3 this (BasicArrayListD__new_0) (BasicArrayListD__new_0) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CheatGameInputProcessor__initFields this)
    (CheatGameInputProcessor__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig CheatGameInputProcessor__new_1 i64 -> i64
fn CheatGameInputProcessor__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (CheatGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_CheatGameInputProcessor) (deref jsize_CheatGameInputProcessor))
    (CheatGameInputProcessor__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CheatGameInputProcessor__m_update_0 i64 -> i64
fn CheatGameInputProcessor__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_gameLayerManager : i64 = (jm_getLayerManager_0 (CheatGameInputProcessor__uget_gameCanvas this))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getGameKeyEventList_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N83214 : bool = true
        loop ()
            if (not (deref jfirst_N83214))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N83214 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_anyType : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_key : i64 = (GameKeyEventUtil__s_getKey_1__hO__xAny (deref l_anyType))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_LEVEL_DOWN (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                (jm_strafeLeft_0 (CheatGameInputProcessor__sget_inputProcessor))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            else
                if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_LEVEL_UP (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                    (jm_strafeRight_0 (CheatGameInputProcessor__sget_inputProcessor))
                    if ((deref jexc) != 0:i64)
                        break;
                    break;
                _;
            if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_LEFT (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                (jm_left_0 (CheatGameInputProcessor__sget_inputProcessor))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            else
                if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_RIGHT (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                    (jm_right_0 (CheatGameInputProcessor__sget_inputProcessor))
                    if ((deref jexc) != 0:i64)
                        break;
                    break;
                else
                    if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_UP (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                        (jm_up_0 (CheatGameInputProcessor__sget_inputProcessor))
                        if ((deref jexc) != 0:i64)
                            break;
                        break;
                    else
                        if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_DOWN (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                            (jm_down_0 (CheatGameInputProcessor__sget_inputProcessor))
                            if ((deref jexc) != 0:i64)
                                break;
                            break;
                        else
                            if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_KEY_NUM1 (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                                (jm_special1_2__hOU (CheatGameInputProcessor__sget_inputProcessor) (deref l_gameLayerManager) (GameKeyEvent__sget_NONE))
                                if ((deref jexc) != 0:i64)
                                    break;
                                break;
                            else
                                if (jt (jb ((deref l_key) == (jm_getId_0 (jgetf_KEY_NUM3 (CheatGameInputProcessor__uget_gameKeyFactory this))))))
                                    (jm_special2_2__hOU (CheatGameInputProcessor__sget_inputProcessor) (deref l_gameLayerManager) (GameKeyEvent__sget_NONE))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    break;
                                _;
                            _;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CheatGameInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (CheatGameInputProcessor__uget_commonStrings this)) this (jgetf_UPDATE (CheatGameInputProcessor__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.configuration.feature
# jclass GameFeatureItemCommandListener extends Object implements ItemCommandListener
# jfield GameFeatureItemCommandListener logUtil gameOptionsForm
global GameFeatureItemCommandListener__sinit = 0:i64
# jsig GameFeatureItemCommandListener__clinit -> i64
fn GameFeatureItemCommandListener__clinit ()
    returning i64
    if ((deref GameFeatureItemCommandListener__sinit) != 0:i64)
        return 0:i64
    GameFeatureItemCommandListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameFeatureItemCommandListener__initFields i64 -> i64
fn GameFeatureItemCommandListener__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureItemCommandListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureItemCommandListener__init_1 i64 i64 -> i64
fn GameFeatureItemCommandListener__init_1 (this p_gameOptionsForm)
    returning i64
    let this = (jI this)
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    local l_gameOptionsForm : i64 = p_gameOptionsForm
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemCommandListener__initFields this)
    (GameFeatureItemCommandListener__uset_gameOptionsForm this (deref l_gameOptionsForm))
    return 0:i64
# jsig GameFeatureItemCommandListener__new_1 i64 -> i64
fn GameFeatureItemCommandListener__new_1 (p_gameOptionsForm)
    returning i64
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    (GameFeatureItemCommandListener__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureItemCommandListener) (deref jsize_GameFeatureItemCommandListener))
    (GameFeatureItemCommandListener__init_1 (deref this) p_gameOptionsForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureItemCommandListener__m_commandAction_2__pOO__xCommand_LcduiItem i64 i64 i64 -> i64
fn GameFeatureItemCommandListener__m_commandAction_2__pOO__xCommand_LcduiItem (this p_command p_item)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_item = (jI p_item)
    local l_command : i64 = p_command
    local l_item : i64 = p_item
    loop ()
        local l_itemLabel : i64 = (jm_getLabel_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureItemCommandListener__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_ITEM_LABEL (CommonLabels__s_getInstance_0))) (deref l_itemLabel))) this (jgetf_COMMAND_ACTION (MidletStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_GameConfigurationGauge))))
            (jm_change_2__hOO (GameConfigurationUtil__s_getInstance_0) (GameFeatureItemCommandListener__uget_gameOptionsForm this) (deref l_item))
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
        (jm_put_4__hSOSU (GameFeatureItemCommandListener__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_COMMAND_ACTION (MidletStrings__s_getInstance_0)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


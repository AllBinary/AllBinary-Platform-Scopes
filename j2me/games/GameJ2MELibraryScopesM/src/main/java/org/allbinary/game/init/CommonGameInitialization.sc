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
# jpackage org.allbinary.game.init
# jclass CommonGameInitialization extends BaseGameInitialization
# jfield CommonGameInitialization commonStrings
global CommonGameInitialization__sinit = 0:i64
# jsig CommonGameInitialization__clinit -> i64
fn CommonGameInitialization__clinit ()
    returning i64
    if ((deref CommonGameInitialization__sinit) != 0:i64)
        return 0:i64
    CommonGameInitialization__sinit = 1:i64
    (BaseGameInitialization__clinit)
    return 0:i64
# jsig CommonGameInitialization__initFields i64 -> i64
fn CommonGameInitialization__initFields (this)
    returning i64
    let this = (jI this)
    (CommonGameInitialization__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonGameInitialization__init_2 i64 i64 i64 -> i64
fn CommonGameInitialization__init_2 (this p_resourceInitializationArray p_portion)
    returning i64
    let this = (jI this)
    let p_resourceInitializationArray = (jI p_resourceInitializationArray)
    let p_portion = (jI p_portion)
    local l_resourceInitializationArray : i64 = p_resourceInitializationArray
    local l_portion : i64 = p_portion
    (BaseGameInitialization__init_2 this (deref l_resourceInitializationArray) (deref l_portion))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonGameInitialization__initFields this)
    return 0:i64
# jsig CommonGameInitialization__new_2 i64 i64 -> i64
fn CommonGameInitialization__new_2 (p_resourceInitializationArray p_portion)
    returning i64
    let p_resourceInitializationArray = (jI p_resourceInitializationArray)
    let p_portion = (jI p_portion)
    (CommonGameInitialization__clinit)
    local this : i64 = (jnew (deref jcid_CommonGameInitialization) (deref jsize_CommonGameInitialization))
    (CommonGameInitialization__init_2 (deref this) p_resourceInitializationArray p_portion)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonGameInitialization__m_init_3__pOOI__xAbeClientInformationInterface_CommandListener_int i64 i64 i64 i64 -> i64
fn CommonGameInitialization__m_init_3__pOOI__xAbeClientInformationInterface_CommandListener_int (this p_abeClientInformation p_commandListener p_level)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_level = (jI p_level)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_commandListener : i64 = p_commandListener
    local l_level : i64 = p_level
    (BaseGameInitialization__m_init_3__hOOI__xAbeClientInformationInterface_CommandListener_int this (deref l_abeClientInformation) (deref l_commandListener) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isGameInitialized_0 this))) and (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory)))))))))
        (jm_setGameInitialized_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (SmallIntegerSingletonFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Integers"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (PointFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Points"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AngleFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Angles"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_initGame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (jr_aget (CommonGameInitialization__uget_resourceInitializationArray this) (CommonGameInitialization__uget_GAME_RESOURCES this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BaseGameInitialization__m_resourceInitialization_1__hI this (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonGameInitialization__m_initGame_0 i64 -> i64
fn CommonGameInitialization__m_initGame_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonGameInitialization__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


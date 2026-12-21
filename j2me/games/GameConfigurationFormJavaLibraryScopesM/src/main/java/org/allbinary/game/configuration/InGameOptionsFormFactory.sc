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
# jclass InGameOptionsFormFactory extends Object
# jfield InGameOptionsFormFactory logUtil SINGLETON
global InGameOptionsFormFactory__sinit = 0:i64
global InGameOptionsFormFactory__sv_instance = 0:i64
# jsig InGameOptionsFormFactory__sget_instance -> i64
fn InGameOptionsFormFactory__sget_instance ()
    returning i64
    (InGameOptionsFormFactory__clinit)
    return (deref InGameOptionsFormFactory__sv_instance)
# jsig InGameOptionsFormFactory__sset_instance i64 -> i64
fn InGameOptionsFormFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InGameOptionsFormFactory__clinit)
    InGameOptionsFormFactory__sv_instance = v
    return v
# jsig InGameOptionsFormFactory__clinit -> i64
fn InGameOptionsFormFactory__clinit ()
    returning i64
    if ((deref InGameOptionsFormFactory__sinit) != 0:i64)
        return 0:i64
    InGameOptionsFormFactory__sinit = 1:i64
    (Object__clinit)
    InGameOptionsFormFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig InGameOptionsFormFactory__initFields i64 -> i64
fn InGameOptionsFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InGameOptionsFormFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InGameOptionsFormFactory__uset_SINGLETON this (CommandForm__s_getNullCommandForm_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameOptionsFormFactory__init_0 i64 -> i64
fn InGameOptionsFormFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InGameOptionsFormFactory__initFields this)
# jsig InGameOptionsFormFactory__new_0 -> i64
fn InGameOptionsFormFactory__new_0 ()
    returning i64
    (InGameOptionsFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_InGameOptionsFormFactory) (deref jsize_InGameOptionsFormFactory))
    (InGameOptionsFormFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InGameOptionsFormFactory__s_getInstance_0 -> i64
fn InGameOptionsFormFactory__s_getInstance_0 ()
    returning i64
    (InGameOptionsFormFactory__clinit)
    if (jt (jb ((InGameOptionsFormFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (InGameOptionsFormFactory__sset_instance (InGameOptionsFormFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (InGameOptionsFormFactory__sget_instance)
# jsig InGameOptionsFormFactory__m_init_5__pOOSOO__xCommandListener_Init_String_BasicColor_BasicColor i64 i64 i64 i64 i64 i64 -> i64
fn InGameOptionsFormFactory__m_init_5__pOOSOO__xCommandListener_Init_String_BasicColor_BasicColor (this p_commandListener p_initInterface p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_initInterface = (jI p_initInterface)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_initInterface : i64 = p_initInterface
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    loop ()
        if (jt (jb ((InGameOptionsFormFactory__uget_SINGLETON this) == (CommandForm__s_getNullCommandForm_0))))
            (jm_init_0 (deref l_initInterface))
            if ((deref jexc) != 0:i64)
                break;
            (InGameOptionsFormFactory__uset_SINGLETON this (InGameOptionsForm__new_4 (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor)))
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
        (jm_put_4__hSOSU (InGameOptionsFormFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameOptionsFormFactory__m_get_0 i64 -> i64
fn InGameOptionsFormFactory__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (InGameOptionsFormFactory__uget_SINGLETON this)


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
# jpackage org.allbinary.logic.java.help
# jclass JavaHelpUtil extends Object
# jfield JavaHelpUtil logUtil point dimension contextSensitiveHelpActionEvent commonStrings
global JavaHelpUtil__sinit = 0:i64
global JavaHelpUtil__sv_instance = 0:i64
# jsig JavaHelpUtil__sget_instance -> i64
fn JavaHelpUtil__sget_instance ()
    returning i64
    (JavaHelpUtil__clinit)
    return (deref JavaHelpUtil__sv_instance)
# jsig JavaHelpUtil__sset_instance i64 -> i64
fn JavaHelpUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (JavaHelpUtil__clinit)
    JavaHelpUtil__sv_instance = v
    return v
# jsig JavaHelpUtil__clinit -> i64
fn JavaHelpUtil__clinit ()
    returning i64
    if ((deref JavaHelpUtil__sinit) != 0:i64)
        return 0:i64
    JavaHelpUtil__sinit = 1:i64
    (Object__clinit)
    JavaHelpUtil__sv_instance = (JavaHelpUtil__new_0)
    return 0:i64
# jsig JavaHelpUtil__initFields i64 -> i64
fn JavaHelpUtil__initFields (this)
    returning i64
    let this = (jI this)
    (JavaHelpUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpUtil__uset_point this (Point__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpUtil__uset_dimension this (Dimension__new_2 640:i64 480:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpUtil__uset_contextSensitiveHelpActionEvent this (ActionEvent__new_3 (JLabel__new_0) (ActionEvent__sget_ACTION_FIRST) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JavaHelpUtil__s_getInstance_0 -> i64
fn JavaHelpUtil__s_getInstance_0 ()
    returning i64
    (JavaHelpUtil__clinit)
    return (JavaHelpUtil__sget_instance)
# jsig JavaHelpUtil__init_0 i64 -> i64
fn JavaHelpUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpUtil__initFields this)
    return 0:i64
# jsig JavaHelpUtil__new_0 -> i64
fn JavaHelpUtil__new_0 ()
    returning i64
    (JavaHelpUtil__clinit)
    local this : i64 = (jnew (deref jcid_JavaHelpUtil) (deref jsize_JavaHelpUtil))
    (JavaHelpUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JavaHelpUtil__m_getHelpSet_1__pS i64 i64 -> i64
fn JavaHelpUtil__m_getHelpSet_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    loop ()
        local l_helpSetURI : i64 = (jm_toURI_0 (File__new_1 (deref l_filePath)))
        if ((deref jexc) != 0:i64)
            break;
        local l_helpSetURL : i64 = (jm_toURL_0 (deref l_helpSetURI))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getHelpSet_1__hO__xURL this (deref l_helpSetURL))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (JavaHelpUtil__uget_logUtil this) (jgetf_EXCEPTION (JavaHelpUtil__uget_commonStrings this)) (JavaHelpUtil__s_getInstance_0) (jr_str "set") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JavaHelpUtil__m_getHelpSet_1__pO__xURL i64 i64 -> i64
fn JavaHelpUtil__m_getHelpSet_1__pO__xURL (this p_url)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    local l_url : i64 = p_url
    loop ()
        return (HelpSet__new_2 0:i64 (deref l_url))
# jsig JavaHelpUtil__m_show_1__pO__xHelpSet i64 i64 -> i64
fn JavaHelpUtil__m_show_1__pO__xHelpSet (this p_helpSet)
    returning i64
    let this = (jI this)
    let p_helpSet = (jI p_helpSet)
    local l_helpSet : i64 = p_helpSet
    loop ()
        local l_helpBroker : i64 = (jm_createHelpBroker_0 (deref l_helpSet))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLocation_1__hO (deref l_helpBroker) (JavaHelpUtil__uget_point this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSize_1__hO (deref l_helpBroker) (JavaHelpUtil__uget_dimension this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_actionPerformed_1__hO (DisplayHelpFromSource__new_1 (deref l_helpBroker)) (JavaHelpUtil__uget_contextSensitiveHelpActionEvent this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (JavaHelpUtil__uget_logUtil this) (jr_str "CSH Action") (JavaHelpUtil__s_getInstance_0) (jr_str "show"))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (JavaHelpUtil__uget_logUtil this) (jgetf_EXCEPTION (JavaHelpUtil__uget_commonStrings this)) (JavaHelpUtil__s_getInstance_0) (jr_str "show") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JavaHelpUtil__s_main_1__pA i64 -> i64
fn JavaHelpUtil__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (JavaHelpUtil__clinit)
    local l_args : i64 = p_args
    loop ()
        local l_javaHelpUtil : i64 = (JavaHelpUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_show_1__hO (deref l_javaHelpUtil) (jm_getHelpSet_1__hS (deref l_javaHelpUtil) (jr_str "G:/mnt/bc/mydev/working/automation/InputAutomationJavaApplication/AllBinaryInputAutomationHelp/AllBinaryInputAutomation.hs")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


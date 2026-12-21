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
# jpackage admin.tags
# jclass UserTag extends TableTag
# jfield UserTag role enable
global UserTag__sinit = 0:i64
# jsig UserTag__clinit -> i64
fn UserTag__clinit ()
    returning i64
    if ((deref UserTag__sinit) != 0:i64)
        return 0:i64
    UserTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig UserTag__initFields i64 -> i64
fn UserTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserTag__init_0 i64 -> i64
fn UserTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xUserHelperFactory this (UserHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xUserHelperFactory this (UserHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserTag__new_0 -> i64
fn UserTag__new_0 ()
    returning i64
    (UserTag__clinit)
    local this : i64 = (jnew (deref jcid_UserTag) (deref jsize_UserTag))
    (UserTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserTag__m_setRole_1__pS i64 i64 -> i64
fn UserTag__m_setRole_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (UserTag__uset_role this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (UserRoleData__sget_NAME) (UserTag__uget_role this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserTag__m_setEnable_1__pS i64 i64 -> i64
fn UserTag__m_setEnable_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (UserTag__uset_enable this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_ENABLE (EntryData__s_getInstance_0)) (UserTag__uget_enable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserTag__m_doStartTag_0 i64 -> i64
fn UserTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            return (TableTag__m_doStartTag_0 this)
        return (UserTag__uget_SKIP_BODY this)


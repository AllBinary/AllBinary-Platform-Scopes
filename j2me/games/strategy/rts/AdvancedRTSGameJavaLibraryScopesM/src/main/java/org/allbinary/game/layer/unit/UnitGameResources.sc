#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.unit
# jclass UnitGameResources extends BasicGameResources
# jfield UnitGameResources NAME RESOURCE_ICON_ANIMATION RESOURCE_ICON_BUILD RESOURCE_ICON ICON_SIZE
global UnitGameResources__sinit = 0:i64
global UnitGameResources__sv_ICON = 0:i64
# jsig UnitGameResources__sget_ICON -> i64
fn UnitGameResources__sget_ICON ()
    returning i64
    (UnitGameResources__clinit)
    return (deref UnitGameResources__sv_ICON)
# jsig UnitGameResources__sset_ICON i64 -> i64
fn UnitGameResources__sset_ICON (v)
    returning i64
    let v = (jI v)
    (UnitGameResources__clinit)
    UnitGameResources__sv_ICON = v
    return v
global UnitGameResources__sv_BUILD = 0:i64
# jsig UnitGameResources__sget_BUILD -> i64
fn UnitGameResources__sget_BUILD ()
    returning i64
    (UnitGameResources__clinit)
    return (deref UnitGameResources__sv_BUILD)
# jsig UnitGameResources__sset_BUILD i64 -> i64
fn UnitGameResources__sset_BUILD (v)
    returning i64
    let v = (jI v)
    (UnitGameResources__clinit)
    UnitGameResources__sv_BUILD = v
    return v
global UnitGameResources__sv_DESTROY = 0:i64
# jsig UnitGameResources__sget_DESTROY -> i64
fn UnitGameResources__sget_DESTROY ()
    returning i64
    (UnitGameResources__clinit)
    return (deref UnitGameResources__sv_DESTROY)
# jsig UnitGameResources__sset_DESTROY i64 -> i64
fn UnitGameResources__sset_DESTROY (v)
    returning i64
    let v = (jI v)
    (UnitGameResources__clinit)
    UnitGameResources__sv_DESTROY = v
    return v
global UnitGameResources__sv_ICON_BUILD = 0:i64
# jsig UnitGameResources__sget_ICON_BUILD -> i64
fn UnitGameResources__sget_ICON_BUILD ()
    returning i64
    (UnitGameResources__clinit)
    return (deref UnitGameResources__sv_ICON_BUILD)
# jsig UnitGameResources__sset_ICON_BUILD i64 -> i64
fn UnitGameResources__sset_ICON_BUILD (v)
    returning i64
    let v = (jI v)
    (UnitGameResources__clinit)
    UnitGameResources__sv_ICON_BUILD = v
    return v
# jsig UnitGameResources__clinit -> i64
fn UnitGameResources__clinit ()
    returning i64
    if ((deref UnitGameResources__sinit) != 0:i64)
        return 0:i64
    UnitGameResources__sinit = 1:i64
    (BasicGameResources__clinit)
    UnitGameResources__sv_ICON = (jr_str "_icon")
    UnitGameResources__sv_BUILD = (jr_str "_build")
    UnitGameResources__sv_DESTROY = (jr_str "_destroy")
    UnitGameResources__sv_ICON_BUILD = (jr_concat (jr_str "_icon") (UnitGameResources__sget_BUILD))
    return 0:i64
# jsig UnitGameResources__initFields i64 -> i64
fn UnitGameResources__initFields (this)
    returning i64
    let this = (jI this)
    (UnitGameResources__uset_NAME this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON_ANIMATION this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON_BUILD this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_ICON_SIZE this (jr_str "_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitGameResources__init_0 i64 -> i64
fn UnitGameResources__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicGameResources__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__initFields this)
    return 0:i64
# jsig UnitGameResources__new_0 -> i64
fn UnitGameResources__new_0 ()
    returning i64
    (UnitGameResources__clinit)
    local this : i64 = (jnew (deref jcid_UnitGameResources) (deref jsize_UnitGameResources))
    (UnitGameResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitGameResources__m_append_2__pSS i64 i64 i64 -> i64
fn UnitGameResources__m_append_2__pSS (this p_ROOT p_sizeString)
    returning i64
    let this = (jI this)
    let p_ROOT = (jI p_ROOT)
    let p_sizeString = (jI p_sizeString)
    local l_ROOT : i64 = p_ROOT
    local l_sizeString : i64 = p_sizeString
    (BasicGameResources__m_append_2__hSS this (deref l_ROOT) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_getName_0 (GameGraphicsResourceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__sget_DESTROY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_DESTROY this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__sget_ICON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON_ANIMATION this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__sget_ICON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__uget_ICON_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__sget_ICON_BUILD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (UnitGameResources__uget_ICON_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameResources__uset_RESOURCE_ICON_BUILD this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitGameResources__m_getString_0 i64 -> i64
fn UnitGameResources__m_getString_0 (this)
    returning i64
    let this = (jI this)
    if (jt (AndroidUtil__s_isAndroid_0))
        return (jm_getStringForFeature_1__hU (GameGraphicsResourceUtil__s_getInstance_0) (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (GraphicsFeatureFactory__s_getInstance_0)))
    else
        return (BasicGameResources__m_getString_0 this)


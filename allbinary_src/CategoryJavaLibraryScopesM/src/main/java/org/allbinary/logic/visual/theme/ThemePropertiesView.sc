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
# jpackage org.allbinary.logic.visual.theme
# jclass ThemePropertiesView extends Object implements DomNodeInterface
# jfield ThemePropertiesView themeInterface
global ThemePropertiesView__sinit = 0:i64
# jsig ThemePropertiesView__clinit -> i64
fn ThemePropertiesView__clinit ()
    returning i64
    if ((deref ThemePropertiesView__sinit) != 0:i64)
        return 0:i64
    ThemePropertiesView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ThemePropertiesView__initFields i64 -> i64
fn ThemePropertiesView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThemePropertiesView__init_1 i64 i64 -> i64
fn ThemePropertiesView__init_1 (this p_themeInterface)
    returning i64
    let this = (jI this)
    let p_themeInterface = (jI p_themeInterface)
    local l_themeInterface : i64 = p_themeInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemePropertiesView__initFields this)
    (ThemePropertiesView__uset_themeInterface this (deref l_themeInterface))
    return 0:i64
# jsig ThemePropertiesView__new_1 i64 -> i64
fn ThemePropertiesView__new_1 (p_themeInterface)
    returning i64
    let p_themeInterface = (jI p_themeInterface)
    (ThemePropertiesView__clinit)
    local this : i64 = (jnew (deref jcid_ThemePropertiesView) (deref jsize_ThemePropertiesView))
    (ThemePropertiesView__init_1 (deref this) p_themeInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemePropertiesView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ThemePropertiesView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSU (deref l_document) (jgetf_NAME (ThemeData__s_getInstance_0)) (jm_toHashMap_0 (ThemePropertiesView__uget_themeInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
# jclass FontFamilyView extends CssPropertyView
global FontFamilyView__sinit = 0:i64
# jsig FontFamilyView__clinit -> i64
fn FontFamilyView__clinit ()
    returning i64
    if ((deref FontFamilyView__sinit) != 0:i64)
        return 0:i64
    FontFamilyView__sinit = 1:i64
    (CssPropertyView__clinit)
    return 0:i64
# jsig FontFamilyView__initFields i64 -> i64
fn FontFamilyView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FontFamilyView__init_0 i64 -> i64
fn FontFamilyView__init_0 (this)
    returning i64
    let this = (jI this)
    (CssPropertyView__init_1 this (CssProperty__new_1 (jgetf_VALUE (FontFamilyData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyView__initFields this)
    return 0:i64
# jsig FontFamilyView__new_0 -> i64
fn FontFamilyView__new_0 ()
    returning i64
    (FontFamilyView__clinit)
    local this : i64 = (jnew (deref jcid_FontFamilyView) (deref jsize_FontFamilyView))
    (FontFamilyView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FontFamilyView__init_1 i64 i64 -> i64
fn FontFamilyView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (CssPropertyView__init_1 this (CssProperty__new_1 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyView__initFields this)
    return 0:i64
# jsig FontFamilyView__new_1 i64 -> i64
fn FontFamilyView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (FontFamilyView__clinit)
    local this : i64 = (jnew (deref jcid_FontFamilyView) (deref jsize_FontFamilyView))
    (FontFamilyView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


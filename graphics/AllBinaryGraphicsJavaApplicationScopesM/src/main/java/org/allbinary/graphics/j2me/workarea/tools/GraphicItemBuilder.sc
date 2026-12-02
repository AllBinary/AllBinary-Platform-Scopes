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
# jpackage org.allbinary.graphics.j2me.workarea.tools
# jclass GraphicItemBuilder extends Object
global GraphicItemBuilder__sinit = 0:i64
# jsig GraphicItemBuilder__clinit -> i64
fn GraphicItemBuilder__clinit ()
    returning i64
    if ((deref GraphicItemBuilder__sinit) != 0:i64)
        return 0:i64
    GraphicItemBuilder__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GraphicItemBuilder__initFields i64 -> i64
fn GraphicItemBuilder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GraphicItemBuilder__init_0 i64 -> i64
fn GraphicItemBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicItemBuilder__initFields this)
    return 0:i64
# jsig GraphicItemBuilder__new_0 -> i64
fn GraphicItemBuilder__new_0 ()
    returning i64
    (GraphicItemBuilder__clinit)
    local this : i64 = (jnew (deref jcid_GraphicItemBuilder) (deref jsize_GraphicItemBuilder))
    (GraphicItemBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicItemBuilder__s_getInstance_1__pO i64 -> i64
fn GraphicItemBuilder__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (GraphicItemBuilder__clinit)
    local l_node : i64 = p_node
    local l_graphicItemName : i64 = (jm_getNodeName_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hS (deref l_graphicItemName) (jgetf_LINES (PointsDomUtil__s_getInstance_0))) == 0:i64)))
        return (LinesGraphicItem__new_1 (deref l_node))
    else
        (jthrow (Exception__new_1 (jr_concat (jr_str "Graphic Item Does Not Exist: ") (deref l_graphicItemName))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


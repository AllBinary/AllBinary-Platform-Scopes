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
# jclass GraphicItemFactory extends Object
# jfield GraphicItemFactory graphicItems DEFAULT
global GraphicItemFactory__sinit = 0:i64
global GraphicItemFactory__sv_instance = 0:i64
# jsig GraphicItemFactory__sget_instance -> i64
fn GraphicItemFactory__sget_instance ()
    returning i64
    (GraphicItemFactory__clinit)
    return (deref GraphicItemFactory__sv_instance)
# jsig GraphicItemFactory__sset_instance i64 -> i64
fn GraphicItemFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GraphicItemFactory__clinit)
    GraphicItemFactory__sv_instance = v
    return v
# jsig GraphicItemFactory__clinit -> i64
fn GraphicItemFactory__clinit ()
    returning i64
    if ((deref GraphicItemFactory__sinit) != 0:i64)
        return 0:i64
    GraphicItemFactory__sinit = 1:i64
    (Object__clinit)
    GraphicItemFactory__sv_instance = (GraphicItemFactory__new_0)
    return 0:i64
# jsig GraphicItemFactory__initFields i64 -> i64
fn GraphicItemFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GraphicItemFactory__uset_DEFAULT this (SelectionToolFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicItemFactory__s_getInstance_0 -> i64
fn GraphicItemFactory__s_getInstance_0 ()
    returning i64
    (GraphicItemFactory__clinit)
    return (GraphicItemFactory__sget_instance)
# jsig GraphicItemFactory__init_0 i64 -> i64
fn GraphicItemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicItemFactory__initFields this)
    (GraphicItemFactory__uset_graphicItems this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO__xString_LinesGraphicItemFactory (GraphicItemFactory__uget_graphicItems this) (LinesGraphicItem__s_getStaticName_0) (LinesGraphicItemFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicItemFactory__new_0 -> i64
fn GraphicItemFactory__new_0 ()
    returning i64
    (GraphicItemFactory__clinit)
    local this : i64 = (jnew (deref jcid_GraphicItemFactory) (deref jsize_GraphicItemFactory))
    (GraphicItemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicItemFactory__m_getInstance_1__pS i64 i64 -> i64
fn GraphicItemFactory__m_getInstance_1__pS (this p_itemName)
    returning i64
    let this = (jI this)
    let p_itemName = (jI p_itemName)
    local l_itemName : i64 = p_itemName
    local l_graphicsItemInterfaceFactoryInterface : i64 = (jm_get_1__hS (GraphicItemFactory__uget_graphicItems this) (deref l_itemName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_graphicsItemInterfaceFactoryInterface) == 0:i64)))
        l_graphicsItemInterfaceFactoryInterface = (GraphicItemFactory__uget_DEFAULT this)
        _;
    return (deref l_graphicsItemInterfaceFactoryInterface)
# jsig GraphicItemFactory__m_getInstance_1__pO__xBasicArrayList i64 i64 -> i64
fn GraphicItemFactory__m_getInstance_1__pO__xBasicArrayList (this p_graphicItemNodeList)
    returning i64
    let this = (jI this)
    let p_graphicItemNodeList = (jI p_graphicItemNodeList)
    local l_graphicItemNodeList : i64 = p_graphicItemNodeList
    local l_numberOfItems : i64 = (jm_size_0 (deref l_graphicItemNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_MENUEVENT)))
        _;
    local l_index : i64 = 0:i64
    local jfirst_N71269 : bool = true
    loop ()
        if (not (deref jfirst_N71269))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71269 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfItems)))))
            break;
        local l_graphicItem : i64 = (GraphicItemBuilder__s_getInstance_1__hO__xNode (jm_get_1__hI (deref l_graphicItemNodeList) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUO (deref l_graphicItemHashMap) (jm_getTreeNode_0 (deref l_graphicItem)) (deref l_graphicItem))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_graphicItemHashMap)


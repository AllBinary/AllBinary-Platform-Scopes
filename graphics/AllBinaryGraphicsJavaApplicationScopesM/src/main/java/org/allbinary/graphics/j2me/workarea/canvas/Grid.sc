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
# jpackage org.allbinary.graphics.j2me.workarea.canvas
# jclass Grid extends Object
# jfield Grid grid isGridOn isGridPossible zoom isChanged
global Grid__sinit = 0:i64
# jsig Grid__clinit -> i64
fn Grid__clinit ()
    returning i64
    if ((deref Grid__sinit) != 0:i64)
        return 0:i64
    Grid__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Grid__initFields i64 -> i64
fn Grid__initFields (this)
    returning i64
    let this = (jI this)
    (Grid__uset_isGridOn this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__uset_isGridPossible this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__uset_zoom this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__uset_isChanged this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Grid__init_0 i64 -> i64
fn Grid__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__initFields this)
    return 0:i64
# jsig Grid__new_0 -> i64
fn Grid__new_0 ()
    returning i64
    (Grid__clinit)
    local this : i64 = (jnew (deref jcid_Grid) (deref jsize_Grid))
    (Grid__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Grid__init_1 i64 i64 -> i64
fn Grid__init_1 (this p_grid)
    returning i64
    let this = (jI this)
    let p_grid = (jI p_grid)
    local l_grid : i64 = p_grid
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__initFields this)
    (Grid__uset_grid this (jgetf_grid (deref l_grid)))
    (jm_showGrid_1__hU this (jgetf_isGridOn (deref l_grid)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Grid__uset_isGridPossible this (jgetf_isGridPossible (deref l_grid)))
    (jm_setZoom_1__hI this (jm_getZoom_0 (deref l_grid)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Grid__new_1 i64 -> i64
fn Grid__new_1 (p_grid)
    returning i64
    let p_grid = (jI p_grid)
    (Grid__clinit)
    local this : i64 = (jnew (deref jcid_Grid) (deref jsize_Grid))
    (Grid__init_1 (deref this) p_grid)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Grid__m_isGridOn_0 i64 -> i64
fn Grid__m_isGridOn_0 (this)
    returning i64
    let this = (jI this)
    return (Grid__uget_isGridOn this)
# jsig Grid__m_isGridPossible_0 i64 -> i64
fn Grid__m_isGridPossible_0 (this)
    returning i64
    let this = (jI this)
    return (Grid__uget_isGridPossible this)
# jsig Grid__m_getGrid_0 i64 -> i64
fn Grid__m_getGrid_0 (this)
    returning i64
    let this = (jI this)
    return (Grid__uget_grid this)
# jsig Grid__m_getZoom_0 i64 -> i64
fn Grid__m_getZoom_0 (this)
    returning i64
    let this = (jI this)
    return (Grid__uget_zoom this)
# jsig Grid__m_showGrid_1__pZ i64 i64 -> i64
fn Grid__m_showGrid_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Grid__uset_isGridOn this (deref l_value))
    return 0:i64
# jsig Grid__m_setZoom_1__pI i64 i64 -> i64
fn Grid__m_setZoom_1__pI (this p_zoom)
    returning i64
    let this = (jI this)
    let p_zoom = (jI p_zoom)
    local l_zoom : i64 = p_zoom
    (Grid__uset_zoom this (deref l_zoom))
    if (jt (jb ((Grid__uget_zoom this) < 1:i64)))
        l_zoom = 1:i64
        _;
    (Grid__uset_isChanged this 1:i64)
    return 0:i64


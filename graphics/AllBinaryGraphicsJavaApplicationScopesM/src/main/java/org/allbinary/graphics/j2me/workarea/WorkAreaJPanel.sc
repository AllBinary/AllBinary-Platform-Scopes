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
# jpackage org.allbinary.graphics.j2me.workarea
# jclass WorkAreaJPanel extends JPanel implements WorkAreaJPanelInterface MyCanvasEventListener EventListener Runnable
# jfield WorkAreaJPanel logUtil canvasJPanelList canvasHolderJPanel name selectedFrame propertiesJPanel workAreaJTreeJPanel isPlaying innerJPanel
global WorkAreaJPanel__sinit = 0:i64
global WorkAreaJPanel__sv_document = 0:i64
# jsig WorkAreaJPanel__sget_document -> i64
fn WorkAreaJPanel__sget_document ()
    returning i64
    (WorkAreaJPanel__clinit)
    return (deref WorkAreaJPanel__sv_document)
# jsig WorkAreaJPanel__sset_document i64 -> i64
fn WorkAreaJPanel__sset_document (v)
    returning i64
    let v = (jI v)
    (WorkAreaJPanel__clinit)
    WorkAreaJPanel__sv_document = v
    return v
# jsig WorkAreaJPanel__clinit -> i64
fn WorkAreaJPanel__clinit ()
    returning i64
    if ((deref WorkAreaJPanel__sinit) != 0:i64)
        return 0:i64
    WorkAreaJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig WorkAreaJPanel__initFields i64 -> i64
fn WorkAreaJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (WorkAreaJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__uset_isPlaying this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__init_4 i64 i64 i64 i64 i64 -> i64
fn WorkAreaJPanel__init_4 (this p_name p_dimension p_x p_y)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_dimension = (jI p_dimension)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_name : i64 = p_name
    local l_dimension : i64 = p_dimension
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__initFields this)
    loop ()
        (jm_initComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (WorkAreaJPanel__uset_name this (deref l_name))
        (jm_initMyComponents_1__hO__xDimension this (deref l_dimension))
        if ((deref jexc) != 0:i64)
            break;
        (WorkAreaJPanel__uset_workAreaJTreeJPanel this (WorkAreaJTreeJPanel__new_1 (WorkAreaJPanel__uget_name this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_canvasJPanel : i64 = (CanvasJPanel__new_4 (WorkAreaJPanel__uget_workAreaJTreeJPanel this) (jm_getSize_0 this) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xCanvasJPanel (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_canvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (WorkAreaJPanel__uset_selectedFrame this 0:i64)
        (jm_set_1__hO (WorkAreaJPanel__uget_propertiesJPanel this) (WorkAreaJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xComponent (WorkAreaJPanel__uget_canvasHolderJPanel this) (deref l_canvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__new_4 i64 i64 i64 i64 -> i64
fn WorkAreaJPanel__new_4 (p_name p_dimension p_x p_y)
    returning i64
    let p_name = (jI p_name)
    let p_dimension = (jI p_dimension)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (WorkAreaJPanel__clinit)
    local this : i64 = (jnew (deref jcid_WorkAreaJPanel) (deref jsize_WorkAreaJPanel))
    (WorkAreaJPanel__init_4 (deref this) p_name p_dimension p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJPanel__init_2 i64 i64 i64 -> i64
fn WorkAreaJPanel__init_2 (this p_workAreaDom p_dimension)
    returning i64
    let this = (jI this)
    let p_workAreaDom = (jI p_workAreaDom)
    let p_dimension = (jI p_dimension)
    local l_workAreaDom : i64 = p_workAreaDom
    local l_dimension : i64 = p_dimension
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__initFields this)
    loop ()
        (jm_initComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (WorkAreaJPanel__uset_name this (jm_getName_0 (deref l_workAreaDom)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_initMyComponents_1__hO__xDimension this (deref l_dimension))
        if ((deref jexc) != 0:i64)
            break;
        local l_canvasNodeList : i64 = (jm_getCanvasNodes_0 (deref l_workAreaDom))
        if ((deref jexc) != 0:i64)
            break;
        local l_numberOfFrames : i64 = (jm_size_0 (deref l_canvasNodeList))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N75513 : bool = true
        loop ()
            if (not (deref jfirst_N75513))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75513 = false
            if (not (jt (jb ((deref l_index) < (deref l_numberOfFrames)))))
                break;
            local l_node : i64 = (jm_get_1__hI (deref l_canvasNodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_canvasJPanel : i64 = (CanvasJPanel__new_3 (WorkAreaJPanel__uget_workAreaJTreeJPanel this) (jm_getSize_0 this) (CanvasDom__new_1 (deref l_node)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xCanvasJPanel (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_canvasJPanel))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (WorkAreaJPanel__uset_selectedFrame this 0:i64)
        (jm_add_1__hO__xComponent (WorkAreaJPanel__uget_canvasHolderJPanel this) (jm_getCurrentFrame_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_set_1__hO (WorkAreaJPanel__uget_propertiesJPanel this) (WorkAreaJPanel__uget_workAreaJTreeJPanel this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_LOADINGERROR)))
            (jm_put_4__hSOSU (WorkAreaJPanel__uget_logUtil this) (jr_str "Constructor Error") this (jr_str "WorkAreaJPanel") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__new_2 i64 i64 -> i64
fn WorkAreaJPanel__new_2 (p_workAreaDom p_dimension)
    returning i64
    let p_workAreaDom = (jI p_workAreaDom)
    let p_dimension = (jI p_dimension)
    (WorkAreaJPanel__clinit)
    local this : i64 = (jnew (deref jcid_WorkAreaJPanel) (deref jsize_WorkAreaJPanel))
    (WorkAreaJPanel__init_2 (deref this) p_workAreaDom p_dimension)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJPanel__m_initMyComponents_1__pO__xDimension i64 i64 -> i64
fn WorkAreaJPanel__m_initMyComponents_1__pO__xDimension (this p_dimension)
    returning i64
    let this = (jI this)
    let p_dimension = (jI p_dimension)
    local l_dimension : i64 = p_dimension
    (WorkAreaJPanel__uset_workAreaJTreeJPanel this (WorkAreaJTreeJPanel__new_1 (WorkAreaJPanel__uget_name this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__uset_canvasHolderJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hO__xDimension (WorkAreaJPanel__uget_canvasHolderJPanel this) (deref l_dimension))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (WorkAreaJPanel__uget_canvasHolderJPanel this) (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hO__xDimension this (deref l_dimension))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__uset_canvasJPanelList this (LinkedList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gridBagLayout : i64 = (GridBagLayout__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gridBagConstraints : i64 = (GridBagConstraints__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridBagLayout (WorkAreaJPanel__uget_innerJPanel this) (deref l_gridBagLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_gridx (deref l_gridBagConstraints) 0:i64)
    (jsetf_gridy (deref l_gridBagConstraints) 0:i64)
    (jsetf_gridwidth (deref l_gridBagConstraints) 1:i64)
    (jsetf_fill (deref l_gridBagConstraints) (GridBagConstraints__sget_BOTH))
    (jsetf_weightx (deref l_gridBagConstraints) (jd (bitcast 4587366580439587226:i64 f64)))
    (jsetf_weighty (deref l_gridBagConstraints) (jd (bitcast 4587366580439587226:i64 f64)))
    local l_toolJPanel : i64 = (ToolJPanel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setConstraints_2__hOO__xToolJPanel_GridBagConstraints (deref l_gridBagLayout) (deref l_toolJPanel) (deref l_gridBagConstraints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xToolJPanel (WorkAreaJPanel__uget_innerJPanel this) (deref l_toolJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_gridBagConstraints = (GridBagConstraints__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_gridx (deref l_gridBagConstraints) 1:i64)
    (jsetf_gridy (deref l_gridBagConstraints) 0:i64)
    (jsetf_gridwidth (deref l_gridBagConstraints) 6:i64)
    (jsetf_fill (deref l_gridBagConstraints) (GridBagConstraints__sget_BOTH))
    (jsetf_weightx (deref l_gridBagConstraints) 1:i64)
    (jsetf_weighty (deref l_gridBagConstraints) 1:i64)
    (jm_setConstraints_2__hOO (deref l_gridBagLayout) (WorkAreaJPanel__uget_canvasHolderJPanel this) (deref l_gridBagConstraints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJPanel__uget_innerJPanel this) (WorkAreaJPanel__uget_canvasHolderJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_gridBagConstraints = (GridBagConstraints__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_gridx (deref l_gridBagConstraints) 8:i64)
    (jsetf_gridy (deref l_gridBagConstraints) 0:i64)
    (jsetf_gridwidth (deref l_gridBagConstraints) (GridBagConstraints__sget_REMAINDER))
    (jsetf_fill (deref l_gridBagConstraints) (GridBagConstraints__sget_BOTH))
    (jsetf_weightx (deref l_gridBagConstraints) (jd (bitcast 4591870180066957722:i64 f64)))
    (jsetf_weighty (deref l_gridBagConstraints) (jd (bitcast 4591870180066957722:i64 f64)))
    (WorkAreaJPanel__uset_propertiesJPanel this (PropertiesJPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setConstraints_2__hOO (deref l_gridBagLayout) (WorkAreaJPanel__uget_propertiesJPanel this) (deref l_gridBagConstraints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJPanel__uget_innerJPanel this) (WorkAreaJPanel__uget_propertiesJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvasEventService__s_addListener_1__hO__xMyCanvasEventListener this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_getCanvasHashMap_0 i64 -> i64
fn WorkAreaJPanel__m_getCanvasHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_canvasJPanelHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77562 : bool = true
    loop ()
        if (not (deref jfirst_N77562))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77562 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUO (deref l_canvasJPanelHashMap) (jm_getTreeNode_0 (deref l_canvasJPanel)) (Integer__new_1 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_canvasJPanelHashMap)
# jsig WorkAreaJPanel__m_play_0 i64 -> i64
fn WorkAreaJPanel__m_play_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJPanel__uset_isPlaying this 1:i64)
    return 0:i64
# jsig WorkAreaJPanel__m_stop_0 i64 -> i64
fn WorkAreaJPanel__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJPanel__uset_isPlaying this 0:i64)
    return 0:i64
# jsig WorkAreaJPanel__m_isPlaying_0 i64 -> i64
fn WorkAreaJPanel__m_isPlaying_0 (this)
    returning i64
    let this = (jI this)
    return (WorkAreaJPanel__uget_isPlaying this)
# jsig WorkAreaJPanel__m_getName_0 i64 -> i64
fn WorkAreaJPanel__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (WorkAreaJPanel__uget_name this)
# jsig WorkAreaJPanel__m_setName_1__pS i64 i64 -> i64
fn WorkAreaJPanel__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (WorkAreaJPanel__uset_name this (deref l_value))
    return 0:i64
# jsig WorkAreaJPanel__m_disableCanvas_0 i64 -> i64
fn WorkAreaJPanel__m_disableCanvas_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAll_0 (WorkAreaJPanel__uget_canvasHolderJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_enableCanvas_0 i64 -> i64
fn WorkAreaJPanel__m_enableCanvas_0 (this)
    returning i64
    let this = (jI this)
    (jm_add_1__hO__xComponent (WorkAreaJPanel__uget_canvasHolderJPanel this) (jm_getCurrentFrame_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_deselect_0 i64 -> i64
fn WorkAreaJPanel__m_deselect_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__m_setVisible_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_select_0 i64 -> i64
fn WorkAreaJPanel__m_select_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__m_setVisible_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getComponentCount_0 (WorkAreaJPanel__uget_canvasHolderJPanel this)) == 1:i64)))
        local l_component : i64 = (jm_getComponent_1__hI (WorkAreaJPanel__uget_canvasHolderJPanel this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_component) != 0:i64)))
            (jm_repaint_0 (deref l_component))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WorkAreaJPanel__m_changeZoom_1__pI i64 i64 -> i64
fn WorkAreaJPanel__m_changeZoom_1__pI (this p_factor)
    returning i64
    let this = (jI this)
    let p_factor = (jI p_factor)
    local l_factor : i64 = p_factor
    local l_size : i64 = (jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78500 : bool = true
    loop ()
        if (not (deref jfirst_N78500))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78500 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setZoom_1__hI (jm_getGrid_0 (deref l_canvasJPanel)) (ji ((jm_getZoom_0 (jm_getGrid_0 (deref l_canvasJPanel))) + (deref l_factor))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_getCurrentFrame_0 i64 -> i64
fn WorkAreaJPanel__m_getCurrentFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (WorkAreaJPanel__uget_selectedFrame this))
# jsig WorkAreaJPanel__m_initDuplicate_1__pO__xCanvasJPanel i64 i64 -> i64
fn WorkAreaJPanel__m_initDuplicate_1__pO__xCanvasJPanel (this p_newCanvasJPanel)
    returning i64
    let this = (jI this)
    let p_newCanvasJPanel = (jI p_newCanvasJPanel)
    local l_newCanvasJPanel : i64 = p_newCanvasJPanel
    if (jt (jb ((deref l_newCanvasJPanel) != 0:i64)))
        (jm_add_1__hO__xCanvasJPanel (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_newCanvasJPanel))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_select_1__hI this (ji ((jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this)) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WorkAreaJPanel__m_duplicate_1__pO__xMutableTreeNode i64 i64 -> i64
fn WorkAreaJPanel__m_duplicate_1__pO__xMutableTreeNode (this p_treeNode)
    returning i64
    let this = (jI this)
    let p_treeNode = (jI p_treeNode)
    local l_treeNode : i64 = p_treeNode
    local l_canvasJPanelHashMap : i64 = (jm_getCanvasHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_containsKey_1__hO__xMutableTreeNode (deref l_canvasJPanelHashMap) (deref l_treeNode)))
        local l_frameInteger : i64 = (jm_get_1__hO__xMutableTreeNode (deref l_canvasJPanelHashMap) (deref l_treeNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (jm_intValue_0 (deref l_frameInteger)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_initDuplicate_1__hU this (jm_duplicate_0 (deref l_canvasJPanel)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WorkAreaJPanel__m_autoRotate_2__pII i64 i64 i64 -> i64
fn WorkAreaJPanel__m_autoRotate_2__pII (this p_increments p_totalAngle)
    returning i64
    let this = (jI this)
    let p_increments = (jI p_increments)
    let p_totalAngle = (jI p_totalAngle)
    local l_increments : i64 = p_increments
    local l_totalAngle : i64 = p_totalAngle
    local l_incrementAngle : i64 = (jidiv (deref l_totalAngle) (deref l_increments))
    local l_index : i64 = 1:i64
    local jfirst_N79352 : bool = true
    loop ()
        if (not (deref jfirst_N79352))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79352 = false
        if (not (jt (jb ((deref l_index) < (deref l_increments)))))
            break;
        local l_canvasJPanel : i64 = (jm_getCurrentFrame_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_newCanvasJPanel : i64 = (jm_duplicate_0 (deref l_canvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAngle_1__hI (deref l_newCanvasJPanel) (ji ((deref l_incrementAngle) * (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_initDuplicate_1__hO__xCanvasJPanel this (deref l_newCanvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_explodeAll_0 i64 -> i64
fn WorkAreaJPanel__m_explodeAll_0 (this)
    returning i64
    let this = (jI this)
    local l_canvasJPanel : i64 = (jm_getCurrentFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_explodeAll_0 (deref l_canvasJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_autoExplode_2__pII i64 i64 i64 -> i64
fn WorkAreaJPanel__m_autoExplode_2__pII (this p_numberOfFrames p_explodeType)
    returning i64
    let this = (jI this)
    let p_numberOfFrames = (jI p_numberOfFrames)
    let p_explodeType = (jI p_explodeType)
    local l_numberOfFrames : i64 = p_numberOfFrames
    local l_explodeType : i64 = p_explodeType
    local l_index : i64 = 1:i64
    local jfirst_N79753 : bool = true
    loop ()
        if (not (deref jfirst_N79753))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79753 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfFrames)))))
            break;
        local l_canvasJPanel : i64 = (jm_getCurrentFrame_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_newCanvasJPanel : i64 = (jm_duplicate_0 (deref l_canvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_explode_2__hII (deref l_newCanvasJPanel) (ji ((deref l_index) + 1:i64)) (deref l_explodeType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_initDuplicate_1__hO__xCanvasJPanel this (deref l_newCanvasJPanel))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_autoMirror_0 i64 -> i64
fn WorkAreaJPanel__m_autoMirror_0 (this)
    returning i64
    let this = (jI this)
    local l_canvasJPanel : i64 = (jm_getCurrentFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newCanvasJPanel : i64 = (jm_duplicate_0 (deref l_canvasJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_mirror_0 (deref l_newCanvasJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDuplicate_1__hO__xCanvasJPanel this (deref l_newCanvasJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_select_1__pI i64 i64 -> i64
fn WorkAreaJPanel__m_select_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((deref l_index) < (jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this)))))
        local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_canvasJPanel) != 0:i64)))
            (jm_removeAll_0 (WorkAreaJPanel__uget_canvasHolderJPanel this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hO__xCanvasJPanel (WorkAreaJPanel__uget_canvasHolderJPanel this) (deref l_canvasJPanel))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (WorkAreaJPanel__uset_selectedFrame this (deref l_index))
            (jm_changed_0 (deref l_canvasJPanel))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_repaint_0 (WorkAreaJPanel__uget_canvasHolderJPanel this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_repaint_0 (deref l_canvasJPanel))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WorkAreaJPanel__m_select_1__pO__xMutableTreeNode i64 i64 -> i64
fn WorkAreaJPanel__m_select_1__pO__xMutableTreeNode (this p_treeNode)
    returning i64
    let this = (jI this)
    let p_treeNode = (jI p_treeNode)
    local l_treeNode : i64 = p_treeNode
    local l_canvasJPanelHashMap : i64 = (jm_getCanvasHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_frameInteger : i64 = (jm_get_1__hO__xMutableTreeNode (deref l_canvasJPanelHashMap) (deref l_treeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_frameInteger) != 0:i64)))
        (jm_select_1__hI this (jm_intValue_0 (deref l_frameInteger)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WorkAreaJPanel__s_getDocument_0 -> i64
fn WorkAreaJPanel__s_getDocument_0 ()
    returning i64
    (WorkAreaJPanel__clinit)
    return (WorkAreaJPanel__sget_document)
# jsig WorkAreaJPanel__m_toDocument_0 i64 -> i64
fn WorkAreaJPanel__m_toDocument_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJPanel__sset_document (jm_createDocument_0 (DomHelper__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_workAreaNode : i64 = (jm_createElement_1__hS (WorkAreaJPanel__sget_document) (WorkAreaDom__sget_WORKAREA))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameNode : i64 = (jm_createElement_1__hS (WorkAreaJPanel__sget_document) (WorkAreaDom__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameTextNode : i64 = (jm_createTextNode_1__hS (WorkAreaJPanel__sget_document) (WorkAreaJPanel__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_nameNode) (deref l_nameTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_framesNode : i64 = (jm_createElement_1__hS (WorkAreaJPanel__sget_document) (WorkAreaDom__sget_FRAMES))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N81238 : bool = true
    loop ()
        if (not (deref jfirst_N81238))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81238 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_framesNode) (jm_toDom_0 (deref l_canvasJPanel)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_workAreaNode) (deref l_nameNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_workAreaNode) (deref l_framesNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (WorkAreaJPanel__sget_document) (deref l_workAreaNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WorkAreaJPanel__uget_document this)
# jsig WorkAreaJPanel__m_initComponents_0 i64 -> i64
fn WorkAreaJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJPanel__uset_innerJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addKeyListener_1__hO__xKeyAdapter (WorkAreaJPanel__uget_innerJPanel this) (WorkAreaJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel__u_add_1__hO this (WorkAreaJPanel__uget_innerJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_innerJPanelKeyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_innerJPanelKeyReleased_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Key Pressed1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_innerJPanelKeyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_innerJPanelKeyPressed_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Key Pressed2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_innerJPanelKeyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_innerJPanelKeyTyped_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Key Pressed3"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_keyPressed_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    (jm_keyPressed_1__hO__xAwtKeyEvent (jm_getCurrentFrame_0 this) (deref l_keyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_keyReleased_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig WorkAreaJPanel__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel__m_keyTyped_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig WorkAreaJPanel__m_delete_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_delete_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_canvasJPanelHashMap : i64 = (jm_getCanvasHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_containsKey_1__hU (deref l_canvasJPanelHashMap) (jm_getTreeNode_0 (deref l_evt))))
        (jm_removeAll_0 (WorkAreaJPanel__uget_canvasHolderJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_frameInt : i64 = (jm_get_1__hU (deref l_canvasJPanelHashMap) (jm_getTreeNode_0 (deref l_evt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeAt_1 (WorkAreaJPanel__uget_canvasJPanelList this) (jm_intValue_0 (deref l_frameInt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_select_1__hI this (jm_intValue_0 (deref l_frameInt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WorkAreaJPanel__m_duplicate_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_duplicate_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_duplicate_1__hU this (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_select_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_select_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_select_1__hU this (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Frame Selected"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_rotate_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_rotate_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_canvasJPanelHashMap : i64 = (jm_getCanvasHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_treeNode : i64 = (jm_getTreeNode_0 (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_frameInt : i64 = (jm_get_1__hU (deref l_canvasJPanelHashMap) (jm_getTreeNode_0 (deref l_evt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvasJPanel : i64 = (jm_get_1__hI (WorkAreaJPanel__uget_canvasJPanelList this) (jm_intValue_0 (deref l_frameInt)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_canvasJPanel) != 0:i64)))
        (jm_addAngle_1__hD (deref l_canvasJPanel) (jm_getAngle_0 (deref l_evt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_select_1__hI this (jm_intValue_0 (deref l_frameInt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setStatus_1__hS (StatusFactory__s_getInstance_0) (jr_str "Canvas Rotated"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_explode_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_explode_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_explodeAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_autoExplode_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_autoExplode_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_autoExplode_2__hII this 10:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_center_0 i64 -> i64
fn WorkAreaJPanel__m_center_0 (this)
    returning i64
    let this = (jI this)
    local l_canvasJPanel : i64 = (jm_getCurrentFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_center_0 (deref l_canvasJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_center_1__pO__xMyCanvasEvent i64 i64 -> i64
fn WorkAreaJPanel__m_center_1__pO__xMyCanvasEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_center_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel__m_run_0 i64 -> i64
fn WorkAreaJPanel__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        loop ()
            if (jt 1:i64)
                if (jt (jm_isPlaying_0 this))
                    local l_size : i64 = (jm_size_0 (WorkAreaJPanel__uget_canvasJPanelList this))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_index : i64 = 0:i64
                    local jfirst_N83776 : bool = true
                    loop ()
                        if (not (deref jfirst_N83776))
                            l_index = (ji ((deref l_index) + 1:i64))
                            _;
                        jfirst_N83776 = false
                        if (not (jt (jb ((deref l_index) < (deref l_size)))))
                            break;
                        if (jt (jnot (jm_isPlaying_0 this)))
                            break;
                        (jm_select_1__hI this (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        (Thread__s_sleep_1__hI 100:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (Thread__s_sleep_1__hI 500:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (Thread__s_sleep_1__hI 250:i64)
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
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
# jclass WorkAreaJPanel_1 extends KeyAdapter
# jfield WorkAreaJPanel_1 jouter
# jouter WorkAreaJPanel_1 WorkAreaJPanel
# jsig WorkAreaJPanel_1__clinit -> i64
fn WorkAreaJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJPanel_1__initFields i64 -> i64
fn WorkAreaJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJPanel_1__new_1 i64 -> i64
fn WorkAreaJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJPanel_1) (deref jsize_WorkAreaJPanel_1))
    (WorkAreaJPanel_1__uset_jouter (deref this) p_jouter)
    (KeyAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJPanel_1__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel_1__m_keyTyped_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJPanel_1__u_innerJPanelKeyTyped_1__hU__xAwtKeyEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel_1__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel_1__m_keyPressed_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJPanel_1__u_innerJPanelKeyPressed_1__hU__xAwtKeyEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJPanel_1__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn WorkAreaJPanel_1__m_keyReleased_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJPanel_1__u_innerJPanelKeyReleased_1__hU__xAwtKeyEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


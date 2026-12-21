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
# jclass WorkAreaJTreeJPanel extends JPanel
# jfield WorkAreaJTreeJPanel logUtil commonStrings rootTreeNode workAreaJTree highlightedBasicArrayList copyJMenuItem deleteJMenuItem itemJPopupMenu itemJScrollPane1 rotateJMenuItem workAreaPropertiesJPanel
global WorkAreaJTreeJPanel__sinit = 0:i64
# jsig WorkAreaJTreeJPanel__clinit -> i64
fn WorkAreaJTreeJPanel__clinit ()
    returning i64
    if ((deref WorkAreaJTreeJPanel__sinit) != 0:i64)
        return 0:i64
    WorkAreaJTreeJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig WorkAreaJTreeJPanel__initFields i64 -> i64
fn WorkAreaJTreeJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (WorkAreaJTreeJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__init_1 i64 i64 -> i64
fn WorkAreaJTreeJPanel__init_1 (this p_workAreaName)
    returning i64
    let this = (jI this)
    let p_workAreaName = (jI p_workAreaName)
    local l_workAreaName : i64 = p_workAreaName
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_rootTreeNode this (DefaultMutableTreeNode__new_1 (deref l_workAreaName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAll_0 (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_highlightedBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__new_1 i64 -> i64
fn WorkAreaJTreeJPanel__new_1 (p_workAreaName)
    returning i64
    let p_workAreaName = (jI p_workAreaName)
    (WorkAreaJTreeJPanel__clinit)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel) (deref jsize_WorkAreaJTreeJPanel))
    (WorkAreaJTreeJPanel__init_1 (deref this) p_workAreaName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel__m_add_1__pO__xMutableTreeNode i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_add_1__pO__xMutableTreeNode (this p_treeNode)
    returning i64
    let this = (jI this)
    let p_treeNode = (jI p_treeNode)
    local l_treeNode : i64 = p_treeNode
    (jm_add_1__hO__xMutableTreeNode (WorkAreaJTreeJPanel__uget_rootTreeNode this) (deref l_treeNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_updateTree_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_updateTree_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJTreeJPanel__uset_workAreaJTree this (JTree__new_1 (WorkAreaJTreeJPanel__uget_rootTreeNode this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (WorkAreaJTreeJPanel__uget_workAreaJTree this) (WorkAreaJTreeJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAll_0 (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this) (WorkAreaJTreeJPanel__uget_workAreaJTree this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_getNode_1__pA__xTreePathA i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_getNode_1__pA__xTreePathA (this p_treePathArray)
    returning i64
    let this = (jI this)
    let p_treePathArray = (jI p_treePathArray)
    local l_treePathArray : i64 = p_treePathArray
    local l_basicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_treePathArray) != 0:i64)))
        local l_index : i64 = 0:i64
        local jfirst_N73773 : bool = true
        loop ()
            if (not (deref jfirst_N73773))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73773 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_treePathArray))))))
                break;
            (jm_add_1__hO (deref l_basicArrayList) (jm_getNode_1__hO this (jr_aget (deref l_treePathArray) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_basicArrayList)
# jsig WorkAreaJTreeJPanel__m_getNode_1__pO__xTreePath i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_getNode_1__pO__xTreePath (this p_treePath)
    returning i64
    let this = (jI this)
    let p_treePath = (jI p_treePath)
    local l_treePath : i64 = p_treePath
    if (jt (jb ((deref l_treePath) != 0:i64)))
        local l_obj : i64 = (jm_getPath_0 (deref l_treePath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_obj) != 0:i64)))
            local l_node : i64 = (jr_aget (deref l_obj) (ji ((jr_alen (deref l_obj)) - 1:i64)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (deref l_node)
        _;
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_deselectAll_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_deselectAll_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (WorkAreaJTreeJPanel__uget_highlightedBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (WorkAreaJTreeJPanel__uget_logUtil this) (jr_concat (jr_str "size: ") (jr_strOfLong (deref l_size))) this (jr_str "deselectAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74321 : bool = true
    loop ()
        if (not (deref jfirst_N74321))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74321 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_node : i64 = (jm_get_1__hI (WorkAreaJTreeJPanel__uget_highlightedBasicArrayList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (MyGraphicItemEventService__s_fire_1__hO__xMyGraphicItemEvent (MyGraphicItemEvent__new_1 (MyGraphicItemEventSource__new_2 (MyGraphicItemEventService__sget_DESELECT) (deref l_node))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (WorkAreaJTreeJPanel__uget_highlightedBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_selectGraphicItem_1__pO__xDefaultMutableTreeNode i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_selectGraphicItem_1__pO__xDefaultMutableTreeNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (jm_add_1__hO__xDefaultMutableTreeNode (WorkAreaJTreeJPanel__uget_highlightedBasicArrayList this) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyGraphicItemEventService__s_fire_1__hO__xMyGraphicItemEvent (MyGraphicItemEvent__new_1 (MyGraphicItemEventSource__new_2 (MyGraphicItemEventService__sget_SELECT) (deref l_node))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_removeGraphicItem_1__pO__xDefaultMutableTreeNode i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_removeGraphicItem_1__pO__xDefaultMutableTreeNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (MyGraphicItemEventService__s_fire_1__hO__xMyGraphicItemEvent (MyGraphicItemEvent__new_1 (MyGraphicItemEventSource__new_2 (MyGraphicItemEventService__sget_DELETE) (deref l_node))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_removeCanvas_1__pO__xDefaultMutableTreeNode i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_removeCanvas_1__pO__xDefaultMutableTreeNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_DELETE) (deref l_node))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_remove_1__pO__xTreePath i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_remove_1__pO__xTreePath (this p_treePath)
    returning i64
    let this = (jI this)
    let p_treePath = (jI p_treePath)
    local l_treePath : i64 = p_treePath
    local l_node : i64 = (jm_getNode_1__hO__xTreePath this (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        if (jt (jb (jisa (jclass (jm_getUserObject_0 (deref l_node))) (deref jcid_CanvasTreeLabel))))
            (jm_removeCanvas_1__hO__xDefaultMutableTreeNode this (deref l_node))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_removeGraphicItem_1__hO__xDefaultMutableTreeNode this (deref l_node))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_parent : i64 = (jm_getParent_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xDefaultMutableTreeNode (deref l_parent) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_copy_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_copy_0 (this)
    returning i64
    let this = (jI this)
    local l_treePath : i64 = (jm_getSelectionPath_0 (WorkAreaJTreeJPanel__uget_workAreaJTree this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copy_1__hO__xTreePath this (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTree_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expand_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_copy_1__pO__xTreePath i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_copy_1__pO__xTreePath (this p_treePath)
    returning i64
    let this = (jI this)
    let p_treePath = (jI p_treePath)
    local l_treePath : i64 = p_treePath
    local l_node : i64 = (jm_getNode_1__hO__xTreePath this (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        if (jt (jb (jisa (jclass (jm_getUserObject_0 (deref l_node))) (deref jcid_CanvasTreeLabel))))
            (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_DUPLICATE) (deref l_node))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (MyGraphicItemEventService__s_fire_1__hO__xMyGraphicItemEvent (MyGraphicItemEvent__new_1 (MyGraphicItemEventSource__new_2 (MyGraphicItemEventService__sget_DUPLICATE) (deref l_node))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_rotate_2__pOD__xTreePath_double i64 i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_rotate_2__pOD__xTreePath_double (this p_treePath p_angle)
    returning i64
    let this = (jI this)
    let p_treePath = (jI p_treePath)
    let p_angle = (jI p_angle)
    local l_treePath : i64 = p_treePath
    local l_angle : i64 = p_angle
    local l_node : i64 = (jm_getNode_1__hO__xTreePath this (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        if (jt (jb (jisa (jclass (jm_getUserObject_0 (deref l_node))) (deref jcid_CanvasTreeLabel))))
            (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_3 (MyCanvasEventService__sget_ROTATE) (deref l_angle) (deref l_node))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (MyGraphicItemEventService__s_fire_1__hO__xMyGraphicItemEvent (MyGraphicItemEvent__new_1 (MyGraphicItemEventSource__new_3 (MyGraphicItemEventService__sget_ROTATE) (deref l_angle) (deref l_node))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_getRootTreeNode_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_getRootTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return (WorkAreaJTreeJPanel__uget_rootTreeNode this)
# jsig WorkAreaJTreeJPanel__m_expand_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_expand_0 (this)
    returning i64
    let this = (jI this)
    (jm_expandRow_1__hI (WorkAreaJTreeJPanel__uget_workAreaJTree this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expandRow_1__hI (WorkAreaJTreeJPanel__uget_workAreaJTree this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_expand_1__pO__xTreePath i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_expand_1__pO__xTreePath (this p_treePath)
    returning i64
    let this = (jI this)
    let p_treePath = (jI p_treePath)
    local l_treePath : i64 = p_treePath
    (jm_expandPath_1__hO__xTreePath (WorkAreaJTreeJPanel__uget_workAreaJTree this) (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_initComponents_0 i64 -> i64
fn WorkAreaJTreeJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (WorkAreaJTreeJPanel__uset_itemJPopupMenu this (JPopupMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_deleteJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_copyJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_rotateJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_itemJScrollPane1 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__uset_workAreaPropertiesJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPopupMenuListener_1__hO__xPopupMenuListener (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) (WorkAreaJTreeJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (WorkAreaJTreeJPanel__uget_deleteJMenuItem this) (jr_str "Delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (WorkAreaJTreeJPanel__uget_deleteJMenuItem this) (WorkAreaJTreeJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) (WorkAreaJTreeJPanel__uget_deleteJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (WorkAreaJTreeJPanel__uget_copyJMenuItem this) (jr_str "Copy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (WorkAreaJTreeJPanel__uget_copyJMenuItem this) (WorkAreaJTreeJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) (WorkAreaJTreeJPanel__uget_copyJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (WorkAreaJTreeJPanel__uget_rotateJMenuItem this) (jr_str "Rotate 45*"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (WorkAreaJTreeJPanel__uget_rotateJMenuItem this) (WorkAreaJTreeJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) (WorkAreaJTreeJPanel__uget_rotateJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this) (WorkAreaJTreeJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (WorkAreaJTreeJPanel__uget_itemJScrollPane1 this) (WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel__u_add_1__hO this (WorkAreaJTreeJPanel__uget_itemJScrollPane1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_rotateJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_rotateJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_treePath : i64 = (jm_getSelectionPath_0 (WorkAreaJTreeJPanel__uget_workAreaJTree this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_rotate_2__hOI__xTreePath_int this (deref l_treePath) 45:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateTree_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_expand_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WorkAreaJTreeJPanel__uget_logUtil this) (jgetf_EXCEPTION (WorkAreaJTreeJPanel__uget_commonStrings this)) this (jr_str "rotateJMenuItemMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_workAreaJTreeMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_workAreaJTreeMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_selectedTreePathArray : i64 = (jm_getSelectionPaths_0 (WorkAreaJTreeJPanel__uget_workAreaJTree this))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getNode_1__hA__xTreePathA this (deref l_selectedTreePathArray))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
            if (jt (jb (((jm_getModifiers_0 (deref l_evt)) & (jgetf_BUTTON3_MASK (deref l_evt))) == (jgetf_BUTTON3_MASK (deref l_evt)))))
                local l_index : i64 = 0:i64
                local jfirst_N78221 : bool = true
                loop ()
                    if (not (deref jfirst_N78221))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N78221 = false
                    if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedTreePathArray))))))
                        break;
                    local l_defaultMutableTreeNode : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb (jisa (jclass (jm_getUserObject_0 (deref l_defaultMutableTreeNode))) (deref jcid_CanvasTreeLabel))))
                        (jm_show_3__hOUU (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) this (jm_getX_0 (deref l_evt)) (jm_getY_0 (deref l_evt)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jm_show_3__hOUU (WorkAreaJTreeJPanel__uget_itemJPopupMenu this) this (jm_getX_0 (deref l_evt)) (jm_getY_0 (deref l_evt)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb (((jm_getModifiers_0 (deref l_evt)) & (jgetf_BUTTON1_MASK (deref l_evt))) == (jgetf_BUTTON1_MASK (deref l_evt)))))
                (jm_deselectAll_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 0:i64
                local jfirst_N78625 : bool = true
                loop ()
                    if (not (deref jfirst_N78625))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N78625 = false
                    if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedTreePathArray))))))
                        break;
                    local l_defaultMutableTreeNode : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb (jisa (jclass (jm_getUserObject_0 (deref l_defaultMutableTreeNode))) (deref jcid_CanvasTreeLabel))))
                        (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_SELECT) (deref l_defaultMutableTreeNode))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jm_selectGraphicItem_1__hO__xDefaultMutableTreeNode this (deref l_defaultMutableTreeNode))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WorkAreaJTreeJPanel__uget_logUtil this) (jgetf_EXCEPTION (WorkAreaJTreeJPanel__uget_commonStrings this)) this (jr_str "workAreaJTreeMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeInvisible_1__pO__xPopupMenuEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeInvisible_1__pO__xPopupMenuEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeVisible_1__pO__xPopupMenuEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeVisible_1__pO__xPopupMenuEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_copyJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_copyJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_copy_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WorkAreaJTreeJPanel__uget_logUtil this) (jgetf_EXCEPTION (WorkAreaJTreeJPanel__uget_commonStrings this)) this (jr_str "copyJMenuItemMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_deleteJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_deleteJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_selectedTreePathArray : i64 = (jm_getSelectionPaths_0 (WorkAreaJTreeJPanel__uget_workAreaJTree this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N79462 : bool = true
        loop ()
            if (not (deref jfirst_N79462))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N79462 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedTreePathArray))))))
                break;
            local l_treePath : i64 = (jr_aget (deref l_selectedTreePathArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_remove_1__hO__xTreePath this (deref l_treePath))
            if ((deref jexc) != 0:i64)
                break;
            (jm_updateTree_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_expand_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_repaint_0 this)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WorkAreaJTreeJPanel__uget_logUtil this) (jgetf_EXCEPTION (WorkAreaJTreeJPanel__uget_commonStrings this)) this (jr_str "deleteJMenuItemMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel__m_workAreaPropertiesJPanelMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel__m_workAreaPropertiesJPanelMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jclass WorkAreaJTreeJPanel_1 extends MouseAdapter
# jfield WorkAreaJTreeJPanel_1 jouter
# jouter WorkAreaJTreeJPanel_1 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_1__clinit -> i64
fn WorkAreaJTreeJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_1__initFields i64 -> i64
fn WorkAreaJTreeJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_1__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_1) (deref jsize_WorkAreaJTreeJPanel_1))
    (WorkAreaJTreeJPanel_1__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_1__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_1__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_1__u_workAreaJTreeMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass WorkAreaJTreeJPanel_2 extends PopupMenuListener
# jfield WorkAreaJTreeJPanel_2 jouter
# jouter WorkAreaJTreeJPanel_2 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_2__clinit -> i64
fn WorkAreaJTreeJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_2__initFields i64 -> i64
fn WorkAreaJTreeJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_2__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_2) (deref jsize_WorkAreaJTreeJPanel_2))
    (WorkAreaJTreeJPanel_2__uset_jouter (deref this) p_jouter)
    (PopupMenuListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_2__m_popupMenuCanceled_1__pO__xPopupMenuEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_2__m_popupMenuCanceled_1__pO__xPopupMenuEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeInvisible_1__pO__xPopupMenuEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeInvisible_1__pO__xPopupMenuEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_2__u_itemJPopupMenuPopupMenuWillBecomeInvisible_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeVisible_1__pO__xPopupMenuEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeVisible_1__pO__xPopupMenuEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_2__u_itemJPopupMenuPopupMenuWillBecomeVisible_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass WorkAreaJTreeJPanel_3 extends MouseAdapter
# jfield WorkAreaJTreeJPanel_3 jouter
# jouter WorkAreaJTreeJPanel_3 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_3__clinit -> i64
fn WorkAreaJTreeJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_3__initFields i64 -> i64
fn WorkAreaJTreeJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_3__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_3) (deref jsize_WorkAreaJTreeJPanel_3))
    (WorkAreaJTreeJPanel_3__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_3__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_3__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_3__u_deleteJMenuItemMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass WorkAreaJTreeJPanel_4 extends MouseAdapter
# jfield WorkAreaJTreeJPanel_4 jouter
# jouter WorkAreaJTreeJPanel_4 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_4__clinit -> i64
fn WorkAreaJTreeJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_4__initFields i64 -> i64
fn WorkAreaJTreeJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_4__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_4) (deref jsize_WorkAreaJTreeJPanel_4))
    (WorkAreaJTreeJPanel_4__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_4__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_4__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_4__u_copyJMenuItemMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass WorkAreaJTreeJPanel_5 extends MouseAdapter
# jfield WorkAreaJTreeJPanel_5 jouter
# jouter WorkAreaJTreeJPanel_5 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_5__clinit -> i64
fn WorkAreaJTreeJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_5__initFields i64 -> i64
fn WorkAreaJTreeJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_5__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_5) (deref jsize_WorkAreaJTreeJPanel_5))
    (WorkAreaJTreeJPanel_5__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_5__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_5__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_5__u_rotateJMenuItemMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass WorkAreaJTreeJPanel_6 extends MouseAdapter
# jfield WorkAreaJTreeJPanel_6 jouter
# jouter WorkAreaJTreeJPanel_6 WorkAreaJTreeJPanel
# jsig WorkAreaJTreeJPanel_6__clinit -> i64
fn WorkAreaJTreeJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig WorkAreaJTreeJPanel_6__initFields i64 -> i64
fn WorkAreaJTreeJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaJTreeJPanel_6__new_1 i64 -> i64
fn WorkAreaJTreeJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_WorkAreaJTreeJPanel_6) (deref jsize_WorkAreaJTreeJPanel_6))
    (WorkAreaJTreeJPanel_6__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaJTreeJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaJTreeJPanel_6__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn WorkAreaJTreeJPanel_6__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (WorkAreaJTreeJPanel_6__u_workAreaPropertiesJPanelMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


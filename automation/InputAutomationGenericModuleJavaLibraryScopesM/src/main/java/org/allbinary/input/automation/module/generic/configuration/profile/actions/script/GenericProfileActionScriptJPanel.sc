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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
# jclass GenericProfileActionScriptJPanel extends JPanel implements JTreeInterface
# jfield GenericProfileActionScriptJPanel logUtil commonStrings defaultMutableTreeNode genericProfileActionScript actionScriptJTree jScrollPane1
global GenericProfileActionScriptJPanel__sinit = 0:i64
# jsig GenericProfileActionScriptJPanel__clinit -> i64
fn GenericProfileActionScriptJPanel__clinit ()
    returning i64
    if ((deref GenericProfileActionScriptJPanel__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScriptJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig GenericProfileActionScriptJPanel__initFields i64 -> i64
fn GenericProfileActionScriptJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionScriptJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__uset_defaultMutableTreeNode this (DefaultMutableTreeNode__new_1 (jr_str "Root")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel__init_0 i64 -> i64
fn GenericProfileActionScriptJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__initFields this)
    (jm_putF_3__hSOS (GenericProfileActionScriptJPanel__uget_logUtil this) (jgetf_START (GenericProfileActionScriptJPanel__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GenericProfileActionScriptJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel__new_0 -> i64
fn GenericProfileActionScriptJPanel__new_0 ()
    returning i64
    (GenericProfileActionScriptJPanel__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptJPanel) (deref jsize_GenericProfileActionScriptJPanel))
    (GenericProfileActionScriptJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionScriptJPanel__m_updateJTree_0 i64 -> i64
fn GenericProfileActionScriptJPanel__m_updateJTree_0 (this)
    returning i64
    let this = (jI this)
    local l_defaultTreeModel : i64 = (DefaultTreeModel__new_1 (jm_getGenericProfileActionScript_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultTreeModel (jm_getActionScriptJTree_0 this) (deref l_defaultTreeModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActionScriptJPanel__uget_logUtil this) (jr_str "Updated UI") this (jr_str "updateJTree"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel__m_getGenericProfileActionScript_0 i64 -> i64
fn GenericProfileActionScriptJPanel__m_getGenericProfileActionScript_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionScriptJPanel__uget_genericProfileActionScript this)
# jsig GenericProfileActionScriptJPanel__m_setGenericProfileActionScript_1__pO__xGenericProfileActionScript i64 i64 -> i64
fn GenericProfileActionScriptJPanel__m_setGenericProfileActionScript_1__pO__xGenericProfileActionScript (this p_genericProfileActionScript)
    returning i64
    let this = (jI this)
    let p_genericProfileActionScript = (jI p_genericProfileActionScript)
    local l_genericProfileActionScript : i64 = p_genericProfileActionScript
    (GenericProfileActionScriptJPanel__uset_genericProfileActionScript this (deref l_genericProfileActionScript))
    return 0:i64
# jsig GenericProfileActionScriptJPanel__m_getActionScriptJTree_0 i64 -> i64
fn GenericProfileActionScriptJPanel__m_getActionScriptJTree_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionScriptJPanel__uget_actionScriptJTree this)
# jsig GenericProfileActionScriptJPanel__m_setActionScriptJTree_1__pO__xJTree i64 i64 -> i64
fn GenericProfileActionScriptJPanel__m_setActionScriptJTree_1__pO__xJTree (this p_actionScriptJTree)
    returning i64
    let this = (jI this)
    let p_actionScriptJTree = (jI p_actionScriptJTree)
    local l_actionScriptJTree : i64 = p_actionScriptJTree
    (GenericProfileActionScriptJPanel__uset_actionScriptJTree this (deref l_actionScriptJTree))
    return 0:i64
# jsig GenericProfileActionScriptJPanel__m_initComponents_0 i64 -> i64
fn GenericProfileActionScriptJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionScriptJPanel__uset_jScrollPane1 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__uset_actionScriptJTree this (JTree__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreferredSize_1__hO__xDimension (GenericProfileActionScriptJPanel__uget_actionScriptJTree this) (Dimension__new_2 500:i64 500:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (GenericProfileActionScriptJPanel__uget_actionScriptJTree this) (GenericProfileActionScriptJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (GenericProfileActionScriptJPanel__uget_jScrollPane1 this) (GenericProfileActionScriptJPanel__uget_actionScriptJTree this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel__u_add_1__hO this (GenericProfileActionScriptJPanel__uget_jScrollPane1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseReleased_1__pO__xMouseEvent i64 i64 -> i64
fn GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseReleased_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_button : i64 = (jm_getButton_0 (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_button) == (MouseEvent__sget_BUTTON3))))
        local l_treePath : i64 = (jm_getSelectionPath_0 (jm_getActionScriptJTree_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_treePath) != 0:i64)))
            local l_anyType : i64 = (jm_getLastPathComponent_0 (deref l_treePath))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb (jisa (jclass (deref l_anyType)) (deref jcid_CustomTreeNodeInterface))))
                local l_customTreeNodeInterface : i64 = (deref l_anyType)
                local l_jPopupMenu : i64 = (jm_getJPopupMenu_0 (deref l_customTreeNodeInterface))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_show_3__hOUU (deref l_jPopupMenu) (jm_getSource_0 (deref l_evt)) (jm_getX_0 (deref l_evt)) (jm_getY_0 (deref l_evt)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jclass GenericProfileActionScriptJPanel_1 extends MouseAdapter
# jfield GenericProfileActionScriptJPanel_1 jouter
# jouter GenericProfileActionScriptJPanel_1 GenericProfileActionScriptJPanel
# jsig GenericProfileActionScriptJPanel_1__clinit -> i64
fn GenericProfileActionScriptJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel_1__initFields i64 -> i64
fn GenericProfileActionScriptJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionScriptJPanel_1__new_1 i64 -> i64
fn GenericProfileActionScriptJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptJPanel_1) (deref jsize_GenericProfileActionScriptJPanel_1))
    (GenericProfileActionScriptJPanel_1__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionScriptJPanel_1__m_mouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn GenericProfileActionScriptJPanel_1__m_mouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionScriptJPanel_1__u_actionScriptJTreeMouseClicked_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScriptJPanel_1__m_mouseReleased_1__pO__xMouseEvent i64 i64 -> i64
fn GenericProfileActionScriptJPanel_1__m_mouseReleased_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionScriptJPanel_1__u_actionScriptJTreeMouseReleased_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


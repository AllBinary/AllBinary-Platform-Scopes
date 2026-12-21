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
# jpackage org.allbinary.gui.swing.workers
# jclass JListSwingWorker extends SwingWorker
# jfield JListSwingWorker jList listModel
global JListSwingWorker__sinit = 0:i64
# jsig JListSwingWorker__clinit -> i64
fn JListSwingWorker__clinit ()
    returning i64
    if ((deref JListSwingWorker__sinit) != 0:i64)
        return 0:i64
    JListSwingWorker__sinit = 1:i64
    (SwingWorker__clinit)
    return 0:i64
# jsig JListSwingWorker__initFields i64 -> i64
fn JListSwingWorker__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JListSwingWorker__init_2 i64 i64 i64 -> i64
fn JListSwingWorker__init_2 (this p_jList p_listModel)
    returning i64
    let this = (jI this)
    let p_jList = (jI p_jList)
    let p_listModel = (jI p_listModel)
    local l_jList : i64 = p_jList
    local l_listModel : i64 = p_listModel
    (SwingWorker__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JListSwingWorker__initFields this)
    (jm_setJList_1__hO__xJList this (deref l_jList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setListModel_1__hO__xListModel this (deref l_listModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JListSwingWorker__new_2 i64 i64 -> i64
fn JListSwingWorker__new_2 (p_jList p_listModel)
    returning i64
    let p_jList = (jI p_jList)
    let p_listModel = (jI p_listModel)
    (JListSwingWorker__clinit)
    local this : i64 = (jnew (deref jcid_JListSwingWorker) (deref jsize_JListSwingWorker))
    (JListSwingWorker__init_2 (deref this) p_jList p_listModel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JListSwingWorker__m_doInBackground_0 i64 -> i64
fn JListSwingWorker__m_doInBackground_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JListSwingWorker__m_done_0 i64 -> i64
fn JListSwingWorker__m_done_0 (this)
    returning i64
    let this = (jI this)
    (jm_setModel_1__hO (jm_getJList_0 this) (jm_getListModel_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JListSwingWorker__m_getJList_0 i64 -> i64
fn JListSwingWorker__m_getJList_0 (this)
    returning i64
    let this = (jI this)
    return (JListSwingWorker__uget_jList this)
# jsig JListSwingWorker__m_setJList_1__pO__xJList i64 i64 -> i64
fn JListSwingWorker__m_setJList_1__pO__xJList (this p_jList)
    returning i64
    let this = (jI this)
    let p_jList = (jI p_jList)
    local l_jList : i64 = p_jList
    (JListSwingWorker__uset_jList this (deref l_jList))
    return 0:i64
# jsig JListSwingWorker__m_getListModel_0 i64 -> i64
fn JListSwingWorker__m_getListModel_0 (this)
    returning i64
    let this = (jI this)
    return (JListSwingWorker__uget_listModel this)
# jsig JListSwingWorker__m_setListModel_1__pO__xListModel i64 i64 -> i64
fn JListSwingWorker__m_setListModel_1__pO__xListModel (this p_listModel)
    returning i64
    let this = (jI this)
    let p_listModel = (jI p_listModel)
    local l_listModel : i64 = p_listModel
    (JListSwingWorker__uset_listModel this (deref l_listModel))
    return 0:i64


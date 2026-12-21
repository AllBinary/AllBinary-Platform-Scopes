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
# jpackage org.allbinary.logic.communication.java.vm.stats
# jclass JvmStatisticsView extends JvmStatisticsMapping implements DomNodeInterface
global JvmStatisticsView__sinit = 0:i64
# jsig JvmStatisticsView__clinit -> i64
fn JvmStatisticsView__clinit ()
    returning i64
    if ((deref JvmStatisticsView__sinit) != 0:i64)
        return 0:i64
    JvmStatisticsView__sinit = 1:i64
    (JvmStatisticsMapping__clinit)
    return 0:i64
# jsig JvmStatisticsView__initFields i64 -> i64
fn JvmStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JvmStatisticsView__init_0 i64 -> i64
fn JvmStatisticsView__init_0 (this)
    returning i64
    let this = (jI this)
    (JvmStatisticsMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JvmStatisticsView__initFields this)
    return 0:i64
# jsig JvmStatisticsView__new_0 -> i64
fn JvmStatisticsView__new_0 ()
    returning i64
    (JvmStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_JvmStatisticsView) (deref jsize_JvmStatisticsView))
    (JvmStatisticsView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JvmStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn JvmStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (JvmStatisticsData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


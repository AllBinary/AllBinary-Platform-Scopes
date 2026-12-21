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
# jpackage org.allbinary.game.layer.identification
# jclass GroupLayerManagerListener extends LayerManagerEventListener
# jfield GroupLayerManagerListener logUtil list
global GroupLayerManagerListener__sinit = 0:i64
global GroupLayerManagerListener__sv_SINGLETON = 0:i64
# jsig GroupLayerManagerListener__sget_SINGLETON -> i64
fn GroupLayerManagerListener__sget_SINGLETON ()
    returning i64
    (GroupLayerManagerListener__clinit)
    return (deref GroupLayerManagerListener__sv_SINGLETON)
# jsig GroupLayerManagerListener__sset_SINGLETON i64 -> i64
fn GroupLayerManagerListener__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GroupLayerManagerListener__clinit)
    GroupLayerManagerListener__sv_SINGLETON = v
    return v
# jsig GroupLayerManagerListener__clinit -> i64
fn GroupLayerManagerListener__clinit ()
    returning i64
    if ((deref GroupLayerManagerListener__sinit) != 0:i64)
        return 0:i64
    GroupLayerManagerListener__sinit = 1:i64
    (LayerManagerEventListener__clinit)
    GroupLayerManagerListener__sv_SINGLETON = (GroupLayerManagerListener__new_0)
    return 0:i64
# jsig GroupLayerManagerListener__initFields i64 -> i64
fn GroupLayerManagerListener__initFields (this)
    returning i64
    let this = (jI this)
    (GroupLayerManagerListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupLayerManagerListener__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__s_getInstance_0 -> i64
fn GroupLayerManagerListener__s_getInstance_0 ()
    returning i64
    (GroupLayerManagerListener__clinit)
    return (GroupLayerManagerListener__sget_SINGLETON)
# jsig GroupLayerManagerListener__init_0 i64 -> i64
fn GroupLayerManagerListener__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManagerEventListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupLayerManagerListener__initFields this)
    (jm_addListener_1__hO (LayerManagerEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__new_0 -> i64
fn GroupLayerManagerListener__new_0 ()
    returning i64
    (GroupLayerManagerListener__clinit)
    local this : i64 = (jnew (deref jcid_GroupLayerManagerListener) (deref jsize_GroupLayerManagerListener))
    (GroupLayerManagerListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GroupLayerManagerListener__m_clear_0 i64 -> i64
fn GroupLayerManagerListener__m_clear_0 (this)
    returning i64
    let this = (jI this)
    local l_groupList : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (GroupLayerManagerListener__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N72573 : bool = true
    loop ()
        if (not (deref jfirst_N72573))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N72573 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_groupList = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (deref l_groupList))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_getGroupSizeFromInterface_1__pO__xGroupInterfaceCompositeInterface i64 i64 -> i64
fn GroupLayerManagerListener__m_getGroupSizeFromInterface_1__pO__xGroupInterfaceCompositeInterface (this p_groupInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_groupInterfaceCompositeInterface = (jI p_groupInterfaceCompositeInterface)
    local l_groupInterfaceCompositeInterface : i64 = p_groupInterfaceCompositeInterface
    local l_groupInterfaceArray : i64 = (jm_getGroupInterface_0 (deref l_groupInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getGroupSize_1__hO this (jr_aget (deref l_groupInterfaceArray) 0:i64))
# jsig GroupLayerManagerListener__m_getGroupSize_1__pO__xGroup i64 i64 -> i64
fn GroupLayerManagerListener__m_getGroupSize_1__pO__xGroup (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    local l_id : i64 = (jm_getGroupId_0 (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getGroupSizeById_1__hI this (deref l_id))
# jsig GroupLayerManagerListener__m_getList_1__pO__xGroup i64 i64 -> i64
fn GroupLayerManagerListener__m_getList_1__pO__xGroup (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    local l_id : i64 = (jm_getGroupId_0 (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getListById_1__hI this (deref l_id))
# jsig GroupLayerManagerListener__m_getListById_1__pI i64 i64 -> i64
fn GroupLayerManagerListener__m_getListById_1__pI (this p_groupId)
    returning i64
    let this = (jI this)
    let p_groupId = (jI p_groupId)
    local l_groupId : i64 = p_groupId
    local l_groupList : i64 = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_groupId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_groupList)
# jsig GroupLayerManagerListener__m_getGroupSizeById_1__pI i64 i64 -> i64
fn GroupLayerManagerListener__m_getGroupSizeById_1__pI (this p_groupId)
    returning i64
    let this = (jI this)
    let p_groupId = (jI p_groupId)
    local l_groupId : i64 = p_groupId
    local l_groupList : i64 = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_groupId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_groupList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_size)
# jsig GroupLayerManagerListener__m_areAllOtherGroupsEmpty_1__pO__xGroup i64 i64 -> i64
fn GroupLayerManagerListener__m_areAllOtherGroupsEmpty_1__pO__xGroup (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    local l_id : i64 = (jm_getGroupId_0 (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (GroupLayerManagerListener__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N73606 : bool = true
    loop ()
        if (not (deref jfirst_N73606))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N73606 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((deref l_id) != (deref l_index))))
            local l_groupSize : i64 = (jm_getGroupSizeById_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_groupSize) != 0:i64)))
                (jm_putF_3__hSOS (GroupLayerManagerListener__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Group Size: ")) (deref l_groupSize))) this (jr_str "areAllOtherGroupsEmpty"))
                if ((deref jexc) != 0:i64)
                    break;
                return 0:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig GroupLayerManagerListener__m_isIdInList_2__pIO__xint_BasicArrayList i64 i64 i64 -> i64
fn GroupLayerManagerListener__m_isIdInList_2__pIO__xint_BasicArrayList (this p_id p_excludeGroupList)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_excludeGroupList = (jI p_excludeGroupList)
    local l_id : i64 = p_id
    local l_excludeGroupList : i64 = p_excludeGroupList
    local l_size : i64 = (jm_size_0 (deref l_excludeGroupList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupInterfaceArray : i64 = 0:i64
    local l_groupInterface : i64 = 0:i64
    local l_groupId : i64 = 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N74078 : bool = true
    loop ()
        if (not (deref jfirst_N74078))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N74078 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_groupInterfaceArray = (jr_aget (jgetf_objectArray (deref l_excludeGroupList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_size2 : i64 = (jr_alen (deref l_groupInterfaceArray))
        local l_index2 : i64 = 0:i64
        local jfirst_N74194 : bool = true
        loop ()
            if (not (deref jfirst_N74194))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N74194 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            l_groupInterface = (jr_aget (deref l_groupInterfaceArray) (deref l_index2))
            if ((deref jexc) != 0:i64)
                break;
            l_groupId = (jm_getGroupId_0 (deref l_groupInterface))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_groupId) == (deref l_id))))
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_areAllOtherGroupsLessThan_2__pOI__xBasicArrayList_int i64 i64 i64 -> i64
fn GroupLayerManagerListener__m_areAllOtherGroupsLessThan_2__pOI__xBasicArrayList_int (this p_excludeGroupList p_maxSize)
    returning i64
    let this = (jI this)
    let p_excludeGroupList = (jI p_excludeGroupList)
    let p_maxSize = (jI p_maxSize)
    local l_excludeGroupList : i64 = p_excludeGroupList
    local l_maxSize : i64 = p_maxSize
    local l_size : i64 = (jm_size_0 (GroupLayerManagerListener__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N74595 : bool = true
    loop ()
        if (not (deref jfirst_N74595))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N74595 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jnot (jm_isIdInList_2__hIO__xint_BasicArrayList this (deref l_index) (deref l_excludeGroupList))))
            local l_groupSize : i64 = (jm_getGroupSizeById_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_groupSize) >= (deref l_maxSize))))
                return 0:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig GroupLayerManagerListener__m_init_1__pI i64 i64 -> i64
fn GroupLayerManagerListener__m_init_1__pI (this p_total)
    returning i64
    let this = (jI this)
    let p_total = (jI p_total)
    local l_total : i64 = p_total
    loop ()
        if (jt (jb ((jm_size_0 (GroupLayerManagerListener__uget_list this)) <= (ji ((deref l_total) + 1:i64)))))
            (jm_add_1__hO__xBasicArrayListD (GroupLayerManagerListener__uget_list this) (BasicArrayListD__new_0))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GroupLayerManagerListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_onCreateLayerManagerEvent_1__pO__xLayerManagerEvent i64 i64 -> i64
fn GroupLayerManagerListener__m_onCreateLayerManagerEvent_1__pO__xLayerManagerEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_layerManagerEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupInterfaceArray : i64 = (jm_getGroupInterface_0 (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_groupInterfaceArray))
    local l_id : i64 = 0:i64
    local l_groupList : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75347 : bool = true
    loop ()
        if (not (deref jfirst_N75347))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75347 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_id = (jm_getGroupId_0 (jr_aget (deref l_groupInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        l_groupList = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_id))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_groupList) == 0:i64)))
            (jm_putF_3__hSOS (GroupLayerManagerListener__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "id: ")) (deref l_id))) this (jr_str "onCreateLayerManagerEvent"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer (deref l_groupList) (deref l_layerInterface))))
            (jm_add_1__hO__xAllBinaryLayer (deref l_groupList) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_onDeleteLayerManagerEvent_1__pO__xLayerManagerEvent i64 i64 -> i64
fn GroupLayerManagerListener__m_onDeleteLayerManagerEvent_1__pO__xLayerManagerEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_layerManagerEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupInterfaceArray : i64 = (jm_getGroupInterface_0 (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_groupInterfaceArray))
    local l_id : i64 = 0:i64
    local l_groupList : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76012 : bool = true
    loop ()
        if (not (deref jfirst_N76012))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76012 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_id = (jm_getGroupId_0 (jr_aget (deref l_groupInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        l_groupList = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_id))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xAllBinaryLayer (deref l_groupList) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupLayerManagerListener__m_log_0 i64 -> i64
fn GroupLayerManagerListener__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_GROUP : i64 = (jr_str "Group: ")
    local l_SPACE : i64 = (jgetf_SPACE (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_TOTAL_LABEL : i64 = (jgetf_TOTAL_LABEL (CommonLabels__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (GroupLayerManagerListener__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N76550 : bool = true
    loop ()
        if (not (deref jfirst_N76550))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N76550 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_groupList : i64 = (jr_aget (jgetf_objectArray (GroupLayerManagerListener__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_GROUP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SPACE))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_TOTAL_LABEL))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_groupList)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SPACE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GroupLayerManagerListener__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


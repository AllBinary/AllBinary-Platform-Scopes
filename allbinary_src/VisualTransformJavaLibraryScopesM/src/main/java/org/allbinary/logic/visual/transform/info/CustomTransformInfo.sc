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
# jpackage org.allbinary.logic.visual.transform.info
# jclass CustomTransformInfo extends TransformInfo implements TransformInfoInterface
global CustomTransformInfo__sinit = 0:i64
# jsig CustomTransformInfo__clinit -> i64
fn CustomTransformInfo__clinit ()
    returning i64
    if ((deref CustomTransformInfo__sinit) != 0:i64)
        return 0:i64
    CustomTransformInfo__sinit = 1:i64
    (TransformInfo__clinit)
    return 0:i64
# jsig CustomTransformInfo__initFields i64 -> i64
fn CustomTransformInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomTransformInfo__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTransformInfo__init_8 (this p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    returning i64
    let this = (jI this)
    let p_outputTypeName = (jI p_outputTypeName)
    let p_inputOutputTypeName = (jI p_inputOutputTypeName)
    let p_inputOutputTypeFile = (jI p_inputOutputTypeFile)
    let p_name = (jI p_name)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    let p_dataFileName = (jI p_dataFileName)
    local l_outputTypeName : i64 = p_outputTypeName
    local l_inputOutputTypeName : i64 = p_inputOutputTypeName
    local l_inputOutputTypeFile : i64 = p_inputOutputTypeFile
    local l_name : i64 = p_name
    local l_objectFileName : i64 = p_objectFileName
    local l_objectConfigFileName : i64 = p_objectConfigFileName
    local l_templateFileName : i64 = p_templateFileName
    local l_dataFileName : i64 = p_dataFileName
    (TransformInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTransformInfo__initFields this)
    return 0:i64
# jsig CustomTransformInfo__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTransformInfo__new_8 (p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    returning i64
    let p_outputTypeName = (jI p_outputTypeName)
    let p_inputOutputTypeName = (jI p_inputOutputTypeName)
    let p_inputOutputTypeFile = (jI p_inputOutputTypeFile)
    let p_name = (jI p_name)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    let p_dataFileName = (jI p_dataFileName)
    (CustomTransformInfo__clinit)
    local this : i64 = (jnew (deref jcid_CustomTransformInfo) (deref jsize_CustomTransformInfo))
    (CustomTransformInfo__init_8 (deref this) p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


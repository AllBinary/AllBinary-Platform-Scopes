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
# jpackage org.allbinary.game.score
# jclass HighScoresCanvasChangeLevelInputProcessorFactory extends Object implements HighScoresCanvasInputProcessorFactoryInterface
global HighScoresCanvasChangeLevelInputProcessorFactory__sinit = 0:i64
# jsig HighScoresCanvasChangeLevelInputProcessorFactory__clinit -> i64
fn HighScoresCanvasChangeLevelInputProcessorFactory__clinit ()
    returning i64
    if ((deref HighScoresCanvasChangeLevelInputProcessorFactory__sinit) != 0:i64)
        return 0:i64
    HighScoresCanvasChangeLevelInputProcessorFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScoresCanvasChangeLevelInputProcessorFactory__initFields i64 -> i64
fn HighScoresCanvasChangeLevelInputProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScoresCanvasChangeLevelInputProcessorFactory__init_0 i64 -> i64
fn HighScoresCanvasChangeLevelInputProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoresCanvasChangeLevelInputProcessorFactory__initFields this)
# jsig HighScoresCanvasChangeLevelInputProcessorFactory__new_0 -> i64
fn HighScoresCanvasChangeLevelInputProcessorFactory__new_0 ()
    returning i64
    (HighScoresCanvasChangeLevelInputProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresCanvasChangeLevelInputProcessorFactory) (deref jsize_HighScoresCanvasChangeLevelInputProcessorFactory))
    (HighScoresCanvasChangeLevelInputProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresCanvasChangeLevelInputProcessorFactory__m_getInstance_1__pO__xHighScoresCanvas i64 i64 -> i64
fn HighScoresCanvasChangeLevelInputProcessorFactory__m_getInstance_1__pO__xHighScoresCanvas (this p_highScoresCanvas)
    returning i64
    let this = (jI this)
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    local l_highScoresCanvas : i64 = p_highScoresCanvas
    return (HighScoresCanvasLevelChangeInputProcessor__new_1 (deref l_highScoresCanvas))


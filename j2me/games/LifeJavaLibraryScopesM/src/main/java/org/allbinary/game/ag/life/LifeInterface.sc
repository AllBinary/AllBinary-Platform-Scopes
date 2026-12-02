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
# jpackage org.allbinary.game.ag.life
# jinterface LifeInterface
# jabstract LifeInterface get_0
# jabstract LifeInterface set_1
# jabstract LifeInterface reset_0
# jabstract LifeInterface add_1
# jabstract LifeInterface deaths_1
# jabstract LifeInterface getMaxlives_0
# jabstract LifeInterface isAlive_0
global LifeInterface__sinit = 0:i64
# jsig LifeInterface__clinit -> i64
fn LifeInterface__clinit ()
    returning i64
    if ((deref LifeInterface__sinit) != 0:i64)
        return 0:i64
    LifeInterface__sinit = 1:i64
    return 0:i64


# Generated Code Do Not Modify
# jpackage org.osgi.framework
# jinterface BundleContext
# jabstract BundleContext getBundles_0
# jabstract BundleContext installBundle_1
# jabstract BundleContext registerService_3
# jabstract BundleContext getService_1
# jabstract BundleContext getServiceReferences_2
# jabstract BundleContext getServiceReference_1
global BundleContext__sinit = 0:i64
# jsig BundleContext__clinit -> i64
fn BundleContext__clinit ()
    returning i64
    if ((deref BundleContext__sinit) != 0:i64)
        return 0:i64
    BundleContext__sinit = 1:i64
    return 0:i64


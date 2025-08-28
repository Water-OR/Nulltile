plugins {
    `cpp-library`
    `maven-publish`
}

library {
    linkage = setOf(Linkage.SHARED)
    
    targetMachines = setOf(
        machines.linux.x86_64,
        machines.macOS.x86_64,
        machines.windows.x86,
        machines.windows.x86_64,
    )
    
    source.from(fileTree("../lib/jni").apply { exclude("**/.vscode/**") })
    
    privateHeaders.from(fileTree("../lib/build/generated/sources/headers/java/main/"))
}
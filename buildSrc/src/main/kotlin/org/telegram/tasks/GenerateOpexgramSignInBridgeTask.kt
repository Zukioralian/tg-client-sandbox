package org.telegram.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import org.objectweb.asm.ClassWriter
import org.objectweb.asm.Opcodes
import java.util.jar.JarEntry
import java.util.jar.JarOutputStream

/** Invokes the original auth 20.4.0 accessors that javac hides as synthetic. */
@CacheableTask
abstract class GenerateOpexgramSignInBridgeTask : DefaultTask() {
    @get:OutputFile
    abstract val outputJar: RegularFileProperty

    @TaskAction
    fun generate() {
        val owner = "com/google/android/gms/auth/api/signin/internal/SignInHubActivity"
        val bridge = "com/google/android/gms/auth/api/signin/internal/OpexgramSignInHubActivityBridge"
        val activityDescriptor = "L$owner;"
        val writer = ClassWriter(0)
        writer.visit(Opcodes.V1_8, Opcodes.ACC_PUBLIC or Opcodes.ACC_FINAL or Opcodes.ACC_SUPER,
            bridge, null, "java/lang/Object", null)
        val method = writer.visitMethod(Opcodes.ACC_PUBLIC or Opcodes.ACC_STATIC, "finish",
            "($activityDescriptor)V", null, null)
        method.visitCode()
        method.visitVarInsn(Opcodes.ALOAD, 0)
        method.visitVarInsn(Opcodes.ALOAD, 0)
        method.visitMethodInsn(Opcodes.INVOKESTATIC, owner, "zba", "($activityDescriptor)I", false)
        method.visitVarInsn(Opcodes.ALOAD, 0)
        method.visitMethodInsn(Opcodes.INVOKESTATIC, owner, "zbb",
            "($activityDescriptor)Landroid/content/Intent;", false)
        method.visitMethodInsn(Opcodes.INVOKEVIRTUAL, owner, "setResult",
            "(ILandroid/content/Intent;)V", false)
        method.visitVarInsn(Opcodes.ALOAD, 0)
        method.visitMethodInsn(Opcodes.INVOKEVIRTUAL, owner, "finish", "()V", false)
        method.visitInsn(Opcodes.RETURN)
        method.visitMaxs(3, 1)
        method.visitEnd()
        writer.visitEnd()

        val output = outputJar.get().asFile
        output.parentFile.mkdirs()
        JarOutputStream(output.outputStream()).use { jar ->
            jar.putNextEntry(JarEntry("$bridge.class").apply { time = 0L })
            jar.write(writer.toByteArray())
            jar.closeEntry()
        }
    }
}

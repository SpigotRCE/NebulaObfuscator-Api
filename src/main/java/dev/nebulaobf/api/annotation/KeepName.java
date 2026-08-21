package dev.nebulaobf.api.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

@ObfuscationControl @Retention(RetentionPolicy.RUNTIME)
@Target( {ElementType.TYPE, ElementType.METHOD, ElementType.FIELD}) public @interface KeepName {
  class Processor {
    public static boolean isAnnotated(ClassNode n) {
      return AnnotationProcessor.isAnnotated(n, KeepName.class);
    }

    public static boolean isAnnotated(MethodNode n) {
      return AnnotationProcessor.isAnnotated(n, KeepName.class);
    }

    public static boolean isAnnotated(FieldNode n) {
      return AnnotationProcessor.isAnnotated(n, KeepName.class);
    }
  }
}

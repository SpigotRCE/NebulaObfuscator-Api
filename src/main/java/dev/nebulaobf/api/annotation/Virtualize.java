package dev.nebulaobf.api.annotation;

import org.objectweb.asm.tree.*;

import java.lang.annotation.*;

@ObfuscationControl @Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD}) public @interface Virtualize {
  class Processor {
    public static boolean isAnnotated(ClassNode c) {
      return AnnotationProcessor.isAnnotated(c, Virtualize.class);
    }

    public static boolean isAnnotated(MethodNode n) {
      return AnnotationProcessor.isAnnotated(n, Virtualize.class);
    }
  }
}

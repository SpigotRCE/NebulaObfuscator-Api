package dev.nebulaobf.api.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

@ObfuscationControl
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface Virtualize {
  final class Processor {
    public static boolean isAnnotated(final ClassNode c) {
      return AnnotationProcessor.isAnnotated(c, Virtualize.class);
    }

    public static boolean isAnnotated(final MethodNode n) {
      return AnnotationProcessor.isAnnotated(n, Virtualize.class);
    }
  }
}

package fr.ensta

import org.gradle.api.DefaultTask
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction

class Ecore2JavaTask extends DefaultTask {
    String description = 'Generate Java source code from ECORE model.'
    
    @InputFile
    File genModelPath
    
    @OutputDirectory
    File outputDir

    @TaskAction
    def generateJava() {
        Ecore2Java e2j = new Ecore2Java(getLogger(), outputDir);
        e2j.generate(genModelPath)
    }
}

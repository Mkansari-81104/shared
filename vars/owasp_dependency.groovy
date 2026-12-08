def call() {
    dependencyCheck(
        odcInstallation: 'OWASP-Dependency-Check',
        nvdCredentialsId: 'nvd-key',
        additionalArguments: '--scan ./ --format XML --prettyPrint'
    )
    dependencyCheckPublisher(pattern: '**/dependency-check-report.xml')
}

import kotlinx.kover.gradle.plugin.dsl.AggregationType
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit

plugins {
    id("detekt-convention")
    id("jvm-convention")
    id("tests-convention")
    id("kover-convention")
}

kover {
    reports {
        verify.rule {
            minBound(
                minValue = 90,
                coverageUnits = CoverageUnit.LINE,
                aggregationForGroup = AggregationType.COVERED_PERCENTAGE,
            )
        }
    }
}

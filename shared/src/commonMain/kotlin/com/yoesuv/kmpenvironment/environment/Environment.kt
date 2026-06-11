package com.yoesuv.kmpenvironment.environment

/**
 * Maps BuildKonfig.ENVIRONMENT string to a type-safe enum.
 *
 * Usage:
 *   val env = Environment.from(BuildKonfig.ENVIRONMENT)
 *   when (env) {
 *       Environment.DEVELOPMENT -> ...
 *       Environment.STAGING -> ...
 *       Environment.PRODUCTION -> ...
 *   }
 */
enum class Environment(val value: String) {
    DEVELOPMENT("development"),
    STAGING("staging"),
    PRODUCTION("production");

    companion object {
        fun from(value: String): Environment =
            entries.firstOrNull { it.value == value } ?: DEVELOPMENT
    }

    override fun toString(): String = value
}
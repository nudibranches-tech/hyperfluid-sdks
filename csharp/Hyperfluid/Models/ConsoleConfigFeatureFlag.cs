// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConsoleConfigFeatureFlag>))]
public readonly partial record struct ConsoleConfigFeatureFlag(string Value) : IStringEnum<ConsoleConfigFeatureFlag>
{
    /// <summary><c>show_demo_banner</c></summary>
    public static ConsoleConfigFeatureFlag ShowDemoBanner { get; } = new("show_demo_banner");

    /// <summary><c>vauban_preview</c></summary>
    public static ConsoleConfigFeatureFlag VaubanPreview { get; } = new("vauban_preview");

    /// <summary><c>airflow_enabled</c></summary>
    public static ConsoleConfigFeatureFlag AirflowEnabled { get; } = new("airflow_enabled");

    /// <summary><c>show_marketing</c></summary>
    public static ConsoleConfigFeatureFlag ShowMarketing { get; } = new("show_marketing");

    /// <summary><c>sapience_agent_enabled</c></summary>
    public static ConsoleConfigFeatureFlag SapienceAgentEnabled { get; } = new("sapience_agent_enabled");

    /// <summary><c>sapience_resources_enabled</c></summary>
    public static ConsoleConfigFeatureFlag SapienceResourcesEnabled { get; } = new("sapience_resources_enabled");

    /// <summary><c>ontology_enabled</c></summary>
    public static ConsoleConfigFeatureFlag OntologyEnabled { get; } = new("ontology_enabled");

    /// <summary><c>alerting_enabled</c></summary>
    public static ConsoleConfigFeatureFlag AlertingEnabled { get; } = new("alerting_enabled");

    /// <summary><c>model_serving_enabled</c></summary>
    public static ConsoleConfigFeatureFlag ModelServingEnabled { get; } = new("model_serving_enabled");

    /// <summary><c>ci_farm_enabled</c></summary>
    public static ConsoleConfigFeatureFlag CiFarmEnabled { get; } = new("ci_farm_enabled");

    /// <summary><c>kafka_enabled</c></summary>
    public static ConsoleConfigFeatureFlag KafkaEnabled { get; } = new("kafka_enabled");

    /// <summary><c>scheduled_queries_enabled</c></summary>
    public static ConsoleConfigFeatureFlag ScheduledQueriesEnabled { get; } = new("scheduled_queries_enabled");

    /// <summary><c>compute_docks_enabled</c></summary>
    public static ConsoleConfigFeatureFlag ComputeDocksEnabled { get; } = new("compute_docks_enabled");

    /// <summary><c>nextflow_enabled</c></summary>
    public static ConsoleConfigFeatureFlag NextflowEnabled { get; } = new("nextflow_enabled");

    /// <summary><c>model_catalog_enabled</c></summary>
    public static ConsoleConfigFeatureFlag ModelCatalogEnabled { get; } = new("model_catalog_enabled");

    /// <summary><c>virtual_machines_enabled</c></summary>
    public static ConsoleConfigFeatureFlag VirtualMachinesEnabled { get; } = new("virtual_machines_enabled");

    /// <summary><c>container_command_override_enabled</c></summary>
    public static ConsoleConfigFeatureFlag ContainerCommandOverrideEnabled { get; } =
        new("container_command_override_enabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "show_demo_banner"
                or "vauban_preview"
                or "airflow_enabled"
                or "show_marketing"
                or "sapience_agent_enabled"
                or "sapience_resources_enabled"
                or "ontology_enabled"
                or "alerting_enabled"
                or "model_serving_enabled"
                or "ci_farm_enabled"
                or "kafka_enabled"
                or "scheduled_queries_enabled"
                or "compute_docks_enabled"
                or "nextflow_enabled"
                or "model_catalog_enabled"
                or "virtual_machines_enabled"
                or "container_command_override_enabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>show_demo_banner</c></summary>
        public const string ShowDemoBanner = "show_demo_banner";

        /// <summary><c>vauban_preview</c></summary>
        public const string VaubanPreview = "vauban_preview";

        /// <summary><c>airflow_enabled</c></summary>
        public const string AirflowEnabled = "airflow_enabled";

        /// <summary><c>show_marketing</c></summary>
        public const string ShowMarketing = "show_marketing";

        /// <summary><c>sapience_agent_enabled</c></summary>
        public const string SapienceAgentEnabled = "sapience_agent_enabled";

        /// <summary><c>sapience_resources_enabled</c></summary>
        public const string SapienceResourcesEnabled = "sapience_resources_enabled";

        /// <summary><c>ontology_enabled</c></summary>
        public const string OntologyEnabled = "ontology_enabled";

        /// <summary><c>alerting_enabled</c></summary>
        public const string AlertingEnabled = "alerting_enabled";

        /// <summary><c>model_serving_enabled</c></summary>
        public const string ModelServingEnabled = "model_serving_enabled";

        /// <summary><c>ci_farm_enabled</c></summary>
        public const string CiFarmEnabled = "ci_farm_enabled";

        /// <summary><c>kafka_enabled</c></summary>
        public const string KafkaEnabled = "kafka_enabled";

        /// <summary><c>scheduled_queries_enabled</c></summary>
        public const string ScheduledQueriesEnabled = "scheduled_queries_enabled";

        /// <summary><c>compute_docks_enabled</c></summary>
        public const string ComputeDocksEnabled = "compute_docks_enabled";

        /// <summary><c>nextflow_enabled</c></summary>
        public const string NextflowEnabled = "nextflow_enabled";

        /// <summary><c>model_catalog_enabled</c></summary>
        public const string ModelCatalogEnabled = "model_catalog_enabled";

        /// <summary><c>virtual_machines_enabled</c></summary>
        public const string VirtualMachinesEnabled = "virtual_machines_enabled";

        /// <summary><c>container_command_override_enabled</c></summary>
        public const string ContainerCommandOverrideEnabled = "container_command_override_enabled";
    }

    static ConsoleConfigFeatureFlag IStringEnum<ConsoleConfigFeatureFlag>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConsoleConfigFeatureFlag(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

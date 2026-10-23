// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The per-org sellable feature entitlements.
/// </summary>
/// <remarks>
/// Every variant maps 1:1 onto a [<c>ConsoleConfigFeatureFlag</c>] variant — the
/// deployment-wide Helm flag stays the kill switch and the org entitlement
/// decides within it (<c>effective = global AND org</c>). Deployment-posture flags
/// (<c>ShowMarketing</c>, <c>ShowDemoBanner</c>, <c>VaubanPreview</c>) deliberately have no
/// counterpart here: they are unauthenticated-bootstrap state, not
/// entitlements.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OrgFeature>))]
public readonly partial record struct OrgFeature(string Value) : IStringEnum<OrgFeature>
{
    /// <summary><c>airflow_enabled</c></summary>
    public static OrgFeature AirflowEnabled { get; } = new("airflow_enabled");

    /// <summary><c>sapience_agent_enabled</c></summary>
    public static OrgFeature SapienceAgentEnabled { get; } = new("sapience_agent_enabled");

    /// <summary><c>sapience_resources_enabled</c></summary>
    public static OrgFeature SapienceResourcesEnabled { get; } = new("sapience_resources_enabled");

    /// <summary><c>ontology_enabled</c></summary>
    public static OrgFeature OntologyEnabled { get; } = new("ontology_enabled");

    /// <summary><c>alerting_enabled</c></summary>
    public static OrgFeature AlertingEnabled { get; } = new("alerting_enabled");

    /// <summary><c>model_serving_enabled</c></summary>
    public static OrgFeature ModelServingEnabled { get; } = new("model_serving_enabled");

    /// <summary><c>ci_farm_enabled</c></summary>
    public static OrgFeature CiFarmEnabled { get; } = new("ci_farm_enabled");

    /// <summary><c>kafka_enabled</c></summary>
    public static OrgFeature KafkaEnabled { get; } = new("kafka_enabled");

    /// <summary><c>scheduled_queries_enabled</c></summary>
    public static OrgFeature ScheduledQueriesEnabled { get; } = new("scheduled_queries_enabled");

    /// <summary><c>compute_docks_enabled</c></summary>
    public static OrgFeature ComputeDocksEnabled { get; } = new("compute_docks_enabled");

    /// <summary><c>model_catalog_enabled</c></summary>
    public static OrgFeature ModelCatalogEnabled { get; } = new("model_catalog_enabled");

    /// <summary><c>nextflow_enabled</c></summary>
    public static OrgFeature NextflowEnabled { get; } = new("nextflow_enabled");

    /// <summary><c>virtual_machines_enabled</c></summary>
    public static OrgFeature VirtualMachinesEnabled { get; } = new("virtual_machines_enabled");

    /// <summary><c>container_command_override_enabled</c></summary>
    public static OrgFeature ContainerCommandOverrideEnabled { get; } = new("container_command_override_enabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "airflow_enabled"
                or "sapience_agent_enabled"
                or "sapience_resources_enabled"
                or "ontology_enabled"
                or "alerting_enabled"
                or "model_serving_enabled"
                or "ci_farm_enabled"
                or "kafka_enabled"
                or "scheduled_queries_enabled"
                or "compute_docks_enabled"
                or "model_catalog_enabled"
                or "nextflow_enabled"
                or "virtual_machines_enabled"
                or "container_command_override_enabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>airflow_enabled</c></summary>
        public const string AirflowEnabled = "airflow_enabled";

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

        /// <summary><c>model_catalog_enabled</c></summary>
        public const string ModelCatalogEnabled = "model_catalog_enabled";

        /// <summary><c>nextflow_enabled</c></summary>
        public const string NextflowEnabled = "nextflow_enabled";

        /// <summary><c>virtual_machines_enabled</c></summary>
        public const string VirtualMachinesEnabled = "virtual_machines_enabled";

        /// <summary><c>container_command_override_enabled</c></summary>
        public const string ContainerCommandOverrideEnabled = "container_command_override_enabled";
    }

    static OrgFeature IStringEnum<OrgFeature>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OrgFeature(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

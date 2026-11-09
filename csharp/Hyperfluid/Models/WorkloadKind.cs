// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What kind of workload a container belongs to, as the operator's inventory
/// classifies it (label-first, then ownerRef-chain — see
/// <c>hf_bin_operator::domain::workload_inventory::owner</c>, P2a). Serialized
/// verbatim (no <c>rename_all</c>) so the wire string is the bare Rust variant
/// name, matching <c>ServiceLinkKind</c>'s own convention — the overlapping
/// variants (<c>ContainerApp</c>, <c>Pipeline</c>, <c>Airflow</c>, <c>Trino</c>, <c>Kafka</c>,
/// <c>ManagedPostgreSQL</c>, <c>HfKeyValueCache</c>) must read identically in the
/// environment-map and the workload-security views for the same resource.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WorkloadKind>))]
public readonly partial record struct WorkloadKind(string Value) : IStringEnum<WorkloadKind>
{
    /// <summary><c>ContainerApp</c></summary>
    public static WorkloadKind ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>AppInstance</c></summary>
    public static WorkloadKind AppInstance { get; } = new("AppInstance");

    /// <summary><c>Pipeline</c></summary>
    public static WorkloadKind Pipeline { get; } = new("Pipeline");

    /// <summary><c>Airflow</c></summary>
    public static WorkloadKind Airflow { get; } = new("Airflow");

    /// <summary><c>ComputeDock</c></summary>
    public static WorkloadKind ComputeDock { get; } = new("ComputeDock");

    /// <summary><c>DevWorkstation</c></summary>
    public static WorkloadKind DevWorkstation { get; } = new("DevWorkstation");

    /// <summary><c>AiAgent</c></summary>
    public static WorkloadKind AiAgent { get; } = new("AiAgent");

    /// <summary><c>Agent</c></summary>
    public static WorkloadKind Agent { get; } = new("Agent");

    /// <summary><c>GithubRunner</c></summary>
    public static WorkloadKind GithubRunner { get; } = new("GithubRunner");

    /// <summary><c>ForgejoRunner</c></summary>
    public static WorkloadKind ForgejoRunner { get; } = new("ForgejoRunner");

    /// <summary><c>ModelServing</c></summary>
    public static WorkloadKind ModelServing { get; } = new("ModelServing");

    /// <summary><c>ManagedPostgreSQL</c></summary>
    public static WorkloadKind ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary><c>HfKeyValueCache</c></summary>
    public static WorkloadKind HfKeyValueCache { get; } = new("HfKeyValueCache");

    /// <summary><c>HfRabbitMq</c></summary>
    public static WorkloadKind HfRabbitMq { get; } = new("HfRabbitMq");

    /// <summary><c>Kafka</c></summary>
    public static WorkloadKind Kafka { get; } = new("Kafka");

    /// <summary><c>Trino</c></summary>
    public static WorkloadKind Trino { get; } = new("Trino");

    /// <summary><c>Registry</c></summary>
    public static WorkloadKind Registry { get; } = new("Registry");

    /// <summary><c>Platform</c></summary>
    public static WorkloadKind Platform { get; } = new("Platform");

    /// <summary><c>Other</c></summary>
    public static WorkloadKind Other { get; } = new("Other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ContainerApp"
                or "AppInstance"
                or "Pipeline"
                or "Airflow"
                or "ComputeDock"
                or "DevWorkstation"
                or "AiAgent"
                or "Agent"
                or "GithubRunner"
                or "ForgejoRunner"
                or "ModelServing"
                or "ManagedPostgreSQL"
                or "HfKeyValueCache"
                or "HfRabbitMq"
                or "Kafka"
                or "Trino"
                or "Registry"
                or "Platform"
                or "Other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>AppInstance</c></summary>
        public const string AppInstance = "AppInstance";

        /// <summary><c>Pipeline</c></summary>
        public const string Pipeline = "Pipeline";

        /// <summary><c>Airflow</c></summary>
        public const string Airflow = "Airflow";

        /// <summary><c>ComputeDock</c></summary>
        public const string ComputeDock = "ComputeDock";

        /// <summary><c>DevWorkstation</c></summary>
        public const string DevWorkstation = "DevWorkstation";

        /// <summary><c>AiAgent</c></summary>
        public const string AiAgent = "AiAgent";

        /// <summary><c>Agent</c></summary>
        public const string Agent = "Agent";

        /// <summary><c>GithubRunner</c></summary>
        public const string GithubRunner = "GithubRunner";

        /// <summary><c>ForgejoRunner</c></summary>
        public const string ForgejoRunner = "ForgejoRunner";

        /// <summary><c>ModelServing</c></summary>
        public const string ModelServing = "ModelServing";

        /// <summary><c>ManagedPostgreSQL</c></summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary><c>HfKeyValueCache</c></summary>
        public const string HfKeyValueCache = "HfKeyValueCache";

        /// <summary><c>HfRabbitMq</c></summary>
        public const string HfRabbitMq = "HfRabbitMq";

        /// <summary><c>Kafka</c></summary>
        public const string Kafka = "Kafka";

        /// <summary><c>Trino</c></summary>
        public const string Trino = "Trino";

        /// <summary><c>Registry</c></summary>
        public const string Registry = "Registry";

        /// <summary><c>Platform</c></summary>
        public const string Platform = "Platform";

        /// <summary><c>Other</c></summary>
        public const string Other = "Other";
    }

    static WorkloadKind IStringEnum<WorkloadKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WorkloadKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

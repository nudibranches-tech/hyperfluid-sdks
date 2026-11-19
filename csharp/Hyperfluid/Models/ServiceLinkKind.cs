// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kind of a service participating in a link. Constrained to the kinds the
/// ServiceLink controller knows how to resolve into a pod selector + port.
/// </summary>
/// <remarks>
/// Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane
/// are deliberately NOT link kinds: both are effectively always-reachable
/// (object storage is internet-exposed; the platform is a hard runtime
/// dependency), so their egress lives unconditionally in every workload's
/// baseline policy rather than being declared per-link (ADR-0021 §6–§7).
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ServiceLinkKind>))]
public readonly partial record struct ServiceLinkKind(string Value) : IStringEnum<ServiceLinkKind>
{
    /// <summary><c>Airflow</c></summary>
    public static ServiceLinkKind Airflow { get; } = new("Airflow");

    /// <summary><c>ContainerApp</c></summary>
    public static ServiceLinkKind ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>HfKeyValueCache</c></summary>
    public static ServiceLinkKind HfKeyValueCache { get; } = new("HfKeyValueCache");

    /// <summary><c>HfRabbitMq</c></summary>
    public static ServiceLinkKind HfRabbitMq { get; } = new("HfRabbitMq");

    /// <summary><c>ManagedPostgreSQL</c></summary>
    public static ServiceLinkKind ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary><c>Trino</c></summary>
    public static ServiceLinkKind Trino { get; } = new("Trino");

    /// <summary><c>Kafka</c></summary>
    public static ServiceLinkKind Kafka { get; } = new("Kafka");

    /// <summary><c>Pipeline</c></summary>
    public static ServiceLinkKind Pipeline { get; } = new("Pipeline");

    /// <summary><c>HfVirtualMachine</c></summary>
    public static ServiceLinkKind HfVirtualMachine { get; } = new("HfVirtualMachine");

    /// <summary><c>DevWorkstation</c></summary>
    public static ServiceLinkKind DevWorkstation { get; } = new("DevWorkstation");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Airflow"
                or "ContainerApp"
                or "HfKeyValueCache"
                or "HfRabbitMq"
                or "ManagedPostgreSQL"
                or "Trino"
                or "Kafka"
                or "Pipeline"
                or "HfVirtualMachine"
                or "DevWorkstation";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Airflow</c></summary>
        public const string Airflow = "Airflow";

        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>HfKeyValueCache</c></summary>
        public const string HfKeyValueCache = "HfKeyValueCache";

        /// <summary><c>HfRabbitMq</c></summary>
        public const string HfRabbitMq = "HfRabbitMq";

        /// <summary><c>ManagedPostgreSQL</c></summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary><c>Trino</c></summary>
        public const string Trino = "Trino";

        /// <summary><c>Kafka</c></summary>
        public const string Kafka = "Kafka";

        /// <summary><c>Pipeline</c></summary>
        public const string Pipeline = "Pipeline";

        /// <summary><c>HfVirtualMachine</c></summary>
        public const string HfVirtualMachine = "HfVirtualMachine";

        /// <summary><c>DevWorkstation</c></summary>
        public const string DevWorkstation = "DevWorkstation";
    }

    static ServiceLinkKind IStringEnum<ServiceLinkKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ServiceLinkKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

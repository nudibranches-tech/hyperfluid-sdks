// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kind of a service participating in a link.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ServiceLinkKind>))]
public readonly partial record struct ServiceLinkKind(string Value) : IStringEnum<ServiceLinkKind>
{
    /// <summary>
    /// An Airflow environment's task and selected component pods — **consumer
    /// only**.
    /// </summary>
    public static ServiceLinkKind Airflow { get; } = new("Airflow");

    /// <summary>
    /// A CaaS workload — consumer or target (target port comes from the
    /// target ContainerApp's <c>spec.network.port</c>).
    /// </summary>
    public static ServiceLinkKind ContainerApp { get; } = new("ContainerApp");

    /// <summary>
    /// A managed Valkey/Redis cache (<c>:6379</c>).
    /// </summary>
    public static ServiceLinkKind HfKeyValueCache { get; } = new("HfKeyValueCache");

    /// <summary>
    /// A managed RabbitMQ broker (<c>:5672</c>, AMQP).
    /// </summary>
    public static ServiceLinkKind HfRabbitMq { get; } = new("HfRabbitMq");

    /// <summary>
    /// A managed PostgreSQL database (<c>:5432</c>).
    /// </summary>
    public static ServiceLinkKind ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary>
    /// A Trino coordinator for a named DataDock instance (<c>:8443</c>, HTTPS).
    /// </summary>
    public static ServiceLinkKind Trino { get; } = new("Trino");

    /// <summary>
    /// A managed Kafka cluster, by the name of its KafkaHFService (<c>:9092</c>, the in-cluster
    /// plaintext listener).
    /// </summary>
    public static ServiceLinkKind Kafka { get; } = new("Kafka");

    /// <summary>
    /// A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
    /// ModelServing, object storage, …); nothing ever connects to a pipeline over the network, so
    /// it can never be a link target. A link naming <c>Pipeline</c> as its target is refused.
    /// </summary>
    public static ServiceLinkKind Pipeline { get; } = new("Pipeline");

    /// <summary>
    /// A virtual machine (<c>HfVirtualMachine</c>), consumer or target. As a target it opens only the
    /// ports the VM declares in <c>spec.network.ports</c>, named by <c>targetPortNames</c> or <c>targetPorts</c>;
    /// the link never opens a port the VM does not currently declare.
    /// </summary>
    public static ServiceLinkKind HfVirtualMachine { get; } = new("HfVirtualMachine");

    /// <summary>
    /// A personal dev workstation — **consumer only**. Nothing ever connects
    /// into a workstation over the network, so a link naming one as its target is refused.
    /// </summary>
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
        /// <summary>
        /// An Airflow environment's task and selected component pods — **consumer
        /// only**.
        /// </summary>
        public const string Airflow = "Airflow";

        /// <summary>
        /// A CaaS workload — consumer or target (target port comes from the
        /// target ContainerApp's <c>spec.network.port</c>).
        /// </summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary>
        /// A managed Valkey/Redis cache (<c>:6379</c>).
        /// </summary>
        public const string HfKeyValueCache = "HfKeyValueCache";

        /// <summary>
        /// A managed RabbitMQ broker (<c>:5672</c>, AMQP).
        /// </summary>
        public const string HfRabbitMq = "HfRabbitMq";

        /// <summary>
        /// A managed PostgreSQL database (<c>:5432</c>).
        /// </summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary>
        /// A Trino coordinator for a named DataDock instance (<c>:8443</c>, HTTPS).
        /// </summary>
        public const string Trino = "Trino";

        /// <summary>
        /// A managed Kafka cluster, by the name of its KafkaHFService (<c>:9092</c>, the in-cluster
        /// plaintext listener).
        /// </summary>
        public const string Kafka = "Kafka";

        /// <summary>
        /// A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
        /// ModelServing, object storage, …); nothing ever connects to a pipeline over the network, so
        /// it can never be a link target. A link naming <c>Pipeline</c> as its target is refused.
        /// </summary>
        public const string Pipeline = "Pipeline";

        /// <summary>
        /// A virtual machine (<c>HfVirtualMachine</c>), consumer or target. As a target it opens only the
        /// ports the VM declares in <c>spec.network.ports</c>, named by <c>targetPortNames</c> or <c>targetPorts</c>;
        /// the link never opens a port the VM does not currently declare.
        /// </summary>
        public const string HfVirtualMachine = "HfVirtualMachine";

        /// <summary>
        /// A personal dev workstation — **consumer only**. Nothing ever connects
        /// into a workstation over the network, so a link naming one as its target is refused.
        /// </summary>
        public const string DevWorkstation = "DevWorkstation";
    }

    static ServiceLinkKind IStringEnum<ServiceLinkKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ServiceLinkKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The service kinds an environment may be granted egress to — exactly the
/// kinds the ServiceLink controller's <c>pod_selector_labels</c> can resolve into a
/// pod selector + port (<c>Pipeline</c> is deliberately absent: nothing connects
/// *to* a pipeline). Serialised PascalCase like <c>ServiceLinkKind</c> so the
/// operator maps 1:1.
/// </summary>
/// <remarks>
/// <c>Trino</c> is the door a managed Trino connection needs. It is not the
/// governed-SQL path from DAG code — that one goes through Bifrost and is part
/// of the task-egress baseline, which is why this kind used to be absent —
/// but a connection that hands <c>TrinoHook</c> a coordinator address needs the
/// coordinator reachable, and a connection implies its own link so the path
/// opens with the connection and closes when it is withdrawn.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AirflowLinkKind>))]
public readonly partial record struct AirflowLinkKind(string Value) : IStringEnum<AirflowLinkKind>
{
    /// <summary><c>ManagedPostgreSQL</c></summary>
    public static AirflowLinkKind ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary><c>ContainerApp</c></summary>
    public static AirflowLinkKind ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>Kafka</c></summary>
    public static AirflowLinkKind Kafka { get; } = new("Kafka");

    /// <summary><c>HfKeyValueCache</c></summary>
    public static AirflowLinkKind HfKeyValueCache { get; } = new("HfKeyValueCache");

    /// <summary><c>Trino</c></summary>
    public static AirflowLinkKind Trino { get; } = new("Trino");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ManagedPostgreSQL" or "ContainerApp" or "Kafka" or "HfKeyValueCache" or "Trino";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ManagedPostgreSQL</c></summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>Kafka</c></summary>
        public const string Kafka = "Kafka";

        /// <summary><c>HfKeyValueCache</c></summary>
        public const string HfKeyValueCache = "HfKeyValueCache";

        /// <summary><c>Trino</c></summary>
        public const string Trino = "Trino";
    }

    static AirflowLinkKind IStringEnum<AirflowLinkKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AirflowLinkKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The service kinds an environment may be granted egress to.
/// </summary>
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

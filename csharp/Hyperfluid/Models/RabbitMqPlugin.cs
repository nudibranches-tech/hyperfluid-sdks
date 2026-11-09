// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Optional RabbitMQ plugins a user can opt into. The management, Prometheus
/// and Kubernetes peer-discovery plugins are always on and are not listed here.
/// This is an allowlist: anything else could break the cluster or escape the
/// tenant.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RabbitMqPlugin>))]
public readonly partial record struct RabbitMqPlugin(string Value) : IStringEnum<RabbitMqPlugin>
{
    /// <summary><c>stream</c></summary>
    public static RabbitMqPlugin Stream { get; } = new("stream");

    /// <summary><c>shovel</c></summary>
    public static RabbitMqPlugin Shovel { get; } = new("shovel");

    /// <summary><c>federation</c></summary>
    public static RabbitMqPlugin Federation { get; } = new("federation");

    /// <summary><c>mqtt</c></summary>
    public static RabbitMqPlugin Mqtt { get; } = new("mqtt");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "stream" or "shovel" or "federation" or "mqtt";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>stream</c></summary>
        public const string Stream = "stream";

        /// <summary><c>shovel</c></summary>
        public const string Shovel = "shovel";

        /// <summary><c>federation</c></summary>
        public const string Federation = "federation";

        /// <summary><c>mqtt</c></summary>
        public const string Mqtt = "mqtt";
    }

    static RabbitMqPlugin IStringEnum<RabbitMqPlugin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RabbitMqPlugin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

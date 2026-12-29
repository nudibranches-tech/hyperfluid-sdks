// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which external listener the platform currently renders for the cluster.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaExternalListenerDto>))]
public readonly partial record struct KafkaExternalListenerDto(string Value) : IStringEnum<KafkaExternalListenerDto>
{
    /// <summary><c>none</c></summary>
    public static KafkaExternalListenerDto None { get; } = new("none");

    /// <summary><c>legacy_node_port</c></summary>
    public static KafkaExternalListenerDto LegacyNodePort { get; } = new("legacy_node_port");

    /// <summary><c>gateway</c></summary>
    public static KafkaExternalListenerDto Gateway { get; } = new("gateway");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "legacy_node_port" or "gateway";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>legacy_node_port</c></summary>
        public const string LegacyNodePort = "legacy_node_port";

        /// <summary><c>gateway</c></summary>
        public const string Gateway = "gateway";
    }

    static KafkaExternalListenerDto IStringEnum<KafkaExternalListenerDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaExternalListenerDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

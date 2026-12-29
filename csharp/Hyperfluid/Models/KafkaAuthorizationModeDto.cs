// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How clients are authorized on the cluster. <c>grants</c> is one-way: a cluster never goes back to
/// <c>legacy</c> (409 <c>KAFKA_AUTHORIZATION_DOWNGRADE</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaAuthorizationModeDto>))]
public readonly partial record struct KafkaAuthorizationModeDto(string Value) : IStringEnum<KafkaAuthorizationModeDto>
{
    /// <summary><c>legacy</c></summary>
    public static KafkaAuthorizationModeDto Legacy { get; } = new("legacy");

    /// <summary><c>grants</c></summary>
    public static KafkaAuthorizationModeDto Grants { get; } = new("grants");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "legacy" or "grants";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>legacy</c></summary>
        public const string Legacy = "legacy";

        /// <summary><c>grants</c></summary>
        public const string Grants = "grants";
    }

    static KafkaAuthorizationModeDto IStringEnum<KafkaAuthorizationModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaAuthorizationModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

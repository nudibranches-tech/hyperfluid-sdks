// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaExternalAccessModeDto>))]
public readonly partial record struct KafkaExternalAccessModeDto(string Value) : IStringEnum<KafkaExternalAccessModeDto>
{
    /// <summary><c>disabled</c></summary>
    public static KafkaExternalAccessModeDto Disabled { get; } = new("disabled");

    /// <summary><c>gateway</c></summary>
    public static KafkaExternalAccessModeDto Gateway { get; } = new("gateway");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "disabled" or "gateway";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";

        /// <summary><c>gateway</c></summary>
        public const string Gateway = "gateway";
    }

    static KafkaExternalAccessModeDto IStringEnum<KafkaExternalAccessModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaExternalAccessModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

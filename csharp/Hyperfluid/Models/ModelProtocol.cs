// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The wire protocol a serving actually speaks.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelProtocol>))]
public readonly partial record struct ModelProtocol(string Value) : IStringEnum<ModelProtocol>
{
    /// <summary><c>openai</c></summary>
    public static ModelProtocol Openai { get; } = new("openai");

    /// <summary><c>kserve-v2</c></summary>
    public static ModelProtocol KserveV2 { get; } = new("kserve-v2");

    /// <summary><c>unknown</c></summary>
    public static ModelProtocol Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "openai" or "kserve-v2" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>openai</c></summary>
        public const string Openai = "openai";

        /// <summary><c>kserve-v2</c></summary>
        public const string KserveV2 = "kserve-v2";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ModelProtocol IStringEnum<ModelProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

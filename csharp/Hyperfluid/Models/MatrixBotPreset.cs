// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The Matrix account kind: which homeserver rules apply to the bot.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixBotPreset>))]
public readonly partial record struct MatrixBotPreset(string Value) : IStringEnum<MatrixBotPreset>
{
    /// <summary><c>tchap</c></summary>
    public static MatrixBotPreset Tchap { get; } = new("tchap");

    /// <summary><c>generic</c></summary>
    public static MatrixBotPreset Generic { get; } = new("generic");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "tchap" or "generic";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>tchap</c></summary>
        public const string Tchap = "tchap";

        /// <summary><c>generic</c></summary>
        public const string Generic = "generic";
    }

    static MatrixBotPreset IStringEnum<MatrixBotPreset>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixBotPreset(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

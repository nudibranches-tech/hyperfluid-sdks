// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where what is missing gets fixed, for the person who may.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReadinessFix>))]
public readonly partial record struct ReadinessFix(string Value) : IStringEnum<ReadinessFix>
{
    /// <summary><c>settings</c></summary>
    public static ReadinessFix Settings { get; } = new("settings");

    /// <summary><c>source_control</c></summary>
    public static ReadinessFix SourceControl { get; } = new("source_control");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "settings" or "source_control";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>settings</c></summary>
        public const string Settings = "settings";

        /// <summary><c>source_control</c></summary>
        public const string SourceControl = "source_control";
    }

    static ReadinessFix IStringEnum<ReadinessFix>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReadinessFix(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

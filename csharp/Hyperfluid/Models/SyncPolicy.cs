// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a check rolls a changed entry out on its own (Argo CD's automated
/// vs manual sync). Absent means <c>auto</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SyncPolicy>))]
public readonly partial record struct SyncPolicy(string Value) : IStringEnum<SyncPolicy>
{
    /// <summary><c>auto</c></summary>
    public static SyncPolicy Auto { get; } = new("auto");

    /// <summary><c>manual</c></summary>
    public static SyncPolicy Manual { get; } = new("manual");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "auto" or "manual";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>auto</c></summary>
        public const string Auto = "auto";

        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";
    }

    static SyncPolicy IStringEnum<SyncPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SyncPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

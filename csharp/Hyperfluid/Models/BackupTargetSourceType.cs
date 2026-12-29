// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a backup target writes, as its creation named it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BackupTargetSourceType>))]
public readonly partial record struct BackupTargetSourceType(string Value) : IStringEnum<BackupTargetSourceType>
{
    /// <summary><c>internal</c></summary>
    public static BackupTargetSourceType Internal { get; } = new("internal");

    /// <summary><c>external</c></summary>
    public static BackupTargetSourceType External { get; } = new("external");

    /// <summary><c>platform</c></summary>
    public static BackupTargetSourceType Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "internal" or "external" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>internal</c></summary>
        public const string Internal = "internal";

        /// <summary><c>external</c></summary>
        public const string External = "external";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static BackupTargetSourceType IStringEnum<BackupTargetSourceType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BackupTargetSourceType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

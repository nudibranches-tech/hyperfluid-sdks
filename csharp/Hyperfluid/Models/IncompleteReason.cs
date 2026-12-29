// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IncompleteReason>))]
public readonly partial record struct IncompleteReason(string Value) : IStringEnum<IncompleteReason>
{
    /// <summary><c>outdated</c></summary>
    public static IncompleteReason Outdated { get; } = new("outdated");

    /// <summary><c>last_scan_failed</c></summary>
    public static IncompleteReason LastScanFailed { get; } = new("last_scan_failed");

    /// <summary><c>truncated</c></summary>
    public static IncompleteReason Truncated { get; } = new("truncated");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "outdated" or "last_scan_failed" or "truncated";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>outdated</c></summary>
        public const string Outdated = "outdated";

        /// <summary><c>last_scan_failed</c></summary>
        public const string LastScanFailed = "last_scan_failed";

        /// <summary><c>truncated</c></summary>
        public const string Truncated = "truncated";
    }

    static IncompleteReason IStringEnum<IncompleteReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IncompleteReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

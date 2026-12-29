// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NotScannedReason>))]
public readonly partial record struct NotScannedReason(string Value) : IStringEnum<NotScannedReason>
{
    /// <summary><c>image_not_pulled</c></summary>
    public static NotScannedReason ImageNotPulled { get; } = new("image_not_pulled");

    /// <summary><c>never_scanned</c></summary>
    public static NotScannedReason NeverScanned { get; } = new("never_scanned");

    /// <summary><c>scan_pending</c></summary>
    public static NotScannedReason ScanPending { get; } = new("scan_pending");

    /// <summary><c>scan_failed</c></summary>
    public static NotScannedReason ScanFailed { get; } = new("scan_failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "image_not_pulled" or "never_scanned" or "scan_pending" or "scan_failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>image_not_pulled</c></summary>
        public const string ImageNotPulled = "image_not_pulled";

        /// <summary><c>never_scanned</c></summary>
        public const string NeverScanned = "never_scanned";

        /// <summary><c>scan_pending</c></summary>
        public const string ScanPending = "scan_pending";

        /// <summary><c>scan_failed</c></summary>
        public const string ScanFailed = "scan_failed";
    }

    static NotScannedReason IStringEnum<NotScannedReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NotScannedReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

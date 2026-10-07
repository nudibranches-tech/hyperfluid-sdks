// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The lifecycle of a scanned digest as the UI should read it — derived, not
/// stored (see [<c>crate::hf_console::domain::workload_security::risk::scan_state</c>]).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScanState>))]
public readonly partial record struct ScanState(string Value) : IStringEnum<ScanState>
{
    /// <summary><c>never_scanned</c></summary>
    public static ScanState NeverScanned { get; } = new("never_scanned");

    /// <summary><c>queued</c></summary>
    public static ScanState Queued { get; } = new("queued");

    /// <summary><c>scanning</c></summary>
    public static ScanState Scanning { get; } = new("scanning");

    /// <summary><c>fresh</c></summary>
    public static ScanState Fresh { get; } = new("fresh");

    /// <summary><c>stale</c></summary>
    public static ScanState Stale { get; } = new("stale");

    /// <summary><c>failed</c></summary>
    public static ScanState Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "never_scanned" or "queued" or "scanning" or "fresh" or "stale" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>never_scanned</c></summary>
        public const string NeverScanned = "never_scanned";

        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>scanning</c></summary>
        public const string Scanning = "scanning";

        /// <summary><c>fresh</c></summary>
        public const string Fresh = "fresh";

        /// <summary><c>stale</c></summary>
        public const string Stale = "stale";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static ScanState IStringEnum<ScanState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScanState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

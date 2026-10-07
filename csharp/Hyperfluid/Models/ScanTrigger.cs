// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What requested a scan (DB <c>registry_scan_trigger</c> ENUM). Mirrors the
/// <c>ScanTrigger</c> carried on the <c>RegistryScan</c> CRD (<c>hf_lib_domain_core</c>); kept
/// as a separate console-DB enum so the domain crate takes no console dep.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScanTrigger>))]
public readonly partial record struct ScanTrigger(string Value) : IStringEnum<ScanTrigger>
{
    /// <summary><c>push</c></summary>
    public static ScanTrigger Push { get; } = new("push");

    /// <summary><c>scheduled</c></summary>
    public static ScanTrigger Scheduled { get; } = new("scheduled");

    /// <summary><c>manual</c></summary>
    public static ScanTrigger Manual { get; } = new("manual");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "push" or "scheduled" or "manual";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>push</c></summary>
        public const string Push = "push";

        /// <summary><c>scheduled</c></summary>
        public const string Scheduled = "scheduled";

        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";
    }

    static ScanTrigger IStringEnum<ScanTrigger>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScanTrigger(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

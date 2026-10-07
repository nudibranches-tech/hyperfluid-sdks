// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Severity shapes the UI's visual treatment: <c>danger</c> is red (Argo/Flux
/// resurrection), <c>warning</c> is amber (pipeline resurrection, cascading
/// drops), <c>info</c> is blue (child counts, row estimates).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WarningSeverity>))]
public readonly partial record struct WarningSeverity(string Value) : IStringEnum<WarningSeverity>
{
    /// <summary><c>info</c></summary>
    public static WarningSeverity Info { get; } = new("info");

    /// <summary><c>warning</c></summary>
    public static WarningSeverity Warning { get; } = new("warning");

    /// <summary><c>danger</c></summary>
    public static WarningSeverity Danger { get; } = new("danger");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "info" or "warning" or "danger";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>info</c></summary>
        public const string Info = "info";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>danger</c></summary>
        public const string Danger = "danger";
    }

    static WarningSeverity IStringEnum<WarningSeverity>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WarningSeverity(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

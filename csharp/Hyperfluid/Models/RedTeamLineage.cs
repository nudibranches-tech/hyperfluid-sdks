// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Decided at admission and stored (D9).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamLineage>))]
public readonly partial record struct RedTeamLineage(string Value) : IStringEnum<RedTeamLineage>
{
    /// <summary><c>tracked</c></summary>
    public static RedTeamLineage Tracked { get; } = new("tracked");

    /// <summary><c>ad_hoc</c></summary>
    public static RedTeamLineage AdHoc { get; } = new("ad_hoc");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "tracked" or "ad_hoc";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>tracked</c></summary>
        public const string Tracked = "tracked";

        /// <summary><c>ad_hoc</c></summary>
        public const string AdHoc = "ad_hoc";
    }

    static RedTeamLineage IStringEnum<RedTeamLineage>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamLineage(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

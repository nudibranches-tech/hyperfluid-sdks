// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The run profile a requester chooses (<c>quick</c>, <c>standard</c>, <c>deep</c>). Also
/// <c>RedTeamRun.spec.profile</c> ([<c>super::crd</c>]), hence <c>JsonSchema</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamProfile>))]
public readonly partial record struct RedTeamProfile(string Value) : IStringEnum<RedTeamProfile>
{
    /// <summary><c>quick</c></summary>
    public static RedTeamProfile Quick { get; } = new("quick");

    /// <summary><c>standard</c></summary>
    public static RedTeamProfile Standard { get; } = new("standard");

    /// <summary><c>deep</c></summary>
    public static RedTeamProfile Deep { get; } = new("deep");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "quick" or "standard" or "deep";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>quick</c></summary>
        public const string Quick = "quick";

        /// <summary><c>standard</c></summary>
        public const string Standard = "standard";

        /// <summary><c>deep</c></summary>
        public const string Deep = "deep";
    }

    static RedTeamProfile IStringEnum<RedTeamProfile>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamProfile(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

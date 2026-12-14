// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A role a person holds on a product.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PersonRole>))]
public readonly partial record struct PersonRole(string Value) : IStringEnum<PersonRole>
{
    /// <summary><c>owner_team</c></summary>
    public static PersonRole OwnerTeam { get; } = new("owner_team");

    /// <summary><c>technical_team</c></summary>
    public static PersonRole TechnicalTeam { get; } = new("technical_team");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "owner_team" or "technical_team";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>owner_team</c></summary>
        public const string OwnerTeam = "owner_team";

        /// <summary><c>technical_team</c></summary>
        public const string TechnicalTeam = "technical_team";
    }

    static PersonRole IStringEnum<PersonRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PersonRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Medallion architecture tiers for data lake house governance
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MedallionTier>))]
public readonly partial record struct MedallionTier(string Value) : IStringEnum<MedallionTier>
{
    /// <summary><c>bronze</c></summary>
    public static MedallionTier Bronze { get; } = new("bronze");

    /// <summary><c>silver</c></summary>
    public static MedallionTier Silver { get; } = new("silver");

    /// <summary><c>gold</c></summary>
    public static MedallionTier Gold { get; } = new("gold");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "bronze" or "silver" or "gold";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>bronze</c></summary>
        public const string Bronze = "bronze";

        /// <summary><c>silver</c></summary>
        public const string Silver = "silver";

        /// <summary><c>gold</c></summary>
        public const string Gold = "gold";
    }

    static MedallionTier IStringEnum<MedallionTier>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MedallionTier(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

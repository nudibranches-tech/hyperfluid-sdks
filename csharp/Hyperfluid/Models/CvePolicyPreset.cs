// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Published as <c>CvePolicyPreset</c>: the dev-workstation agent permissions
/// already own the <c>PolicyPreset</c> schema name in the external document.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CvePolicyPreset>))]
public readonly partial record struct CvePolicyPreset(string Value) : IStringEnum<CvePolicyPreset>
{
    /// <summary><c>observer</c></summary>
    public static CvePolicyPreset Observer { get; } = new("observer");

    /// <summary><c>standard</c></summary>
    public static CvePolicyPreset Standard { get; } = new("standard");

    /// <summary><c>strict</c></summary>
    public static CvePolicyPreset Strict { get; } = new("strict");

    /// <summary><c>sovereign</c></summary>
    public static CvePolicyPreset Sovereign { get; } = new("sovereign");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "observer" or "standard" or "strict" or "sovereign";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>observer</c></summary>
        public const string Observer = "observer";

        /// <summary><c>standard</c></summary>
        public const string Standard = "standard";

        /// <summary><c>strict</c></summary>
        public const string Strict = "strict";

        /// <summary><c>sovereign</c></summary>
        public const string Sovereign = "sovereign";
    }

    static CvePolicyPreset IStringEnum<CvePolicyPreset>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CvePolicyPreset(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

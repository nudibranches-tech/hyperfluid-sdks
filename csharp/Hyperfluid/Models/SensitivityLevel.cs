// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sensitivity level for data classification
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SensitivityLevel>))]
public readonly partial record struct SensitivityLevel(string Value) : IStringEnum<SensitivityLevel>
{
    /// <summary><c>public</c></summary>
    public static SensitivityLevel Public { get; } = new("public");

    /// <summary><c>internal</c></summary>
    public static SensitivityLevel Internal { get; } = new("internal");

    /// <summary><c>confidential</c></summary>
    public static SensitivityLevel Confidential { get; } = new("confidential");

    /// <summary><c>restricted</c></summary>
    public static SensitivityLevel Restricted { get; } = new("restricted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "public" or "internal" or "confidential" or "restricted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>public</c></summary>
        public const string Public = "public";

        /// <summary><c>internal</c></summary>
        public const string Internal = "internal";

        /// <summary><c>confidential</c></summary>
        public const string Confidential = "confidential";

        /// <summary><c>restricted</c></summary>
        public const string Restricted = "restricted";
    }

    static SensitivityLevel IStringEnum<SensitivityLevel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SensitivityLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

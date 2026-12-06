// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who is the reason a limit has its value: what the platform sells (the plan,
/// or a cap its operators set) or what the organization chose for itself.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LimitSource>))]
public readonly partial record struct LimitSource(string Value) : IStringEnum<LimitSource>
{
    /// <summary><c>contract</c></summary>
    public static LimitSource Contract { get; } = new("contract");

    /// <summary><c>organization</c></summary>
    public static LimitSource Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "contract" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>contract</c></summary>
        public const string Contract = "contract";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static LimitSource IStringEnum<LimitSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LimitSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

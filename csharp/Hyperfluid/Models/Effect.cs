// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a grant confers or withdraws access. Deny is evaluated with strict
/// precedence: any matching deny overrides every allow (see the Rego).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Effect>))]
public readonly partial record struct Effect(string Value) : IStringEnum<Effect>
{
    /// <summary><c>allow</c></summary>
    public static Effect Allow { get; } = new("allow");

    /// <summary><c>deny</c></summary>
    public static Effect Deny { get; } = new("deny");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "allow" or "deny";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allow</c></summary>
        public const string Allow = "allow";

        /// <summary><c>deny</c></summary>
        public const string Deny = "deny";
    }

    static Effect IStringEnum<Effect>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Effect(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

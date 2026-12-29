// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>Off</c> restricts nothing; <c>Audit</c> blocks nothing and reports what would be
/// dropped; <c>Enforced</c> closes everything outside the cluster except resolved rules.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressMode>))]
public readonly partial record struct EgressMode(string Value) : IStringEnum<EgressMode>
{
    /// <summary><c>Off</c></summary>
    public static EgressMode Off { get; } = new("Off");

    /// <summary><c>Audit</c></summary>
    public static EgressMode Audit { get; } = new("Audit");

    /// <summary><c>Enforced</c></summary>
    public static EgressMode Enforced { get; } = new("Enforced");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Off" or "Audit" or "Enforced";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Off</c></summary>
        public const string Off = "Off";

        /// <summary><c>Audit</c></summary>
        public const string Audit = "Audit";

        /// <summary><c>Enforced</c></summary>
        public const string Enforced = "Enforced";
    }

    static EgressMode IStringEnum<EgressMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

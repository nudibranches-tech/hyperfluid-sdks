// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PolicyMode>))]
public readonly partial record struct PolicyMode(string Value) : IStringEnum<PolicyMode>
{
    /// <summary><c>audit</c></summary>
    public static PolicyMode Audit { get; } = new("audit");

    /// <summary><c>warn</c></summary>
    public static PolicyMode Warn { get; } = new("warn");

    /// <summary><c>enforce</c></summary>
    public static PolicyMode Enforce { get; } = new("enforce");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "audit" or "warn" or "enforce";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>audit</c></summary>
        public const string Audit = "audit";

        /// <summary><c>warn</c></summary>
        public const string Warn = "warn";

        /// <summary><c>enforce</c></summary>
        public const string Enforce = "enforce";
    }

    static PolicyMode IStringEnum<PolicyMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PolicyMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

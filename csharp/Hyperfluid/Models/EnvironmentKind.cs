// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EnvironmentKind>))]
public readonly partial record struct EnvironmentKind(string Value) : IStringEnum<EnvironmentKind>
{
    /// <summary><c>staging</c></summary>
    public static EnvironmentKind Staging { get; } = new("staging");

    /// <summary><c>production</c></summary>
    public static EnvironmentKind Production { get; } = new("production");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "staging" or "production";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>staging</c></summary>
        public const string Staging = "staging";

        /// <summary><c>production</c></summary>
        public const string Production = "production";
    }

    static EnvironmentKind IStringEnum<EnvironmentKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EnvironmentKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

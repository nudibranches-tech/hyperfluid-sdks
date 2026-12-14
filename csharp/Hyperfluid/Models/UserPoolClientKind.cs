// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UserPoolClientKind>))]
public readonly partial record struct UserPoolClientKind(string Value) : IStringEnum<UserPoolClientKind>
{
    /// <summary><c>Confidential</c></summary>
    public static UserPoolClientKind Confidential { get; } = new("Confidential");

    /// <summary><c>Public</c></summary>
    public static UserPoolClientKind Public { get; } = new("Public");

    /// <summary><c>Machine</c></summary>
    public static UserPoolClientKind Machine { get; } = new("Machine");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Confidential" or "Public" or "Machine";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Confidential</c></summary>
        public const string Confidential = "Confidential";

        /// <summary><c>Public</c></summary>
        public const string Public = "Public";

        /// <summary><c>Machine</c></summary>
        public const string Machine = "Machine";
    }

    static UserPoolClientKind IStringEnum<UserPoolClientKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UserPoolClientKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

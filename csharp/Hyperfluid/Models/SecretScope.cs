// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Visibility scope of a secret. Immutable after creation.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretScope>))]
public readonly partial record struct SecretScope(string Value) : IStringEnum<SecretScope>
{
    /// <summary><c>organization</c></summary>
    public static SecretScope Organization { get; } = new("organization");

    /// <summary><c>user</c></summary>
    public static SecretScope User { get; } = new("user");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organization" or "user";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>user</c></summary>
        public const string User = "user";
    }

    static SecretScope IStringEnum<SecretScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

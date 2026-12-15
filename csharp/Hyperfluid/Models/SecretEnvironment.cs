// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which place's value of a <c>secret</c> resource a person sets: Staging's, Production's, or the one
/// every Preview of the product shares.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretEnvironment>))]
public readonly partial record struct SecretEnvironment(string Value) : IStringEnum<SecretEnvironment>
{
    /// <summary><c>staging</c></summary>
    public static SecretEnvironment Staging { get; } = new("staging");

    /// <summary><c>production</c></summary>
    public static SecretEnvironment Production { get; } = new("production");

    /// <summary><c>preview</c></summary>
    public static SecretEnvironment Preview { get; } = new("preview");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "staging" or "production" or "preview";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>staging</c></summary>
        public const string Staging = "staging";

        /// <summary><c>production</c></summary>
        public const string Production = "production";

        /// <summary><c>preview</c></summary>
        public const string Preview = "preview";
    }

    static SecretEnvironment IStringEnum<SecretEnvironment>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretEnvironment(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

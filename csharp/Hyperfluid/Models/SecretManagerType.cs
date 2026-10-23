// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Type of secret manager backend.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretManagerType>))]
public readonly partial record struct SecretManagerType(string Value) : IStringEnum<SecretManagerType>
{
    /// <summary><c>controlplane</c></summary>
    public static SecretManagerType Controlplane { get; } = new("controlplane");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "controlplane";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>controlplane</c></summary>
        public const string Controlplane = "controlplane";
    }

    static SecretManagerType IStringEnum<SecretManagerType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretManagerType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

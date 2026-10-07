// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressDestinationKindDto>))]
public readonly partial record struct EgressDestinationKindDto(string Value) : IStringEnum<EgressDestinationKindDto>
{
    /// <summary><c>fqdn</c></summary>
    public static EgressDestinationKindDto Fqdn { get; } = new("fqdn");

    /// <summary><c>pod</c></summary>
    public static EgressDestinationKindDto Pod { get; } = new("pod");

    /// <summary><c>identity</c></summary>
    public static EgressDestinationKindDto Identity { get; } = new("identity");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "fqdn" or "pod" or "identity";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>fqdn</c></summary>
        public const string Fqdn = "fqdn";

        /// <summary><c>pod</c></summary>
        public const string Pod = "pod";

        /// <summary><c>identity</c></summary>
        public const string Identity = "identity";
    }

    static EgressDestinationKindDto IStringEnum<EgressDestinationKindDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressDestinationKindDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

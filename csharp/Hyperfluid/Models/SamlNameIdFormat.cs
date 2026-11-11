// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SamlNameIdFormat>))]
public readonly partial record struct SamlNameIdFormat(string Value) : IStringEnum<SamlNameIdFormat>
{
    /// <summary><c>persistent</c></summary>
    public static SamlNameIdFormat Persistent { get; } = new("persistent");

    /// <summary><c>transient</c></summary>
    public static SamlNameIdFormat Transient { get; } = new("transient");

    /// <summary><c>emailAddress</c></summary>
    public static SamlNameIdFormat EmailAddress { get; } = new("emailAddress");

    /// <summary><c>unspecified</c></summary>
    public static SamlNameIdFormat Unspecified { get; } = new("unspecified");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "persistent" or "transient" or "emailAddress" or "unspecified";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>persistent</c></summary>
        public const string Persistent = "persistent";

        /// <summary><c>transient</c></summary>
        public const string Transient = "transient";

        /// <summary><c>emailAddress</c></summary>
        public const string EmailAddress = "emailAddress";

        /// <summary><c>unspecified</c></summary>
        public const string Unspecified = "unspecified";
    }

    static SamlNameIdFormat IStringEnum<SamlNameIdFormat>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SamlNameIdFormat(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

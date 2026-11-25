// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DeclaredKind>))]
public readonly partial record struct DeclaredKind(string Value) : IStringEnum<DeclaredKind>
{
    /// <summary><c>service_link</c></summary>
    public static DeclaredKind ServiceLink { get; } = new("service_link");

    /// <summary><c>public_endpoint</c></summary>
    public static DeclaredKind PublicEndpoint { get; } = new("public_endpoint");

    /// <summary><c>internet_egress</c></summary>
    public static DeclaredKind InternetEgress { get; } = new("internet_egress");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "service_link" or "public_endpoint" or "internet_egress";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>service_link</c></summary>
        public const string ServiceLink = "service_link";

        /// <summary><c>public_endpoint</c></summary>
        public const string PublicEndpoint = "public_endpoint";

        /// <summary><c>internet_egress</c></summary>
        public const string InternetEgress = "internet_egress";
    }

    static DeclaredKind IStringEnum<DeclaredKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DeclaredKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

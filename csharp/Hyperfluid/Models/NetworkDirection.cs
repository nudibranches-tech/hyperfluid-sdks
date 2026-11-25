// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NetworkDirection>))]
public readonly partial record struct NetworkDirection(string Value) : IStringEnum<NetworkDirection>
{
    /// <summary><c>ingress</c></summary>
    public static NetworkDirection Ingress { get; } = new("ingress");

    /// <summary><c>egress</c></summary>
    public static NetworkDirection Egress { get; } = new("egress");

    /// <summary><c>internal</c></summary>
    public static NetworkDirection Internal { get; } = new("internal");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ingress" or "egress" or "internal";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ingress</c></summary>
        public const string Ingress = "ingress";

        /// <summary><c>egress</c></summary>
        public const string Egress = "egress";

        /// <summary><c>internal</c></summary>
        public const string Internal = "internal";
    }

    static NetworkDirection IStringEnum<NetworkDirection>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NetworkDirection(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

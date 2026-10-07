// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlowDirection>))]
public readonly partial record struct FlowDirection(string Value) : IStringEnum<FlowDirection>
{
    /// <summary><c>ingress</c></summary>
    public static FlowDirection Ingress { get; } = new("ingress");

    /// <summary><c>egress</c></summary>
    public static FlowDirection Egress { get; } = new("egress");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ingress" or "egress";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ingress</c></summary>
        public const string Ingress = "ingress";

        /// <summary><c>egress</c></summary>
        public const string Egress = "egress";
    }

    static FlowDirection IStringEnum<FlowDirection>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlowDirection(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

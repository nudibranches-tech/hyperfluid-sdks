// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The network situation a rule may require of the workload.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NetworkCondition>))]
public readonly partial record struct NetworkCondition(string Value) : IStringEnum<NetworkCondition>
{
    /// <summary><c>internet_ingress</c></summary>
    public static NetworkCondition InternetIngress { get; } = new("internet_ingress");

    /// <summary><c>internet_egress</c></summary>
    public static NetworkCondition InternetEgress { get; } = new("internet_egress");

    /// <summary><c>internet_any</c></summary>
    public static NetworkCondition InternetAny { get; } = new("internet_any");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "internet_ingress" or "internet_egress" or "internet_any";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>internet_ingress</c></summary>
        public const string InternetIngress = "internet_ingress";

        /// <summary><c>internet_egress</c></summary>
        public const string InternetEgress = "internet_egress";

        /// <summary><c>internet_any</c></summary>
        public const string InternetAny = "internet_any";
    }

    static NetworkCondition IStringEnum<NetworkCondition>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NetworkCondition(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

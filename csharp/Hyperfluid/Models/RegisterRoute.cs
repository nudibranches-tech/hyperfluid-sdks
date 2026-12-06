// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which side of the evidence an entry comes from.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RegisterRoute>))]
public readonly partial record struct RegisterRoute(string Value) : IStringEnum<RegisterRoute>
{
    /// <summary><c>request</c></summary>
    public static RegisterRoute Request { get; } = new("request");

    /// <summary><c>direct</c></summary>
    public static RegisterRoute Direct { get; } = new("direct");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "request" or "direct";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>request</c></summary>
        public const string Request = "request";

        /// <summary><c>direct</c></summary>
        public const string Direct = "direct";
    }

    static RegisterRoute IStringEnum<RegisterRoute>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RegisterRoute(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

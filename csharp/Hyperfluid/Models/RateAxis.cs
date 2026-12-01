// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the two rate axes of a key: requests per minute or tokens per
/// minute. A request for a higher limit names exactly one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RateAxis>))]
public readonly partial record struct RateAxis(string Value) : IStringEnum<RateAxis>
{
    /// <summary><c>rpm</c></summary>
    public static RateAxis Rpm { get; } = new("rpm");

    /// <summary><c>tpm</c></summary>
    public static RateAxis Tpm { get; } = new("tpm");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rpm" or "tpm";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rpm</c></summary>
        public const string Rpm = "rpm";

        /// <summary><c>tpm</c></summary>
        public const string Tpm = "tpm";
    }

    static RateAxis IStringEnum<RateAxis>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RateAxis(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

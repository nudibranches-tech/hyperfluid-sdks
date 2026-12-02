// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionDeliveryOutcome>))]
public readonly partial record struct HelmConversionDeliveryOutcome(string Value)
    : IStringEnum<HelmConversionDeliveryOutcome>
{
    /// <summary><c>opened</c></summary>
    public static HelmConversionDeliveryOutcome Opened { get; } = new("opened");

    /// <summary><c>existing</c></summary>
    public static HelmConversionDeliveryOutcome Existing { get; } = new("existing");

    /// <summary><c>skipped</c></summary>
    public static HelmConversionDeliveryOutcome Skipped { get; } = new("skipped");

    /// <summary><c>failed</c></summary>
    public static HelmConversionDeliveryOutcome Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "opened" or "existing" or "skipped" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>opened</c></summary>
        public const string Opened = "opened";

        /// <summary><c>existing</c></summary>
        public const string Existing = "existing";

        /// <summary><c>skipped</c></summary>
        public const string Skipped = "skipped";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static HelmConversionDeliveryOutcome IStringEnum<HelmConversionDeliveryOutcome>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionDeliveryOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

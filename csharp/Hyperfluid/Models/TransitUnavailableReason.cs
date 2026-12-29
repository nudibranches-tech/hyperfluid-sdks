// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an environment has no usable transit bucket.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TransitUnavailableReason>))]
public readonly partial record struct TransitUnavailableReason(string Value) : IStringEnum<TransitUnavailableReason>
{
    /// <summary><c>not_provisioned</c></summary>
    public static TransitUnavailableReason NotProvisioned { get; } = new("not_provisioned");

    /// <summary><c>not_ready</c></summary>
    public static TransitUnavailableReason NotReady { get; } = new("not_ready");

    /// <summary><c>other_zone</c></summary>
    public static TransitUnavailableReason OtherZone { get; } = new("other_zone");

    /// <summary><c>disabled</c></summary>
    public static TransitUnavailableReason Disabled { get; } = new("disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_provisioned" or "not_ready" or "other_zone" or "disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_provisioned</c></summary>
        public const string NotProvisioned = "not_provisioned";

        /// <summary><c>not_ready</c></summary>
        public const string NotReady = "not_ready";

        /// <summary><c>other_zone</c></summary>
        public const string OtherZone = "other_zone";

        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";
    }

    static TransitUnavailableReason IStringEnum<TransitUnavailableReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TransitUnavailableReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

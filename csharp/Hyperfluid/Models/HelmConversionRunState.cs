// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>helm_conversion_runs.status</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionRunState>))]
public readonly partial record struct HelmConversionRunState(string Value) : IStringEnum<HelmConversionRunState>
{
    /// <summary><c>pending</c></summary>
    public static HelmConversionRunState Pending { get; } = new("pending");

    /// <summary><c>running</c></summary>
    public static HelmConversionRunState Running { get; } = new("running");

    /// <summary><c>cancelling</c></summary>
    public static HelmConversionRunState Cancelling { get; } = new("cancelling");

    /// <summary><c>succeeded</c></summary>
    public static HelmConversionRunState Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static HelmConversionRunState Failed { get; } = new("failed");

    /// <summary><c>cancelled</c></summary>
    public static HelmConversionRunState Cancelled { get; } = new("cancelled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "running" or "cancelling" or "succeeded" or "failed" or "cancelled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>cancelling</c></summary>
        public const string Cancelling = "cancelling";

        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";
    }

    static HelmConversionRunState IStringEnum<HelmConversionRunState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionRunState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

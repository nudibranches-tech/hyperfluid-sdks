// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The state of a Build's capture.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CaptureStatus>))]
public readonly partial record struct CaptureStatus(string Value) : IStringEnum<CaptureStatus>
{
    /// <summary><c>requested</c></summary>
    public static CaptureStatus Requested { get; } = new("requested");

    /// <summary><c>captured</c></summary>
    public static CaptureStatus Captured { get; } = new("captured");

    /// <summary><c>failed</c></summary>
    public static CaptureStatus Failed { get; } = new("failed");

    /// <summary><c>skipped</c></summary>
    public static CaptureStatus Skipped { get; } = new("skipped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "requested" or "captured" or "failed" or "skipped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>requested</c></summary>
        public const string Requested = "requested";

        /// <summary><c>captured</c></summary>
        public const string Captured = "captured";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>skipped</c></summary>
        public const string Skipped = "skipped";
    }

    static CaptureStatus IStringEnum<CaptureStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CaptureStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How one screen-state at one width came out.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RenderStatus>))]
public readonly partial record struct RenderStatus(string Value) : IStringEnum<RenderStatus>
{
    /// <summary><c>captured</c></summary>
    public static RenderStatus Captured { get; } = new("captured");

    /// <summary><c>not_captured</c></summary>
    public static RenderStatus NotCaptured { get; } = new("not_captured");

    /// <summary><c>not_applicable</c></summary>
    public static RenderStatus NotApplicable { get; } = new("not_applicable");

    /// <summary><c>failed</c></summary>
    public static RenderStatus Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "captured" or "not_captured" or "not_applicable" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>captured</c></summary>
        public const string Captured = "captured";

        /// <summary><c>not_captured</c></summary>
        public const string NotCaptured = "not_captured";

        /// <summary><c>not_applicable</c></summary>
        public const string NotApplicable = "not_applicable";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static RenderStatus IStringEnum<RenderStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RenderStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

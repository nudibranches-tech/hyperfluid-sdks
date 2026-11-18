// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What one part of a logs answer holds (ADR-0064 §4.1).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PartStatus>))]
public readonly partial record struct PartStatus(string Value) : IStringEnum<PartStatus>
{
    /// <summary><c>ok</c></summary>
    public static PartStatus Ok { get; } = new("ok");

    /// <summary><c>skipped</c></summary>
    public static PartStatus Skipped { get; } = new("skipped");

    /// <summary><c>failed</c></summary>
    public static PartStatus Failed { get; } = new("failed");

    /// <summary><c>timeout</c></summary>
    public static PartStatus Timeout { get; } = new("timeout");

    /// <summary><c>busy</c></summary>
    public static PartStatus Busy { get; } = new("busy");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ok" or "skipped" or "failed" or "timeout" or "busy";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>skipped</c></summary>
        public const string Skipped = "skipped";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>timeout</c></summary>
        public const string Timeout = "timeout";

        /// <summary><c>busy</c></summary>
        public const string Busy = "busy";
    }

    static PartStatus IStringEnum<PartStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PartStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

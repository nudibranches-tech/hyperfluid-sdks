// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a Change stands (ADR-0060 D13.2). The UI words are Draft, In review, Applied, Closed.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChangeStatus>))]
public readonly partial record struct ChangeStatus(string Value) : IStringEnum<ChangeStatus>
{
    /// <summary><c>draft</c></summary>
    public static ChangeStatus Draft { get; } = new("draft");

    /// <summary><c>open</c></summary>
    public static ChangeStatus Open { get; } = new("open");

    /// <summary><c>merged</c></summary>
    public static ChangeStatus Merged { get; } = new("merged");

    /// <summary><c>closed</c></summary>
    public static ChangeStatus Closed { get; } = new("closed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "draft" or "open" or "merged" or "closed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>draft</c></summary>
        public const string Draft = "draft";

        /// <summary><c>open</c></summary>
        public const string Open = "open";

        /// <summary><c>merged</c></summary>
        public const string Merged = "merged";

        /// <summary><c>closed</c></summary>
        public const string Closed = "closed";
    }

    static ChangeStatus IStringEnum<ChangeStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChangeStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

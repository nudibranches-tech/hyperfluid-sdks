// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How urgent the reporter (or the triaging admin) says it is. Advisory: it
/// orders the queue, it does not gate anything.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TicketPriority>))]
public readonly partial record struct TicketPriority(string Value) : IStringEnum<TicketPriority>
{
    /// <summary><c>low</c></summary>
    public static TicketPriority Low { get; } = new("low");

    /// <summary><c>normal</c></summary>
    public static TicketPriority Normal { get; } = new("normal");

    /// <summary><c>high</c></summary>
    public static TicketPriority High { get; } = new("high");

    /// <summary><c>urgent</c></summary>
    public static TicketPriority Urgent { get; } = new("urgent");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "low" or "normal" or "high" or "urgent";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>low</c></summary>
        public const string Low = "low";

        /// <summary><c>normal</c></summary>
        public const string Normal = "normal";

        /// <summary><c>high</c></summary>
        public const string High = "high";

        /// <summary><c>urgent</c></summary>
        public const string Urgent = "urgent";
    }

    static TicketPriority IStringEnum<TicketPriority>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TicketPriority(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

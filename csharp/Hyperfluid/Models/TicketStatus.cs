// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a ticket stands, from the point of view of who owes the next move.
/// </summary>
/// <remarks>
/// Not settable by a tenant and not settable by an admin except through the
/// explicit transitions: the value is otherwise derived from who wrote last
/// (see [<c>super::service</c>]). A hand-maintained status column stops describing
/// anything within a month.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TicketStatus>))]
public readonly partial record struct TicketStatus(string Value) : IStringEnum<TicketStatus>
{
    /// <summary><c>open</c></summary>
    public static TicketStatus Open { get; } = new("open");

    /// <summary><c>pending_support</c></summary>
    public static TicketStatus PendingSupport { get; } = new("pending_support");

    /// <summary><c>pending_customer</c></summary>
    public static TicketStatus PendingCustomer { get; } = new("pending_customer");

    /// <summary><c>resolved</c></summary>
    public static TicketStatus Resolved { get; } = new("resolved");

    /// <summary><c>closed</c></summary>
    public static TicketStatus Closed { get; } = new("closed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "open" or "pending_support" or "pending_customer" or "resolved" or "closed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>open</c></summary>
        public const string Open = "open";

        /// <summary><c>pending_support</c></summary>
        public const string PendingSupport = "pending_support";

        /// <summary><c>pending_customer</c></summary>
        public const string PendingCustomer = "pending_customer";

        /// <summary><c>resolved</c></summary>
        public const string Resolved = "resolved";

        /// <summary><c>closed</c></summary>
        public const string Closed = "closed";
    }

    static TicketStatus IStringEnum<TicketStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TicketStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

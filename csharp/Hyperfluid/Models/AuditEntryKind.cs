// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A compacted SQL query (<c>query_traces</c>) or a single audited event (<c>access_events</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AuditEntryKind>))]
public readonly partial record struct AuditEntryKind(string Value) : IStringEnum<AuditEntryKind>
{
    /// <summary><c>query</c></summary>
    public static AuditEntryKind Query { get; } = new("query");

    /// <summary><c>event</c></summary>
    public static AuditEntryKind Event { get; } = new("event");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "query" or "event";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>query</c></summary>
        public const string Query = "query";

        /// <summary><c>event</c></summary>
        public const string Event = "event";
    }

    static AuditEntryKind IStringEnum<AuditEntryKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AuditEntryKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

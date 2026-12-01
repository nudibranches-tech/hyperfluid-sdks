// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="MonitoringBifrostApi.ListEventsAsync"/>.</summary>
public sealed record MonitoringBifrostListEventsOptions
{
    /// <summary>
    /// Trailing window ending now (default <c>1h</c>). Not combined with <c>from</c>/<c>to</c>.
    /// </summary>
    public MetricsRange? Range { get; init; }

    /// <summary>
    /// Start of an explicit window, RFC 3339. Given with <c>to</c>.
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// End of an explicit window, RFC 3339, after <c>from</c>. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    /// </summary>
    public DateTimeOffset? To { get; init; }

    /// <summary>
    /// Free-text search, matched case-insensitively as a substring against
    /// the raw event line (fingerprint/table/principal — whichever field the
    /// term appears in).
    /// </summary>
    public string? Search { get; init; }

    /// <summary>The <c>protocol</c> query parameter.</summary>
    public BifrostProtocol? Protocol { get; init; }

    /// <summary>The <c>status</c> query parameter.</summary>
    public BifrostEventStatus? Status { get; init; }

    /// <summary>
    /// Opaque pagination cursor from a previous page's <c>next_cursor</c>. Absent
    /// for the first page.
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Page size, clamped to 1..=500 (default 100).
    /// </summary>
    public int? Limit { get; init; }
}

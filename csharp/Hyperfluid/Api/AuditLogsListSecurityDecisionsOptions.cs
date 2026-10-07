// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuditLogsApi.ListSecurityDecisionsAsync"/>.</summary>
public sealed record AuditLogsListSecurityDecisionsOptions
{
    /// <summary>
    /// Filter by user ID
    /// </summary>
    public string? UserId { get; init; }

    /// <summary>
    /// Filter by data dock ID
    /// </summary>
    public Guid? DataDockId { get; init; }

    /// <summary>
    /// Filter by resource path prefix
    /// </summary>
    public string? ResourcePath { get; init; }

    /// <summary>
    /// Filter by decision (allow/deny)
    /// </summary>
    public string? Decision { get; init; }

    /// <summary>
    /// Start timestamp (ISO 8601). Defaults to 7 days before <c>to</c> (or now)
    /// </summary>
    public string? From { get; init; }

    /// <summary>
    /// End timestamp (ISO 8601)
    /// </summary>
    public string? To { get; init; }

    /// <summary>
    /// Maximum results (default 100)
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Pagination offset
    /// </summary>
    public long? Offset { get; init; }
}

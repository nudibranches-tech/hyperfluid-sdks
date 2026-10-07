// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuditLogsApi.GetAuditLogsHandlerAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record AuditLogsGetAuditLogsHandlerOptions
{
    /// <summary>
    /// Organization ID (required)
    /// </summary>
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Filter by event type
    /// </summary>
    public AuditLogEventType? EventType { get; init; }

    /// <summary>
    /// Filter by data-dock type
    /// </summary>
    public DataDockType? DataDockType { get; init; }

    /// <summary>
    /// Filter by data-dock ID
    /// </summary>
    public Guid? DataDockId { get; init; }

    /// <summary>
    /// Actor, as a console user id (not an OIDC subject)
    /// </summary>
    public Guid? UserId { get; init; }

    /// <summary>
    /// Start of the time window (ISO 8601). Defaults to 7 days before <c>end_date</c> (or now); the response's <c>window_start</c> says what was applied
    /// </summary>
    public string? StartDate { get; init; }

    /// <summary>
    /// End of the time window (ISO 8601)
    /// </summary>
    public string? EndDate { get; init; }

    /// <summary>
    /// Filter to one targeted resource id
    /// </summary>
    public string? ResourceId { get; init; }

    /// <summary>
    /// Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
    /// </summary>
    public string? QueryId { get; init; }

    /// <summary>
    /// The <c>next_cursor</c> of the previous page, unchanged; omit for the newest page
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Page size (default 50, clamped to 1..=200)
    /// </summary>
    public long? Limit { get; init; }
}

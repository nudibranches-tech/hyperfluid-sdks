// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.ListHarborTinyQueryHistoryAsync"/>.</summary>
public sealed record PetiteRequeteListHarborTinyQueryHistoryOptions
{
    /// <summary>
    /// Filter by Data Dock
    /// </summary>
    public Guid? DataDockId { get; init; }

    /// <summary>
    /// Filter: running, completed, failed, cancelled
    /// </summary>
    public string? Status { get; init; }

    /// <summary>
    /// Filter: SELECT, INSERT, CTAS, DDL
    /// </summary>
    public string? StatementType { get; init; }

    /// <summary>
    /// Search in SQL text
    /// </summary>
    public string? Search { get; init; }

    /// <summary>
    /// Scope to one scheduled query's run history (org-wide, not limited to the caller's own runs)
    /// </summary>
    public Guid? ScheduledQueryId { get; init; }

    /// <summary>
    /// Page number (default 0)
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Items per page (default 50, max 200)
    /// </summary>
    public long? PerPage { get; init; }
}

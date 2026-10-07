// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PipelinesApi.CountPipelineRefsAsync"/>.</summary>
public sealed record PipelinesCountPipelineRefsOptions
{
    /// <summary>The <c>status</c> query parameter.</summary>
    public RefStatus? Status { get; init; }

    /// <summary>The <c>key</c> query parameter.</summary>
    public string? Key { get; init; }

    /// <summary>The <c>locked</c> query parameter.</summary>
    public bool? Locked { get; init; }

    /// <summary>The <c>updated_at_before</c> query parameter.</summary>
    public DateTimeOffset? UpdatedAtBefore { get; init; }

    /// <summary>The <c>updated_at_after</c> query parameter.</summary>
    public DateTimeOffset? UpdatedAtAfter { get; init; }
}

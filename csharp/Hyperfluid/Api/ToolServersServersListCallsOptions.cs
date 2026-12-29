// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ToolServersServersApi.ListCallsAsync"/>.</summary>
public sealed record ToolServersServersListCallsOptions
{
    /// <summary>
    /// How many hours back to look: 24 when left out, at most 168.
    /// </summary>
    public int? Hours { get; init; }

    /// <summary>
    /// Lines per page: 20 when left out, at most 100.
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// <c>next_cursor</c> of the page before.
    /// </summary>
    public string? Cursor { get; init; }
}

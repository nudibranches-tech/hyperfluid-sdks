// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AccessRequestsAccessDirectChangesApi.ListAsync"/>.</summary>
public sealed record AccessRequestsAccessDirectChangesListOptions
{
    /// <summary>
    /// Only the acknowledged (<c>true</c>) or only the unacknowledged (<c>false</c>).
    /// </summary>
    public bool? Acknowledged { get; init; }

    /// <summary>
    /// The <c>next_cursor</c> of the previous page.
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Changes per page: 50 by default, 200 at most.
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// Column to order the changes by. Absent keeps the default, newest
    /// first.
    /// </summary>
    public DirectAccessChangeSort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AccessRequestsAccessApi.ListInventoryAsync"/>.</summary>
public sealed record AccessRequestsAccessListInventoryOptions
{
    /// <summary>
    /// Keep the lines that answer one question.
    /// </summary>
    public InventoryFilter? Filter { get; init; }

    /// <summary>
    /// Only the access that reaches this environment.
    /// </summary>
    public Guid? HarborId { get; init; }

    /// <summary>
    /// <c>user</c> or <c>service_account</c>; with <c>principal_id</c>, only that principal's
    /// access.
    /// </summary>
    public string? PrincipalType { get; init; }

    /// <summary>The <c>principal_id</c> query parameter.</summary>
    public Guid? PrincipalId { get; init; }

    /// <summary>
    /// The <c>next_cursor</c> of the previous page.
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Lines per page: 50 by default, 200 at most.
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// Column to order the lines by, over every page. Absent keeps the
    /// default, by principal.
    /// </summary>
    public AccessInventorySort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }
}

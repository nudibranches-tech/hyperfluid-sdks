// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="InventoryApi.ListOrganizationResourcesAsync"/>.</summary>
public sealed record InventoryListOrganizationResourcesOptions
{
    /// <summary>
    /// Only resources the caller owns.
    /// </summary>
    public bool? Mine { get; init; }

    /// <summary>
    /// Case-insensitive substring of the name.
    /// </summary>
    public string? Q { get; init; }

    /// <summary>
    /// Zero-based page index. Absent defaults to the first page.
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size, clamped to <c>[1, 100]</c>. Absent defaults to 50.
    /// </summary>
    public long? PerPage { get; init; }

    /// <summary>
    /// Column to order by. Absent keeps the default, name ascending.
    /// </summary>
    public ResourceSort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }

    /// <summary>
    /// Keep only resources of any of these kinds. Repeat the parameter for
    /// several (<c>?kind=a&amp;kind=b</c>). Absent: every kind.
    /// </summary>
    public List<InventoryKind>? Kind { get; init; }

    /// <summary>
    /// Keep only resources of any of these environments. Repeat the parameter
    /// for several. Absent: every environment.
    /// </summary>
    public List<Guid>? EnvironmentId { get; init; }

    /// <summary>
    /// Keep only resources in any of these statuses. Repeat the parameter for
    /// several. Absent: every status.
    /// </summary>
    public List<InventoryStatus>? Status { get; init; }
}

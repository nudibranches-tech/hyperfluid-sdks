// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PlacementGroupsApi.ListAsync"/>.</summary>
public sealed record PlacementGroupsListOptions
{
    /// <summary>
    /// Harbor id: its harbor-level defaults apply. Absent: the
    /// organization's (a grant is never narrowed per harbor).
    /// </summary>
    public Guid? Harbor { get; init; }

    /// <summary>
    /// Report this product's default and whether it takes a tenant choice.
    /// </summary>
    public PlacementProduct? Product { get; init; }
}

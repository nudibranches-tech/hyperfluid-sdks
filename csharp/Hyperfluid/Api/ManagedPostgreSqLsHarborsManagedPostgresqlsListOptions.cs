// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ManagedPostgreSqLsHarborsManagedPostgresqlsApi.ListAsync"/>.</summary>
public sealed record ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions
{
    /// <summary>
    /// Keep only the resource with this exact slug (case-sensitive). Absent:
    /// no slug filter.
    /// </summary>
    public string? Slug { get; init; }
}

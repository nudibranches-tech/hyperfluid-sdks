// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="HarborsApi.ListAsync"/>.</summary>
public sealed record HarborsListOptions
{
    /// <summary>
    /// Exact name.
    /// </summary>
    public string? Name { get; init; }

    /// <summary>
    /// Exact slug.
    /// </summary>
    public string? Slug { get; init; }

    /// <summary>
    /// A substring of the name or the slug, case-insensitive. Combines with the exact filters.
    /// </summary>
    public string? Q { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }

    /// <summary>The <c>offset</c> query parameter.</summary>
    public long? Offset { get; init; }
}

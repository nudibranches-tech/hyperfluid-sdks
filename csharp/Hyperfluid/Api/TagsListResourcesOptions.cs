// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TagsApi.ListResourcesAsync"/>.</summary>
public sealed record TagsListResourcesOptions
{
    /// <summary>
    /// The <c>next_cursor</c> of the previous page, unchanged, with the same tags
    /// and kinds. Absent: from the start.
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// The most resources to return, clamped to <c>[1, 100]</c>. Absent defaults
    /// to 50.
    /// </summary>
    public long? PerPage { get; init; }

    /// <summary>
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (<c>?tags=a&amp;tags=b</c>). Absent, or only empty
    /// values: no tag filter.
    /// </summary>
    public List<string>? Tags { get; init; }

    /// <summary>
    /// Keep only these kinds. Repeat the parameter for several
    /// (<c>?kind=a&amp;kind=b</c>). Absent: every kind.
    /// </summary>
    public List<TaggedKind>? Kind { get; init; }
}

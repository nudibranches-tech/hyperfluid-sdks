// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TagsApi.ListAsync"/>.</summary>
public sealed record TagsListOptions
{
    /// <summary>
    /// Keep the tags containing this, case-insensitively.
    /// </summary>
    public string? Q { get; init; }

    /// <summary>
    /// How many tags at most, clamped to <c>[1, 1000]</c>. Absent defaults to 200.
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Keep only these kinds. Repeat the parameter for several
    /// (<c>?kind=a&amp;kind=b</c>). Absent: every kind.
    /// </summary>
    public List<TaggedKind>? Kind { get; init; }
}

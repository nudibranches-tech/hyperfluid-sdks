// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ContainerAppsGitSourceContainerAppsImageSourceApi.ListSyncsAsync"/>.</summary>
public sealed record ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions
{
    /// <summary>
    /// Page size, 1 to 100 (default 10).
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// <c>next_cursor</c> of the previous page.
    /// </summary>
    public string? Cursor { get; init; }
}

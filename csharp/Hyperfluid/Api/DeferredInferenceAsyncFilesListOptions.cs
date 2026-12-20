// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DeferredInferenceAsyncFilesApi.ListAsync"/>.</summary>
public sealed record DeferredInferenceAsyncFilesListOptions
{
    /// <summary>The <c>purpose</c> query parameter.</summary>
    public LlmAsyncFilePurpose? Purpose { get; init; }

    /// <summary>
    /// <c>id</c> of the last file of the previous page.
    /// </summary>
    public Guid? After { get; init; }

    /// <summary>
    /// Page size, 1 to 100, default 20.
    /// </summary>
    public int? Limit { get; init; }
}

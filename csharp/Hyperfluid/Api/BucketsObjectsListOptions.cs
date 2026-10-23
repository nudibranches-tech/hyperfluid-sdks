// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsObjectsApi.ListAsync"/>.</summary>
public sealed record BucketsObjectsListOptions
{
    /// <summary>The <c>prefix</c> query parameter.</summary>
    public string? Prefix { get; init; }

    /// <summary>The <c>delimiter</c> query parameter.</summary>
    public string? Delimiter { get; init; }

    /// <summary>The <c>continuation_token</c> query parameter.</summary>
    public string? ContinuationToken { get; init; }
}

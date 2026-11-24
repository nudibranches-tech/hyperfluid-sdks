// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsObjectsApi.DownloadAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record BucketsObjectsDownloadOptions
{
    /// <summary>The <c>key</c> query parameter.</summary>
    public required string Key { get; init; }

    /// <summary>
    /// One version of the object rather than the current one.
    /// </summary>
    public string? VersionId { get; init; }
}

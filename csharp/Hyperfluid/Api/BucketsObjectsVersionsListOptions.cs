// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsObjectsVersionsApi.ListAsync"/>.</summary>
public sealed record BucketsObjectsVersionsListOptions
{
    /// <summary>The <c>prefix</c> query parameter.</summary>
    public string? Prefix { get; init; }

    /// <summary>The <c>delimiter</c> query parameter.</summary>
    public string? Delimiter { get; init; }

    /// <summary>The <c>key_marker</c> query parameter.</summary>
    public string? KeyMarker { get; init; }

    /// <summary>The <c>version_id_marker</c> query parameter.</summary>
    public string? VersionIdMarker { get; init; }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="KafkaTopicsLiveTopicsApi.ListAsync"/>.</summary>
public sealed record KafkaTopicsLiveTopicsListOptions
{
    /// <summary>The <c>page</c> query parameter.</summary>
    public long? Page { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }

    /// <summary>The <c>search</c> query parameter.</summary>
    public string? Search { get; init; }

    /// <summary>
    /// Lists the platform's reserved topics too (always <c>internal: true</c>).
    /// </summary>
    public bool? IncludeInternal { get; init; }
}

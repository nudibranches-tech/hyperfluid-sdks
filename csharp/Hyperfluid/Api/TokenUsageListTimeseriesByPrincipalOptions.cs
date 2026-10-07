// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TokenUsageApi.ListTimeseriesByPrincipalAsync"/>.</summary>
public sealed record TokenUsageListTimeseriesByPrincipalOptions
{
    /// <summary>The <c>range</c> query parameter.</summary>
    public MetricsRange? Range { get; init; }

    /// <summary>The <c>source</c> query parameter.</summary>
    public UsageSource? Source { get; init; }
}

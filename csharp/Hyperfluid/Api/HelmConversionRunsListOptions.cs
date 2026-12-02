// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="HelmConversionRunsApi.ListAsync"/>.</summary>
public sealed record HelmConversionRunsListOptions
{
    /// <summary>
    /// At most this many runs, newest first (default 50, at most 200).
    /// </summary>
    public long? Limit { get; init; }
}

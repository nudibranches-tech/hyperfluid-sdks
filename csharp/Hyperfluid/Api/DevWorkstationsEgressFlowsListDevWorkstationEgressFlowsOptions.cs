// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsEgressFlowsApi.ListDevWorkstationEgressFlowsAsync"/>.</summary>
public sealed record DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions
{
    /// <summary>
    /// Lookback window in seconds. Default 900 (15 min), clamped to
    /// [<c>MAX_SINCE_SECS</c>].
    /// </summary>
    public long? SinceSecs { get; init; }

    /// <summary>
    /// <c>all</c> (default) | <c>forwarded</c> | <c>dropped</c>. Any other value is a 400.
    /// </summary>
    public string? Verdict { get; init; }
}

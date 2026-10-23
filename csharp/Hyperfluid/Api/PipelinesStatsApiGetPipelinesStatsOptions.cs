// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PipelinesStatsApi.GetPipelinesStatsAsync"/>.</summary>
public sealed record PipelinesStatsApiGetPipelinesStatsOptions
{
    /// <summary>
    /// Restrict the counts and <c>recent</c> rows to one harbor of this organization
    /// (exact match). Absent covers the whole org. Authorized as the list route
    /// is: against this harbor when given, against the whole organization when
    /// not.
    /// </summary>
    public Guid? HarborId { get; init; }
}

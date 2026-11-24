// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="RedTeamRunsApi.ListAsync"/>.</summary>
public sealed record RedTeamRunsListOptions
{
    /// <summary>The <c>repository_id</c> query parameter.</summary>
    public Guid? RepositoryId { get; init; }

    /// <summary>The <c>status</c> query parameter.</summary>
    public RedTeamRunState? Status { get; init; }

    /// <summary>
    /// At most 200; default 50.
    /// </summary>
    public long? Limit { get; init; }
}

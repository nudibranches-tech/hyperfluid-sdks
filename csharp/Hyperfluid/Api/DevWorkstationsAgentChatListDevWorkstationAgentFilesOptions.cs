// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsAgentChatApi.ListDevWorkstationAgentFilesAsync"/>.</summary>
public sealed record DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions
{
    /// <summary>The <c>query</c> query parameter.</summary>
    public string? Query { get; init; }

    /// <summary>
    /// Clone directory of the repository to browse/search, as returned by
    /// <c>GET /api/dev/workstations/{id}/repositories</c>. Absent = the primary
    /// repository. Returned paths are always relative to THIS repository, so they
    /// can be handed straight to the file and git endpoints with the same <c>repo</c>.
    /// </summary>
    public string? Repo { get; init; }
}

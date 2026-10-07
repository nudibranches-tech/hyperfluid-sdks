// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsAgentChatApi.ListDevWorkstationAgentWorkspacesAsync"/>.</summary>
public sealed record DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions
{
    /// <summary>
    /// Clone directory under <c>/workspace</c>, as returned by
    /// <c>GET /api/dev/workstations/{id}/repositories</c>.
    /// </summary>
    public string? Repo { get; init; }
}

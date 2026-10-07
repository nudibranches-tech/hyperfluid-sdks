// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsFilesApi.RetrieveDevWorkstationAgentFileAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions
{
    /// <summary>
    /// Repo-relative path.
    /// </summary>
    public required string Path { get; init; }

    /// <summary>
    /// Clone directory of the repository the path is relative to, as returned by
    /// <c>GET /api/dev/workstations/{id}/repositories</c>. Absent = the primary
    /// repository, which is what a single-repo workstation always resolves to.
    /// </summary>
    public string? Repo { get; init; }
}

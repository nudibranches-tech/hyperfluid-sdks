// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsAgentChatFilesApi.FindAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsAgentChatFilesFindOptions
{
    /// <summary>
    /// What the user typed: its characters must appear in this order in the
    /// path, case-insensitively (VS Code's fuzzy file match). Never a regex:
    /// 1 to 128 characters, no control character.
    /// </summary>
    public required string Q { get; init; }

    /// <summary>
    /// Clone directory of the repository to search, as returned by
    /// <c>GET /api/dev/workstations/{id}/repositories</c>. Absent = the primary one.
    /// </summary>
    public string? Repo { get; init; }

    /// <summary>
    /// Most matches to return: 200 by default, 500 at most.
    /// </summary>
    public int? Limit { get; init; }
}
